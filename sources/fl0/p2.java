package fl0;

import android.os.health.TimerStat;
import java.util.Comparator;

/* loaded from: classes9.dex */
public final class p2 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        oh5.l lVar = (oh5.l) obj;
        int iIntValue = ((Number) lVar.f319907d).intValue();
        long time = ((TimerStat) lVar.f319908e).getTime();
        if (iIntValue == 10061) {
            time /= 1000;
        }
        Long lValueOf = Long.valueOf(time);
        oh5.l lVar2 = (oh5.l) obj2;
        int iIntValue2 = ((Number) lVar2.f319907d).intValue();
        TimerStat timerStat = (TimerStat) lVar2.f319908e;
        return rh5.a.b(lValueOf, Long.valueOf(iIntValue2 == 10061 ? timerStat.getTime() / 1000 : timerStat.getTime()));
    }
}
