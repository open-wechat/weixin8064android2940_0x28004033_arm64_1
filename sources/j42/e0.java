package j42;

import wq4.c40;
import wq4.q04;

/* loaded from: classes2.dex */
public abstract class e0 {
    public static final int a(q04 q04Var) {
        if (q04Var != null && q04Var.getInteger(2) == 9) {
            return 2;
        }
        if (q04Var != null) {
            c40 c40Var = (c40) q04Var.getCustom(21);
            if (c40Var != null && c40Var.f396132m) {
                return 1;
            }
        }
        return 0;
    }

    public static final boolean b(q04 q04Var) {
        if (q04Var == null) {
            return true;
        }
        c40 c40Var = (c40) q04Var.getCustom(21);
        return !(c40Var != null && c40Var.f396132m);
    }
}
