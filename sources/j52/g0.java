package j52;

import java.util.Comparator;
import wq4.jo1;
import wq4.q00;

/* loaded from: classes.dex */
public final class g0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f277006d;

    public g0(v1 v1Var) {
        this.f277006d = v1Var;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16;
        float f16;
        q00 q00Var = (q00) obj;
        q00 q00Var2 = (q00) obj2;
        int integer = q00Var.getInteger(1);
        v1 v1Var = this.f277006d;
        int i17 = 0;
        if (integer > 0 && q00Var2.getInteger(1) > 0) {
            jo1 jo1Var = (jo1) v1Var.E.get(q00Var2.getString(0));
            i16 = jo1Var != null ? (int) jo1Var.getFloat(9) : 0;
            jo1 jo1Var2 = (jo1) v1Var.E.get(q00Var.getString(0));
            if (jo1Var2 != null) {
                f16 = jo1Var2.getFloat(9);
                i17 = (int) f16;
            }
        } else {
            if (q00Var.getInteger(1) != 0 || q00Var2.getInteger(1) != 0) {
                return q00Var2.getInteger(1) - q00Var.getInteger(1);
            }
            jo1 jo1Var3 = (jo1) v1Var.E.get(q00Var2.getString(0));
            i16 = jo1Var3 != null ? (int) jo1Var3.getFloat(9) : 0;
            jo1 jo1Var4 = (jo1) v1Var.E.get(q00Var.getString(0));
            if (jo1Var4 != null) {
                f16 = jo1Var4.getFloat(9);
                i17 = (int) f16;
            }
        }
        return i16 - i17;
    }
}
