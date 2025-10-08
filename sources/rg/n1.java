package rg;

import com.tencent.matrix.battery.TaskProfiler$Timer;
import java.util.Comparator;

/* loaded from: classes10.dex */
public final class n1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((TaskProfiler$Timer) ((oh5.l) obj2).f319908e).f33962e), Long.valueOf(((TaskProfiler$Timer) ((oh5.l) obj).f319908e).f33962e));
    }
}
