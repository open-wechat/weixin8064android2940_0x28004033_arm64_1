package fl0;

import com.tencent.mm.matrix.battery.ProcessTracker$ProcessCallStats;
import java.util.Comparator;

/* loaded from: classes10.dex */
public final class i4 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((ProcessTracker$ProcessCallStats) obj2).f64688i), Long.valueOf(((ProcessTracker$ProcessCallStats) obj).f64688i));
    }
}
