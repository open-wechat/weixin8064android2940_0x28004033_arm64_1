package od2;

import java.util.Comparator;
import wq4.jo1;
import wq4.tj3;

/* loaded from: classes.dex */
public final class t5 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        tj3 tj3Var = (tj3) obj2;
        float integer = tj3Var.getInteger(1);
        jo1 jo1Var = (jo1) tj3Var.getCustom(0);
        Float fValueOf = Float.valueOf(integer * (jo1Var != null ? jo1Var.getFloat(9) : 0.0f));
        tj3 tj3Var2 = (tj3) obj;
        float integer2 = tj3Var2.getInteger(1);
        jo1 jo1Var2 = (jo1) tj3Var2.getCustom(0);
        return rh5.a.b(fValueOf, Float.valueOf(integer2 * (jo1Var2 != null ? jo1Var2.getFloat(9) : 0.0f)));
    }
}
