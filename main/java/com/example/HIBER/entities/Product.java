package com.example.HIBER.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//@Data//what actually generates at compile time
//@AllArgsConstructor
//@NoArgsConstructor
////@Builder @Builder = a helper that lets you create an object step-by-step instead of using a big constructor.
////Use it for DTOs/simple classes, not for JPA entities because the database controls entity creation.
//@Entity
//@Table(name="hey",
//    uniqueConstraints = {
//            @UniqueConstraint(name = "sku_unique", columnNames = {"sku"}),
//            @UniqueConstraint(name = "title_price_uniqu", columnNames = {"title", "price"})
//
//            //columns should be unique
//    }
//    ,indexes = {
//
//        @Index(name = "sku_index",columnList= "sku")
//})
////we can also use @table (name= "emp" ,catalog
//public class Product {
//    @Id
//    //spring.jpa.hibernate.ddl{DDL = Data Definition Language → commands that create/change tables}-auto=update/create {create new table}/validate{to check if the table and the entities are same}
//    // /createdrop{to create new table as our server runs or drop as server stops}/none{when we don't want to change anything
//
//    //common hibernatew configuration ddl=all commands for schema
//// spring.jpa.show-sql=true {hey hibernate every query you are creating for us that}
////    spring.jpa.properties.hibernate.format_sql=true{just more formatted way of presenting the used queuries}
//    //spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL
//    //5Dialect (Optional){the rule that hibernate will use  to convert our jpql to the corresponding language}
//    //but nowadays we do not need this because spring chooses this automatically
//    //all these configurations in th eapplication layer
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    // we also have @colunm annotation we can define the colunm names inside each field ex
//    //@colunm (name="name" ,nullable=false,length= 50}
//    @Column(nullable = false,length =20)
//    private Long id;
//    private String sku;
//    @Column(name = "title_x")
//    private String title;
//    private BigDecimal price;
//    private    Integer quantity;
//    @CreationTimestamp //data base to create created and updated timestamp
//    private LocalDateTime createdAt;
//    //it will be converted to kabab case like data is converted from camel to kabab case created_at
//    //as java follows camel and databse follows kabab
//    @UpdateTimestamp
//    private LocalDateTime updatedAt;
//
//}//ye saare Table ke andar aate hai
////✅ catalog = "employee_catalog"
////Tells Hibernate which database catalog to use (mostly for MySQL/Oracle). Usually ignored in most setups.
////✅ schema = "hr"
//
////Tells Hibernate to create/find the table inside hr schema. Schema = a folder inside the database that holds tables.
//// ✅ uniqueConstraints = @UniqueConstraint(columnNames = {"email"})
////
////Forces email column to be UNIQUE → database will reject duplicate emails.
////
////✅ @Index(name = "idx_name", columnList = "name")
////
////Creates a database index on name column → makes search by name faster.
////
////✅ @Index(name = "idx_department", columnList = "department")
////
//
////Creates a database index on department column → makes filtering by department faster.
////we also have to defnne data sources in application properties
@Entity
@Table(
        name = "hey",
        uniqueConstraints = {
                @UniqueConstraint(name = "sku_unique", columnNames = {"sku"}),
                @UniqueConstraint(name = "title_price_unique", columnNames = {"title_x", "price"})
        },
        indexes = {
                @Index(name = "sku_index", columnList = "sku")
        }
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(name = "title_x", nullable = false)
    private String title;

    @Column(nullable = false)
    private BigDecimal price;

    private Integer quantity;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
//hibernate is the orm to convert from object to relational atabase taken
//care by hibernate hibernate implements jpa(it is set of rules that u will have to take care about in order to work with us)
//for understanding>jpa as the interface and hibernaste as the concrete class that will implement all those functions
//so hibernate have to impement all the functions that are there in the jpa
//like columns wagera wagera wuth @column we have other apps also but hibernate is the most widely used it not only provides use orm but optimized and scalable
//so that we can work with multiple databases
// now on top of that we have spring data jpa helps use build woh wale methods that we read of the repository basically a crud repository
//without single code with prewritten methods
//in jpa we have to write our own queries in the format of jpql then jpql will be converted to the sql queries by this hibernate
//and also java objects to table so this is how the whole pictures works
//hibernate good performance hoti hai object relational mapping ye ek standard implementatio hai of java persistence api  joki ek type ki standard specification hai