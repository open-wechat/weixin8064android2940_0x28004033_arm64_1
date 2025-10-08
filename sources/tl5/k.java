package tl5;

import pl5.k0;

/* loaded from: classes14.dex */
public abstract class k {
    public static String a(k0 k0Var) {
        String strE = k0Var.e();
        String strG = k0Var.g();
        if (strG == null) {
            return strE;
        }
        return strE + '?' + strG;
    }
}
