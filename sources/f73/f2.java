package f73;

import java.util.Comparator;

/* loaded from: classes11.dex */
public class f2 implements Comparator {
    public f2(g2 g2Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((d1) obj).f226379b - ((d1) obj2).f226379b;
        if (j16 > 0) {
            return 1;
        }
        return j16 == 0 ? 0 : -1;
    }
}
