package fl0;

import com.tencent.mm.matrix.battery.ProcessTracker$ProcessCallStats;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes11.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a4 f231016d = new a4();

    public a4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = ((ProcessTracker$ProcessCallStats) obj).f64685f;
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        return Boolean.valueOf(!kotlin.jvm.internal.o.b(str, yh.i.h(PROCESS_MAIN)));
    }
}
