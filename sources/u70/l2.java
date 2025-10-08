package u70;

import wq4.i95;
import wq4.j95;

/* loaded from: classes.dex */
public abstract class l2 {
    public static final int a(i95 i95Var) {
        int i16;
        kotlin.jvm.internal.o.g(i95Var, "<this>");
        j95 j95Var = (j95) i95Var.getCustom(5);
        if (j95Var == null) {
            return 0;
        }
        if (j95Var.getInteger(0) == 1) {
            if (j95Var.getInteger(1) == 0) {
                return 1;
            }
            return j95Var.getInteger(1) == 1 ? 2 : 0;
        }
        if (j95Var.getInteger(0) != 2) {
            return 0;
        }
        if (j95Var.getInteger(1) == 0) {
            i16 = 3;
        } else {
            if (j95Var.getInteger(1) != 1) {
                return 0;
            }
            i16 = 4;
        }
        return i16;
    }
}
