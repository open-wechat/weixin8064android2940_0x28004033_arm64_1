package fl0;

import com.tencent.mm.matrix.battery.ProcessTracker$ProcessCallStats;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes11.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b4 f231027d = new b4();

    public b4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ProcessTracker$ProcessCallStats processTracker$ProcessCallStats = (ProcessTracker$ProcessCallStats) obj;
        boolean z16 = true;
        if (!(processTracker$ProcessCallStats.f64686g.length() == 0)) {
            String PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            if (!kotlin.jvm.internal.o.b(processTracker$ProcessCallStats.f64686g, yh.i.h(PROCESS_MAIN))) {
                z16 = false;
            }
        }
        return Boolean.valueOf(z16);
    }
}
