package v93;

import java.util.Comparator;

/* loaded from: classes13.dex */
public class u implements Comparator {
    public u(i iVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((yt0.b) obj).f439322j;
        long j17 = ((yt0.b) obj2).f439322j;
        if (j16 > j17) {
            return 1;
        }
        return j16 < j17 ? -1 : 0;
    }
}
