package demo;

//5a. AWT program with Label, TextField and Button

import java.awt.*;
import java.awt.event.*;

public class SimpleForm5a extends Frame implements ActionListener {

 Label label, result;
 TextField textField;
 Button button;

 public SimpleForm5a() {

     // Create components
     label = new Label("Enter your name:");
     textField = new TextField();
     button = new Button("Submit");
     result = new Label("");

     // Set positions
     label.setBounds(50, 50, 120, 30);
     textField.setBounds(180, 50, 150, 30);
     button.setBounds(140, 100, 80, 30);
     result.setBounds(100, 150, 200, 30);

     // Add action listener
     button.addActionListener(this);

     // Add components to frame
     add(label);
     add(textField);
     add(button);
     add(result);

     // Frame settings
     setSize(400, 250);
     setLayout(null);
     setTitle("AWT Form Example");
     setVisible(true);

     // Close window
     addWindowListener(new WindowAdapter() {
         public void windowClosing(WindowEvent we) {
             dispose();
         }
     });
 }

 // Action event
 public void actionPerformed(ActionEvent e) {
     String name = textField.getText();
     result.setText("Hello " + name + "!");
 }

 public static void main(String[] args) {
     new SimpleForm5a();
 }
}