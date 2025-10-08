package dh;

import java.util.Comparator;

/* loaded from: classes11.dex */
public class d2 implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((h2) obj).f211370b - ((h2) obj2).f211370b;
        if (j16 == 0) {
            return 0;
        }
        return j16 > 0 ? -1 : 1;
    }
}
