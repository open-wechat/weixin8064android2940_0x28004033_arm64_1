package d70;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes4.dex */
public final class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long lValueOf;
        Long lValueOf2;
        Map.Entry entry = (Map.Entry) obj2;
        synchronized (entry.getValue()) {
            lValueOf = Long.valueOf(((a) entry.getValue()).a());
        }
        Map.Entry entry2 = (Map.Entry) obj;
        synchronized (entry2.getValue()) {
            lValueOf2 = Long.valueOf(((a) entry2.getValue()).a());
        }
        return rh5.a.b(lValueOf, lValueOf2);
    }
}
