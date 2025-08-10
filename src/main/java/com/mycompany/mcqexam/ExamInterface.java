package com.mycompany.mcqexam;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Subham
 */
public class ExamInterface extends javax.swing.JFrame {
    // Helper method to clear all selections and results
    private void clearAll() {
        if (group1 != null) group1.clearSelection();
        if (group2 != null) group2.clearSelection();
        if (group3 != null) group3.clearSelection();
        if (group4 != null) group4.clearSelection();
        if (group5 != null) group5.clearSelection();
        correct_answer.setText("Total Number Of Correct Answer :");
        wrong_answer1.setText("Total Number Of Wrong Answer :");
        not_attempted.setText("Not Attempted :");
        total_marks.setText("Total Marks Secured :");
    }

    // Logic for submit button
    private void handleSubmit() {
        int correct = 0, wrong = 0, notAttempted = 0, totalMarks = 0;
        // Q1: Objects (option B)
        if (question_1_option_A.isSelected() || question_1_option_C.isSelected() || question_1_option_D.isSelected()) {
            wrong++;
        } else if (question_1_option_B.isSelected()) {
            correct++;
            totalMarks++;
        } else {
            notAttempted++;
        }
        // Q2: At run time (option A)
        if (question_2_option_B.isSelected() || question_2_option_C.isSelected() || question_2_option_D.isSelected()) {
            wrong++;
        } else if (question_2_option_A.isSelected()) {
            correct++;
            totalMarks++;
        } else {
            notAttempted++;
        }
        // Q3: void (option D)
        if (question_3_option_A.isSelected() || question_3_option_B.isSelected() || question_3_option_C.isSelected()) {
            wrong++;
        } else if (question_3_option_D.isSelected()) {
            correct++;
            totalMarks++;
        } else {
            notAttempted++;
        }
        // Q4: static (option D)
        if (question_4_option_A.isSelected() || question_4_option_B.isSelected() || question_4_option_C.isSelected()) {
            wrong++;
        } else if (question_4_option_D.isSelected()) {
            correct++;
            totalMarks++;
        } else {
            notAttempted++;
        }
        // Q5: catch (option A)
        if (question_5_option_B.isSelected() || question_5_option_C.isSelected() || question_5_option_D.isSelected()) {
            wrong++;
        } else if (question_5_option_A.isSelected()) {
            correct++;
            totalMarks++;
        } else {
            notAttempted++;
        }
        // Update result labels
        correct_answer.setText("Total Number Of Correct Answer : " + correct);
        wrong_answer1.setText("Total Number Of Wrong Answer : " + wrong);
        not_attempted.setText("Not Attempted : " + notAttempted);
        total_marks.setText("Total Marks Secured : " + totalMarks);
    }
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ExamInterface.class.getName());
    private javax.swing.ButtonGroup group1, group2, group3, group4, group5;

    /**
     * Creates new form ExamInterface
     */
    public ExamInterface() {
        initComponents();
        group1 = new javax.swing.ButtonGroup();
        group1.add(question_1_option_A);
        group1.add(question_1_option_B);
        group1.add(question_1_option_C);
        group1.add(question_1_option_D);

        group2 = new javax.swing.ButtonGroup();
        group2.add(question_2_option_A);
        group2.add(question_2_option_B);
        group2.add(question_2_option_C);
        group2.add(question_2_option_D);

        group3 = new javax.swing.ButtonGroup();
        group3.add(question_3_option_A);
        group3.add(question_3_option_B);
        group3.add(question_3_option_C);
        group3.add(question_3_option_D);

        group4 = new javax.swing.ButtonGroup();
        group4.add(question_4_option_A);
        group4.add(question_4_option_B);
        group4.add(question_4_option_C);
        group4.add(question_4_option_D);

        group5 = new javax.swing.ButtonGroup();
        group5.add(question_5_option_A);
        group5.add(question_5_option_B);
        group5.add(question_5_option_C);
        group5.add(question_5_option_D);
            // Add action listeners for Submit and Clear buttons
            Submit.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    handleSubmit();
                }
            });
            clear.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    clearAll();
                }
            });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Background = new javax.swing.JPanel();
        Title = new javax.swing.JLabel();
        Description = new javax.swing.JLabel();
        question_1 = new javax.swing.JLabel();
        question_1_option_A = new javax.swing.JRadioButton();
        question_1_option_B = new javax.swing.JRadioButton();
        question_1_option_C = new javax.swing.JRadioButton();
        question_1_option_D = new javax.swing.JRadioButton();
        question_2 = new javax.swing.JLabel();
        question_2_option_A = new javax.swing.JRadioButton();
        question_2_option_B = new javax.swing.JRadioButton();
        question_2_option_C = new javax.swing.JRadioButton();
        question_2_option_D = new javax.swing.JRadioButton();
        question_3 = new javax.swing.JLabel();
        question_3_option_A = new javax.swing.JRadioButton();
        question_3_option_B = new javax.swing.JRadioButton();
        question_3_option_C = new javax.swing.JRadioButton();
        question_3_option_D = new javax.swing.JRadioButton();
        question_4 = new javax.swing.JLabel();
        question_4_option_A = new javax.swing.JRadioButton();
        question_4_option_B = new javax.swing.JRadioButton();
        question_4_option_C = new javax.swing.JRadioButton();
        question_4_option_D = new javax.swing.JRadioButton();
        question_5 = new javax.swing.JLabel();
        question_5_option_A = new javax.swing.JRadioButton();
        question_5_option_B = new javax.swing.JRadioButton();
        question_5_option_C = new javax.swing.JRadioButton();
        question_5_option_D = new javax.swing.JRadioButton();
        Submit = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        correct_answer = new javax.swing.JLabel();
        wrong_answer1 = new javax.swing.JLabel();
        not_attempted = new javax.swing.JLabel();
        total_marks = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Background.setBackground(new java.awt.Color(255, 255, 0));

        Title.setBackground(new java.awt.Color(255, 0, 0));
        Title.setFont(new java.awt.Font("Cambria", 1, 48)); // NOI18N
        Title.setForeground(new java.awt.Color(255, 0, 0));
        Title.setText("MCQ Exam");

        Description.setBackground(new java.awt.Color(0, 0, 153));
        Description.setFont(new java.awt.Font("MS UI Gothic", 3, 18)); // NOI18N
        Description.setForeground(new java.awt.Color(0, 0, 153));
        Description.setText("Let's See How Much Knowledge You Have...");

        question_1.setBackground(new java.awt.Color(0, 204, 51));
        question_1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        question_1.setForeground(new java.awt.Color(0, 204, 51));
        question_1.setText("1. Arrays in JAVA are -");

        question_1_option_A.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_1_option_A.setForeground(new java.awt.Color(0, 0, 0));
        question_1_option_A.setText("Object reference");

        question_1_option_B.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_1_option_B.setForeground(new java.awt.Color(0, 0, 0));
        question_1_option_B.setText("Objects");

        question_1_option_C.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_1_option_C.setForeground(new java.awt.Color(0, 0, 0));
        question_1_option_C.setText("Primitive Datatypes");

        question_1_option_D.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_1_option_D.setForeground(new java.awt.Color(0, 0, 0));
        question_1_option_D.setText("None");

        question_2.setBackground(new java.awt.Color(0, 204, 51));
        question_2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        question_2.setForeground(new java.awt.Color(0, 204, 51));
        question_2.setText("2. What is the object created with New keyword ?");

        question_2_option_A.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_2_option_A.setForeground(new java.awt.Color(0, 0, 0));
        question_2_option_A.setText("At run time");

        question_2_option_B.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_2_option_B.setForeground(new java.awt.Color(0, 0, 0));
        question_2_option_B.setText("At compile Time");

        question_2_option_C.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_2_option_C.setForeground(new java.awt.Color(0, 0, 0));
        question_2_option_C.setText("Depends On Code");
        question_2_option_C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                question_2_option_CActionPerformed(evt);
            }
        });

        question_2_option_D.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_2_option_D.setForeground(new java.awt.Color(0, 0, 0));
        question_2_option_D.setText("None");

        question_3.setBackground(new java.awt.Color(0, 204, 51));
        question_3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        question_3.setForeground(new java.awt.Color(0, 204, 51));
        question_3.setText("3. Which one is a return type that doesn't return anything ?");

        question_3_option_A.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_3_option_A.setForeground(new java.awt.Color(0, 0, 0));
        question_3_option_A.setText("int");

        question_3_option_B.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_3_option_B.setForeground(new java.awt.Color(0, 0, 0));
        question_3_option_B.setText("float");

        question_3_option_C.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_3_option_C.setForeground(new java.awt.Color(0, 0, 0));
        question_3_option_C.setText("double");

        question_3_option_D.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_3_option_D.setForeground(new java.awt.Color(0, 0, 0));
        question_3_option_D.setText("void");
        question_3_option_D.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                question_3_option_DActionPerformed(evt);
            }
        });

        question_4.setBackground(new java.awt.Color(0, 204, 51));
        question_4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        question_4.setForeground(new java.awt.Color(0, 204, 51));
        question_4.setText("4. Modifier which cannot be used for contructor ?");

        question_4_option_A.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_4_option_A.setForeground(new java.awt.Color(0, 0, 0));
        question_4_option_A.setText("public");

        question_4_option_B.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_4_option_B.setForeground(new java.awt.Color(0, 0, 0));
        question_4_option_B.setText("protected");

        question_4_option_C.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_4_option_C.setForeground(new java.awt.Color(0, 0, 0));
        question_4_option_C.setText("private");

        question_4_option_D.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_4_option_D.setForeground(new java.awt.Color(0, 0, 0));
        question_4_option_D.setText("static");

        question_5.setBackground(new java.awt.Color(0, 204, 51));
        question_5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        question_5.setForeground(new java.awt.Color(0, 204, 51));
        question_5.setText("5. Exception created by \"try\" block is caught in which block ?");

        question_5_option_A.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_5_option_A.setForeground(new java.awt.Color(0, 0, 0));
        question_5_option_A.setText("catch");

        question_5_option_B.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_5_option_B.setForeground(new java.awt.Color(0, 0, 0));
        question_5_option_B.setText("throw");

        question_5_option_C.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_5_option_C.setForeground(new java.awt.Color(0, 0, 0));
        question_5_option_C.setText("final");

        question_5_option_D.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        question_5_option_D.setForeground(new java.awt.Color(0, 0, 0));
        question_5_option_D.setText("None");

        Submit.setBackground(new java.awt.Color(255, 255, 255));
        Submit.setForeground(new java.awt.Color(0, 0, 0));
        Submit.setText("Submit");

        clear.setBackground(new java.awt.Color(255, 255, 255));
        clear.setForeground(new java.awt.Color(0, 0, 0));
        clear.setText("Clear");

        correct_answer.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        correct_answer.setForeground(new java.awt.Color(0, 0, 153));
        correct_answer.setText("Total Number Of Correct Answer :");

        wrong_answer1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        wrong_answer1.setForeground(new java.awt.Color(0, 0, 153));
        wrong_answer1.setText("Total Number Of Wrong Answer :");

        not_attempted.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        not_attempted.setForeground(new java.awt.Color(0, 0, 153));
        not_attempted.setText("Not Attempted :");

        total_marks.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        total_marks.setForeground(new java.awt.Color(0, 0, 153));
        total_marks.setText("Total Marks Secured :");

        javax.swing.GroupLayout BackgroundLayout = new javax.swing.GroupLayout(Background);
        Background.setLayout(BackgroundLayout);
        BackgroundLayout.setHorizontalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(question_5)
                            .addComponent(question_4)
                            .addComponent(question_1)
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addGap(26, 26, 26)
                                .addComponent(question_2_option_A))
                            .addComponent(question_3)
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addComponent(question_1_option_A)
                                .addGap(27, 27, 27)
                                .addComponent(question_1_option_B))
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addComponent(question_5_option_A)
                                .addGap(101, 101, 101)
                                .addComponent(question_5_option_B)
                                .addGap(101, 101, 101)
                                .addComponent(question_5_option_C)))
                        .addGap(0, 122, Short.MAX_VALUE))
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(question_2)
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addGap(276, 276, 276)
                                .addComponent(Title))
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addComponent(question_4_option_A)
                                .addGap(97, 97, 97)
                                .addComponent(question_4_option_B)
                                .addGap(74, 74, 74)
                                .addComponent(question_4_option_C)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BackgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addComponent(Description)
                        .addGap(226, 226, 226))
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addComponent(question_1_option_C)
                                .addGap(58, 58, 58)
                                .addComponent(question_1_option_D))
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addComponent(question_2_option_B)
                                .addGap(27, 27, 27)
                                .addComponent(question_2_option_C)
                                .addGap(71, 71, 71)
                                .addComponent(question_2_option_D)))
                        .addGap(173, 173, 173))))
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(question_3_option_A)
                        .addGap(120, 120, 120)
                        .addComponent(question_3_option_B)
                        .addGap(108, 108, 108)
                        .addComponent(question_3_option_C)
                        .addGap(144, 144, 144)
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(question_4_option_D)
                            .addComponent(question_3_option_D)
                            .addComponent(question_5_option_D)))
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addGap(102, 102, 102)
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(correct_answer)
                            .addGroup(BackgroundLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(wrong_answer1)
                                    .addComponent(not_attempted)
                                    .addComponent(total_marks))))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addGap(256, 256, 256)
                .addComponent(Submit)
                .addGap(108, 108, 108)
                .addComponent(clear)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        BackgroundLayout.setVerticalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(Title)
                .addGap(12, 12, 12)
                .addComponent(Description)
                .addGap(18, 18, 18)
                .addComponent(question_1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(question_1_option_D, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(question_1_option_A)
                        .addComponent(question_1_option_B)
                        .addComponent(question_1_option_C)))
                .addGap(18, 18, 18)
                .addComponent(question_2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(question_2_option_A)
                    .addComponent(question_2_option_B)
                    .addComponent(question_2_option_C)
                    .addComponent(question_2_option_D))
                .addGap(17, 17, 17)
                .addComponent(question_3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(question_3_option_A)
                    .addComponent(question_3_option_B)
                    .addComponent(question_3_option_C)
                    .addComponent(question_3_option_D))
                .addGap(18, 18, 18)
                .addComponent(question_4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(question_4_option_A)
                    .addComponent(question_4_option_B)
                    .addComponent(question_4_option_C)
                    .addComponent(question_4_option_D))
                .addGap(18, 18, 18)
                .addComponent(question_5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(question_5_option_A)
                    .addComponent(question_5_option_B)
                    .addComponent(question_5_option_C)
                    .addComponent(question_5_option_D))
                .addGap(13, 13, 13)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Submit)
                    .addComponent(clear))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(correct_answer)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(wrong_answer1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(not_attempted)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(total_marks)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void question_3_option_DActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_question_3_option_DActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_question_3_option_DActionPerformed

    private void question_2_option_CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_question_2_option_CActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_question_2_option_CActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ExamInterface().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Background;
    private javax.swing.JLabel Description;
    private javax.swing.JButton Submit;
    private javax.swing.JLabel Title;
    private javax.swing.JButton clear;
    private javax.swing.JLabel correct_answer;
    private javax.swing.JLabel not_attempted;
    private javax.swing.JLabel question_1;
    private javax.swing.JRadioButton question_1_option_A;
    private javax.swing.JRadioButton question_1_option_B;
    private javax.swing.JRadioButton question_1_option_C;
    private javax.swing.JRadioButton question_1_option_D;
    private javax.swing.JLabel question_2;
    private javax.swing.JRadioButton question_2_option_A;
    private javax.swing.JRadioButton question_2_option_B;
    private javax.swing.JRadioButton question_2_option_C;
    private javax.swing.JRadioButton question_2_option_D;
    private javax.swing.JLabel question_3;
    private javax.swing.JRadioButton question_3_option_A;
    private javax.swing.JRadioButton question_3_option_B;
    private javax.swing.JRadioButton question_3_option_C;
    private javax.swing.JRadioButton question_3_option_D;
    private javax.swing.JLabel question_4;
    private javax.swing.JRadioButton question_4_option_A;
    private javax.swing.JRadioButton question_4_option_B;
    private javax.swing.JRadioButton question_4_option_C;
    private javax.swing.JRadioButton question_4_option_D;
    private javax.swing.JLabel question_5;
    private javax.swing.JRadioButton question_5_option_A;
    private javax.swing.JRadioButton question_5_option_B;
    private javax.swing.JRadioButton question_5_option_C;
    private javax.swing.JRadioButton question_5_option_D;
    private javax.swing.JLabel total_marks;
    private javax.swing.JLabel wrong_answer1;
    // End of variables declaration//GEN-END:variables
}
