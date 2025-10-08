package po;

import android.util.Pair;
import java.util.Comparator;

/* loaded from: classes.dex */
public class d implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((Integer) ((Pair) obj2).second).intValue() - ((Integer) ((Pair) obj).second).intValue();
    }
}
