package fl0;

import android.os.health.TimerStat;
import java.util.Comparator;

/* loaded from: classes9.dex */
public final class j2 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((TimerStat) ((oh5.l) obj).f319908e).getTime()), Long.valueOf(((TimerStat) ((oh5.l) obj2).f319908e).getTime()));
    }
}
