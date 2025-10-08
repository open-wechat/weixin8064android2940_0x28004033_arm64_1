package k65;

import java.util.Comparator;

/* loaded from: classes13.dex */
public class m implements Comparator {
    public m(n nVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16 = ((q) obj).f286700b;
        int i17 = ((q) obj2).f286700b;
        if (i17 < i16) {
            return 1;
        }
        return i16 < i17 ? -1 : 0;
    }
}
