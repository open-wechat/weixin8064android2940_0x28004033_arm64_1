package vh;

import java.util.Comparator;

/* loaded from: classes11.dex */
public class f implements Comparator {
    public f(h hVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((c) obj2).f381614d - ((c) obj).f381614d;
        if (j16 > 0) {
            return 1;
        }
        return j16 == 0 ? 0 : -1;
    }
}
