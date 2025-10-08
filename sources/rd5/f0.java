package rd5;

import android.util.Pair;

/* loaded from: classes6.dex */
public class f0 extends Pair {
    public f0(t0 t0Var, String str, Integer num) {
        super(str, num);
    }

    @Override // android.util.Pair
    public String toString() {
        return "(" + ((String) ((Pair) this).first) + " -> " + ((Pair) this).second + ")";
    }
}
