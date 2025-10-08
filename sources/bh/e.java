package bh;

import java.util.Comparator;
import java.util.Map;
import yg.x2;

/* loaded from: classes11.dex */
public class e implements Comparator {
    public e(g gVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long jLongValue = ((Long) ((x2) ((Map.Entry) obj).getValue()).f436542a).longValue() - ((Long) ((x2) ((Map.Entry) obj2).getValue()).f436542a).longValue();
        if (jLongValue == 0) {
            return 0;
        }
        return jLongValue > 0 ? -1 : 1;
    }
}
