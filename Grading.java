import java.lang.*;
public class Grading{
public static void main(String args[]){
  int marks = 87;
if (marks>=85){
System.out.println("The grade of the student is A+");
}
else if(marks>=70){
System.out.println("The grade of the student is A");
}
else if(marks>=60){
System.out.println("The grade of the student is B");
}
else if(marks>=45){
System.out.println("The grade of the student is C");
}
else if(marks>=35){
System.out.println("The grade of the student is D");
}
else{
System.out.println("The student has failed");
}
}
}