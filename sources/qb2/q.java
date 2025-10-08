package qb2;

import wq4.lg1;
import wq4.su1;

/* loaded from: classes3.dex */
public abstract class q {
    public static final boolean a(lg1 lg1Var) {
        kotlin.jvm.internal.o.g(lg1Var, "<this>");
        int integer = lg1Var.getInteger(2);
        f4[] f4VarArr = f4.f334349d;
        return integer == 0;
    }

    public static final boolean b(su1 su1Var) {
        kotlin.jvm.internal.o.g(su1Var, "<this>");
        int integer = su1Var.getInteger(10);
        f4[] f4VarArr = f4.f334349d;
        return integer == 0;
    }

    public static final boolean c(su1 su1Var, lg1 lg1Var) {
        kotlin.jvm.internal.o.g(su1Var, "<this>");
        if (lg1Var == null) {
            return false;
        }
        if (b(su1Var)) {
            return su1Var.getInteger(0) == lg1Var.getInteger(0);
        }
        int integer = su1Var.getInteger(10);
        f4[] f4VarArr = f4.f334349d;
        if (integer == 1) {
            return kotlin.jvm.internal.o.b(su1Var.getString(9), lg1Var.getString(1));
        }
        return false;
    }

    public static final boolean d(su1 su1Var, su1 su1Var2) {
        kotlin.jvm.internal.o.g(su1Var, "<this>");
        if (su1Var2 == null) {
            return false;
        }
        if (b(su1Var)) {
            return su1Var.getInteger(0) == su1Var2.getInteger(0);
        }
        int integer = su1Var.getInteger(10);
        f4[] f4VarArr = f4.f334349d;
        if (integer == 1) {
            return kotlin.jvm.internal.o.b(su1Var.getString(9), su1Var2.getString(9));
        }
        return false;
    }

    public static final String e(su1 su1Var) {
        kotlin.jvm.internal.o.g(su1Var, "<this>");
        String string = su1Var.getString(9);
        if (string == null || string.length() == 0) {
            string = String.valueOf(su1Var.getInteger(0));
        }
        return string == null ? "" : string;
    }

    public static final boolean f(su1 su1Var) {
        kotlin.jvm.internal.o.g(su1Var, "<this>");
        String string = su1Var.getString(7);
        if (!(string == null || string.length() == 0)) {
            return false;
        }
        String string2 = su1Var.getString(9);
        return !(string2 == null || string2.length() == 0);
    }

    public static final lg1 g(su1 su1Var) {
        kotlin.jvm.internal.o.g(su1Var, "<this>");
        lg1 lg1Var = new lg1();
        lg1Var.set(1, su1Var.getString(9));
        lg1Var.set(0, Integer.valueOf(su1Var.getInteger(0)));
        lg1Var.set(2, Integer.valueOf(su1Var.getInteger(10)));
        return lg1Var;
    }

    public static final String h(lg1 lg1Var) {
        kotlin.jvm.internal.o.g(lg1Var, "<this>");
        return lg1Var.getInteger(0) + '+' + lg1Var.getString(1) + '+' + lg1Var.getInteger(2);
    }
}
