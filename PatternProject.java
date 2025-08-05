import javax.swing.*;
public class PatternProject
{
    void SquarePattern()
    {
        System.out.println("---------- Square Pattern ---------\n");
        int i, j;
        for ( i = 1 ; i <= 5 ; i++){
            for ( j = 1 ; j <= 5 ; j++){
                System.out.print("X ");
            }
            System.out.println();
        }
    }
 
     void Triangle()
     {
      System.out.println("---------- Triangle Pattern ---------\n");
        int i, j ,k,l;
        for ( i = 1, k = 5,l=4 ; i <= 5 ; i++ ,k++,l--){
            for ( j = 1 ; j <= k ; j++)
            {
               System.out.print((j<=l)?"  ":"X ");
            }
            System.out.println();
        }
      }

     void RightTriangle()
     {
        System.out.println("----------RightTriangle  Pattern ---------\n");
        int i, j, k;
        for ( i = 1 ,k = 4 ; i <= 5 ; i++,k--){
            for ( j = 1 ; j <= 5 ; j++)
            {
                System.out.print((j<=k)?"  ":"X ");
            }
            System.out.println();
        }
     }

     void LeftTriangle()
     {
        System.out.println("---------- LeftTriangle Pattern ---------\n");
        int i, j;
        for ( i = 1 ; i <= 5 ; i++){
            for ( j = 1 ; j <= i ; j++)
            {
                System.out.print("X ");
            }
            System.out.println();
        }
     }
 
     void InverseRightTriangle()
     {
            System.out.println("---------- Inverse-RightTriangle Pattern ---------\n");
        int i, j ,k;
        for ( i = 1, k = 0 ; i <= 5 ; i++ ,k++){
            for ( j = 1 ; j <= 5 ; j++)
            {
                System.out.print((j<=k)?"  ":"X ");
            }
            System.out.println();
        }
     }

     void InverseLeftTriangle()
     {
                  System.out.println("---------- Inverse-LeftTriangle Pattern ---------\n");
        int i, j;
        for ( i = 1 ; i <= 5 ; i++){
            for ( j = i ; j <= 5 ; j++)
            {
                System.out.print("X ");
            }
            System.out.println();
        }
     }
     
     void StarFram()
     {
        System.out.println("---------- Star Fram ---------\n");
        int i , j;
        for(i  = 0 ; i <= 10 ; i++){
            for(j = 0 ; j <= 10 ; j++){
                System.out.print((i==5||j==5)||(i==0||j==0)||(i==10||j==10)?"X ":"  ");
            }
            System.out.println();
        }
     }
       void Astrogrid()
       {
        System.out.println("---------- Astrogrid ---------\n");
         int i , j;
        for(i  = 0 ; i <= 10 ; i++){
            for(j = 0 ; j <= 10 ; j++){
                System.out.print((i+j==9)||(i==j)||(i==0||j==0)||(i==10||j==10)?"X ":"  ");
            }
            System.out.println();
        }
       }

       void Swastik()
       {
        System.out.println("---------- Swastik ---------\n");
         int i , j;
        for(i  = 0 ; i <= 10 ; i++){
            for(j = 0 ; j <= 10 ; j++){
                System.out.print((i==5||j==5)||(j>5&&i==0)||(i<5&&j==0)||(i==10&&j<5)||(j==10&&i>5)?"X ":"  ");
            }
            System.out.println();
        }
       }
        
       void FancyHourglass()
       {
        System.out.println("---------- Fancy Hourglass ---------\n");
         int i , j , k , p ;
         for(i = 0 ,k = 9, p = 1; i < 9 ;i++,k-- ,p++)
         {
            for(j= 1  ; j <= 9 ; j++ )
            {
                System.out.print((i<=3)?(j<=k)?(j<=i)?"  ":"X ":"  ":(j<=(k-1))?"  ":(j<=p)?"X ":"  ");
            }
            System.out.println();
         }
       }

       void Lumen()
       {
                System.out.println("---------- Lumen ---------\n");
         int i , j ;
         for(i = 1 ; i <= 7 ;i++)
         {
            for(j= 1  ; j <= 7 ; j++ )
            {
                System.out.print(((i==1&&j<=7)||(j==1&&i<=7)||(i<=7&&j==7)||(j<=7&&i==7))?"X ":((i+j==5)||(j-i==3)||(i-j==3)||(i+j==11))?"X ":"  ");
            }
            System.out.println();
         }
       }
        
       void CastleGrid()
       {
         System.out.println("---------- Castle Grid ---------\n");
         int i , j ;
         for(i = 1 ; i <= 9 ;i++)
         {
            for(j= 1  ; j <= 9 ; j++ )
            {
                System.out.print(((i<=5)&&(j<=5))?((i==1&&j<=5)||(j==1&&i<=5)||(i==5&&j<=5)||(i<=5&&j==5))?"X ":"  ":((i>=5)&&(j>=5))?((i==5&&j<=9)||(j==5&&i<=9)||(i==9&&j<=9)||(i<=9&&j==9))?"X ":"  ":"  ");
            }
            System.out.println();
         }
       }
       void CastleTwin()
       {
        System.out.println("---------- Castle Twin ---------\n");
         int i , j ;
         for(i = 1 ; i <= 9 ;i++)
         {
            for(j= 1  ; j <= 9 ; j++ )
            {
                System.out.print((i<=5&&j>=5)?((i==1&&j>=5)||(j==5&&i<=5)||(j==9&&i<=5)||(i==5&&j>=5))?"X ":"  ":(i>=5&&j<=5)?((i>=5&&j==1)||(i==5&&j<=5)||(i==9&&j<=5)||(j==5&&i>=5))?"X ":"  ":"  ");
            }
            System.out.println();
         }
       }

       void KitePtrn()
       {
           System.out.println("---------- Kite Pattern ---------\n");
         int i , j ;
         for(i = 1 ; i <= 16 ;i++)
         {
            for(j= 1  ; j <= 13 ; j++ )
            {
                System.out.print((i<=7)?((j+i==8)||(j-i==6)||(j==7&&i<=13)||(i==7&&j>=1))?"X ":"  ":(i<=16)?((i-j==6)||(i+j==20)||(j==7&&i<=13)||(i==16&&j>=5&&j<=9))?"X ":"  ":"  ");
            }
            System.out.println();
         }
       }

       void ChairPtrn()
       {
          System.out.println("---------- Chair Pattern ---------\n");
         int i , j ;
         for(i = 1 ; i <= 15 ;i++)
         {
            for(j= 1  ; j <= 25 ; j++ )
            {
                System.out.print((i<=6)?(j>=6&&j<=10)?((i==1&&j>=6)||(i==6&&j>=6)||(j==6&&i>=1)||(j==10&&i>=1))?"X ":"  ":"  ":((i+j==12&&j>=3)||(i+j==16&&j>=7)||(i==9&&j>=3&&j<=7)||(i<=13&&i>=10&&j==3)||(i<=13&&i>=10&&j==7)||(i<=10&&j==10)||(i<=10&&j==6))?"X ":"  ");
            }
            System.out.println();
         }
       }

        void cube()
       {
         System.out.println("---------- Cube Pattern ---------\n");
        int i, j;
        for ( i = 1 ; i <= 10 ; i++){
            for ( j = 1 ; j <= 10 ; j++){
                System.out.print((!(i==j&&i>=7))?((i==1&&j<=7)||(j==1&&i<=7)||(i==7&&j<=7)||(i<=7&&j==7))?"X ":(i>=4&&j>=4)?((i==4&&j>=4)||(i>=4&&j==4)||(i==10&&j>=4)||(i>=4&&j==10))?"X ":"  ":((i==j)||(i-j==7)||(j-i==6))?"X ":"  ":"X ");
            }
            System.out.println();
         }
       }

       void cubied()
       {
               System.out.println("---------- Cubied Pattern ---------\n");
         int i , j ;
         for(i = 1 ; i <= 15 ;i++)
         {
            for(j= 1  ; j <= 25 ; j++ )
            {
                System.out.print((i<=10)?(j<=20)?((i==1&&j>=1)||(j==1&&i>=1)||(j==20&&i>=1)||(i==10&&j>=1))?"X ":((i>=6&&j==5)||(i==6&&j>=5)||(i==j&&i<=6))?"X ":"  ":((i==6&&j<=25)||(j==25&&i>=6)||(j-i==20))?"X ":"  ":((j==5&&i<=15)||(j>=5&i==15)||(j==25&&i<=15)||(i-j==10)||(j-i==10))?"X ":"  ");
            }
            System.out.println();
         }
       }

       void portal()
       {
            System.out.println("---------- The Portal ---------\n");
         int i , j ;
         for(i = 1 ; i <= 15 ;i++)
         {
            for(j= 1  ; j <= 25 ; j++ )
            {
                System.out.print((i>=6)?(j<=9)?((i>=6&&j==1)||(i==6&&j<=9)||(i==15&&j<=9)||(j==9&&i>=6))?"X ":((j==3&&i>=9)||(j==7&&i>=9)||(i==9&&j>=3&&j<=7)||(j==5&&i>=10))?"X ":"  ":((j>=9&&i==6)||(i==15&&j>=9)||(i>=6&&j==25))?"X ":"  ":((i+j==6)||(j-i==4))?"X ":(i==1&&j>=5&&j<=21)?"X ":(j-i==20)?"X ":"  ");
            }
            System.out.println();
         }
       }

       void FarmHouse()
       {
           System.out.println("---------- Farm House ---------\n");
         int i , j ;
         for(i = 1 ; i <= 37 ;i++)
         {
            for(j= 1  ; j <= 45 ; j++ )
            {
                System.out.print((i<=9)?((i+j==10&&j<=9)||(j-i==8)||(i==9&&j>=1&&j<=17))?". ":"  ":((i==10&&j>=2&&j<=16)||(i==11&&j>=2&&j<=16))?". ":((j==3&&i>=12&&i<=22)||(j==4&&i>=12&&i<=22)||(j==14&&i>=12&&i<=22)||(j==15&&i>=12&&i<=22)||((j==6&&i>=15&&i<=21)||(i==15&&j>=6&&j<=9)||(j==9&&i>=15&&i<=21)))?". ":(i==18&&j==7)?"| ":((i==22&&j>=2&&j<=16)||(i==23&&j>=2&&j<=16))?". ":(j==3&&i>=24&&i<=34)||(j==4&&i>=24&&i<=34)||(j==14&&i>=24&&i<=34)||(j==15&&i>=24&&i<=34)||((j==6&&i>=27&&i<=33)||(i==27&&j>=6&&j<=9)||(j==9&&i>=27&&i<=33))?". ":(i==30&&j==7)?"| ":((i==34&&j>=2&&j<=16)||(i==35&&j>=1&&j<=17)||((i==36&&j>=1&&j<=17)||((i==37&&j>=1))))?". ":(j>=24&&j<=28)?(((i+j==48&&i>=22&&i<=24)||(j-i==4&&i>=22&&i<=24)||(i==24&&j>=24&&j<=28)||(i+j==51&&i>=25&&i<=27)||(j-i==1&&i>=25&&i<=27)||(i==27&&j>=24&&j<=28)||(i+j==54&&i>=28&&i<=30)||(i-j==2&&i>=28&&i<=30)||(i==30&&j>=24&&j<=28)||(j==26&&i>=31)))?". ":"  ":(j>=31&&j<=35)?(((i+j==55&&i>=22&&i<=24)||(j-i==11&&i>=22&&i<=24)||(i==24&&j>=31&&j<=35)||(i+j==58&&i>=25&&i<=27)||(j-i==8&&i>=25&&i<=27)||(i==27&&j>=31&&j<=35)||(i+j==61&&i>=28&&i<=30)||(j-i==5&&i>=28&&i<=30)||(i==30&&j>=31&&j<=35)||(j==33&&i>=31)))?". ":"  ":(j>=38&&j<=42)?(((i+j==62&&i>=22&&i<=24)||(j-i==18&&i>=22&&i<=24)||(i==24&&j>=38&&j<=42)||(i+j==65&&i>=25&&i<=27)||(j-i==15&&i>=25&&i<=27)||(i==27&&j>=38&&j<=42)||(i+j==68&&i>=28&&i<=30)||(j-i==12&&i>=28&&i<=30)||(i==30&&j>=38&&j<=42)||(j==40&&i>=31)))?". ":"  ":"  ");
            }
            System.out.println();
         }
       }

       void VaultX()
       {
    
        System.out.println("---------- Castle Twin ---------\n");
         int i , j ;
        for(i = 1 ; i <= 15 ; i++)
        {
         for(j = 1 ; j <= 15 ; j++)
         {
            System.out.print(((i==1&&j>=1)||(j==1&&j>=1)||(i==15&&j>=1)|(j==15&&i>=1))?"X ":((i>=6&&i<=10&&j>=6&&j<=10)||(i==j)||(i+j==16))?"X ":"  ");
         }
         System.out.println();
        }
    }

    static void MainModule()
    {
        System.out.println("Pattern Generator");
        System.out.println("1. Square Pattern\t\t2. Triangle \n3. RightTriangle\t\t4. LeftTriangle");
        System.out.println("5. Inverse-RightTriangle\t6. Inverse-LeftTriangle");
        System.out.println("7. Star-Fram\t\t\t8. Astrogrid\n9. Swastik\t\t\t10. Fancy-Hourglass");
        System.out.println("11. Lumen\t\t\t12. Castle Grid\n13. Castle Twin\t\t\t14. Kite Pattern");
        System.out.println("15. Vault X\t\t\t16. Chir Pattern\n17. Cube Pattern\t\t18. Cubied Pattern");
        System.out.println("19. The Portal\t\t\t20. Farm-House");
        String c;
        System.out.println("Choose any one of them....");
        c = JOptionPane.showInputDialog("Enter Your Choice --- ");
        PatternProject p = new PatternProject();
        if (c.equals("1")){
            p.SquarePattern();
        }
        else if (c.equals("2")){
            p.Triangle();
        }
        else if(c.equals("3")){
            p.RightTriangle();
        }
         else if(c.equals("4")){
            p.LeftTriangle();
        }
         else if(c.equals("5")){
            p.InverseRightTriangle();
        }
         else if(c.equals("6")){
            p.InverseLeftTriangle();
        }
        
        else if(c.equals("7")){
            p.StarFram();
        }
        else if(c.equals("8")){
            p.Astrogrid();
        }
          else if(c.equals("9")){
            p.Swastik();
        }
         else if(c.equals("10")){
            p.FancyHourglass();
        }
         else if(c.equals("11")){
            p.Lumen();
        }
        else if(c.equals("12")){
            p.CastleGrid();
        }
         else if(c.equals("13")){
            p.CastleTwin();
        }
        else if(c.equals("14")){
            p.KitePtrn();
        }
        else if(c.equals("15")){
            p.VaultX();
        }
        else if(c.equals("16")){
            p.ChairPtrn();
        }
        else if(c.equals("17")){
             p.cube();
        }
        else if(c.equals("18")){
            p.cubied();
        }
        else if(c.equals("19")){
            p.portal();
        }
        else if(c.equals("20")){
            p.FarmHouse();
        }
        System.out.println("\nDo you want to continue.. Press 1 else any key");
        c = JOptionPane.showInputDialog("Enter Your Choice --- ");
        if (c.equals("1")){
            MainModule();
        }
    }
    public static void main(String args[]){
        MainModule();
    }
}