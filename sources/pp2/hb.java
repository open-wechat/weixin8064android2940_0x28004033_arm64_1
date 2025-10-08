package pp2;

import wq4.rh4;

/* loaded from: classes9.dex */
public abstract class hb {
    public static final boolean a(rh4 rh4Var) {
        if (rh4Var == null) {
            return true;
        }
        String string = rh4Var.getString(0);
        if (string == null || string.length() == 0) {
            String string2 = rh4Var.getString(1);
            if (string2 == null || string2.length() == 0) {
                String string3 = rh4Var.getString(4);
                if (string3 == null || string3.length() == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
