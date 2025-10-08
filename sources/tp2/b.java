package tp2;

import kotlin.jvm.internal.o;
import wq4.um2;

/* loaded from: classes7.dex */
public abstract class b {
    public static final int a(um2 um2Var) {
        o.g(um2Var, "<this>");
        String string = um2Var.getString(17);
        return string == null || string.length() == 0 ? um2Var.getInteger(13) : um2Var.getInteger(18);
    }

    public static final String b(um2 um2Var) {
        o.g(um2Var, "<this>");
        String string = um2Var.getString(17);
        return string == null || string.length() == 0 ? um2Var.getString(14) : um2Var.getString(19);
    }
}
