package rd5;

import android.util.Pair;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class l0 implements Comparator {
    public l0(t0 t0Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Integer.compare(((Integer) ((Pair) obj2).second).intValue(), ((Integer) ((Pair) obj).second).intValue());
    }
}
