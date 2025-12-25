
public class Reverse_a_string {
    public static void main(String args[]){
        String s = "Vipul";

        int len = s.length();  //5
        String rev = "";

        for(int i=len-1; i>=0; i--){
            rev = rev + s.charAt(i);
        }

        System.out.println("Reversed String is: " + rev);
    }
}

//A .java file is a source code file written by a programmer using the Java programming language.
//A .class file is a compiled bytecode file generated from a .java file by the Java compiler (javac)
// Run the .class file using JVM  --> java HelloWorld