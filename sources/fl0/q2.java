package fl0;

import android.os.health.TimerStat;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class q2 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Iterator it = ((Map) ((oh5.l) obj).f319908e).values().iterator();
        long time = 0;
        long time2 = 0;
        while (it.hasNext()) {
            time2 += ((TimerStat) it.next()).getTime();
        }
        Long lValueOf = Long.valueOf(time2);
        Iterator it5 = ((Map) ((oh5.l) obj2).f319908e).values().iterator();
        while (it5.hasNext()) {
            time += ((TimerStat) it5.next()).getTime();
        }
        return rh5.a.b(lValueOf, Long.valueOf(time));
    }
}
