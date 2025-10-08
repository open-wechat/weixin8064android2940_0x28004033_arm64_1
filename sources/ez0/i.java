package ez0;

import android.util.Pair;
import java.util.Comparator;

/* loaded from: classes10.dex */
public class i implements Comparator {
    public i(j jVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((Integer) ((Pair) obj).first).compareTo((Integer) ((Pair) obj2).first);
    }
}
