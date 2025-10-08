package fl0;

import com.tencent.mm.matrix.battery.BinderTracker$Timer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class j1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Iterator it = ((Map) ((oh5.l) obj).f319908e).values().iterator();
        long j16 = 0;
        long j17 = 0;
        while (it.hasNext()) {
            j17 += ((BinderTracker$Timer) it.next()).f64682e;
        }
        Long lValueOf = Long.valueOf(j17);
        Iterator it5 = ((Map) ((oh5.l) obj2).f319908e).values().iterator();
        while (it5.hasNext()) {
            j16 += ((BinderTracker$Timer) it5.next()).f64682e;
        }
        return rh5.a.b(lValueOf, Long.valueOf(j16));
    }
}
