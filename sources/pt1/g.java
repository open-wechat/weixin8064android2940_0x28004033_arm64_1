package pt1;

import wq4.gg0;

/* loaded from: classes10.dex */
public abstract class g {
    public static boolean a(gg0 gg0Var) {
        if (gg0Var == null) {
            return false;
        }
        return b(gg0Var.f399878n, 1);
    }

    public static boolean b(int i16, int i17) {
        return (i16 & i17) == i17;
    }

    public static boolean c(gg0 gg0Var) {
        if (!(gg0Var == null ? false : b(gg0Var.f399877m, 4))) {
            if (!(gg0Var == null ? false : b(gg0Var.f399877m, 8))) {
                return false;
            }
        }
        return true;
    }
}
