
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yolan
 */
public class WarningText {

    private static JFrame frame;
    
    public WarningText() {
        
        
        frame = new JFrame("Shein Customs Calculator");
        
        JOptionPane.showMessageDialog(frame,"Thank you for using this service :)" + "\n" + "*************" + "\n" + "Please note that these calculations may be off by 2%" + "\n" + "*************" );
    
    }
    
    public static void InsertPricing(){
    
        //Str to indicate the value that has been saved as a string
        String numUserStr = JOptionPane.showInputDialog(frame, "How many people are going to be ordering?");
        
        int numUsers = Integer.parseInt(numUserStr);
        
        for( int i = 0; i < numUsers ; i++){
            
            int userNum =  i+1;
            String userName = JOptionPane.showInputDialog(frame, "User" +  " " +  userNum + " " + "name" );
            
            
            //Creating the panel and the items that will be in it
            JPanel panel = new JPanel(new GridLayout(0, 1)); // Vertical list layout
            JCheckBox clothingCheck = new JCheckBox("Clothing");
            JCheckBox shoesCheck = new JCheckBox("Shoes");
            JCheckBox accessoriesCheck = new JCheckBox("Accessories");

            
            //adding the categories to the panel created 
                panel.add(clothingCheck);
                panel.add(shoesCheck);
                panel.add(accessoriesCheck);

           int opt = JOptionPane.showConfirmDialog(frame, panel, 
             "Select all categories that are included in your order", 
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (opt == JOptionPane.OK_OPTION) {
            
            //list that will store all the items the uer selects
            List<String> selectedCategories = new ArrayList<>();

            //whatever items the user selects is what will be added to the list
            if (clothingCheck.isSelected()) selectedCategories.add("Clothing");
            if (shoesCheck.isSelected()) selectedCategories.add("Shoes");
            if (accessoriesCheck.isSelected()) selectedCategories.add("Accessories");

            System.out.println("Selected Categories: " + selectedCategories);
            
            //This is where we create a mapping for each percentage 
            //Mapping- links one value to UP TO one other value(Like a primary key kind of situation, NO DUPLICATION)
            Map<String, Double> categoryRates = new HashMap<>();
            
                categoryRates.put("Clothing", 0.3);      // 30%
                categoryRates.put("Shoes", 0.45);         // 45%
                categoryRates.put("Accessories", 0.20);   // 20%
                
                //Calculating how much the user will be charged per category based off of the categories that the user selected 
                
                double totalAmountSpent = 0.0;
               
                for ( String category : selectedCategories){
                
                    //asking for amount as a string
                    String amountStr = JOptionPane.showInputDialog(frame, 
                            "Enter the amount spent on " + category + ":");
                    
                    //Convert the input to a number 
                    double amountSpent = Double.parseDouble(amountStr);
                    
                    
                    //The maths
                    double fee = amountSpent * categoryRates.get(category);
                    
                    double catAmount = fee + amountSpent;
                    totalAmountSpent += catAmount;
                    
                    JOptionPane.showMessageDialog(frame, "User name: " + userName + " will spend R" + catAmount + " on " + category);
                    
                }

                JOptionPane.showMessageDialog(frame, "Total spent(excluding handling fees): " + totalAmountSpent);
            
}

            /*SOO THE REASON WHY THIS IS ALL BLACKED OUT IS BECAUSE THE JLIST REQUIRES USERS TO PRESS AND HOLD CTRL+WINDOWS WHILE SELECTING IN ORDER TO ACTUALLY SELECT THE MULTIPLE OPTIONS. BOOO!!!
            //List of items category as charged by customs
            String[] categories = {"Clothing", "Shoes", "Accessories"};
            
            
           //Creating list for multi-selection
           JList<String> categoryList = new JList<>(categories);
           categoryList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
           
           //ShowConformationDialog used because it allows for custom comps
           int opt = JOptionPane.showConfirmDialog(frame,
                   new JScrollPane(categoryList),  //Allows scrolling through longer lists
                   "Select all categories that are included in your order",
                   JOptionPane.OK_CANCEL_OPTION,
                   JOptionPane.QUESTION_MESSAGE
           );
           
           //To avoid scope issues
           List<String> selectedCategories = null;
           
           JOptionPane.showInputDialog(frame );
           if (opt == JOptionPane.OK_OPTION){
                //Get selected values
                selectedCategories = categoryList.getSelectedValuesList();
                
                
           }
           //The below code format would've only worked if the user was instructed to select only one item
            /*String category = (String) JOptionPane.showInputDialog(null,
                    "Select the category that are included in your order: ",
                    "Category selection", //title of the dialog box
                    JOptionPane.QUESTION_MESSAGE,  //function that displays a question mark icon AND prompts user input
                    null, //no custom icon is provided, so it uses the default icon 
                    categories, //list of selectable items
                    categories [0]); //default preselected option (first value in the array)
                    */    
            
               }
        JOptionPane.showMessageDialog(frame, "Thank you for using this program! Press any key to exit");
        
        System.exit(0);

        
    }
    
}
