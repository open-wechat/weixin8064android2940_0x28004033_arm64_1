package fl0;

import com.tencent.mm.matrix.battery.ProcessTracker$ProcessCallStats;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes11.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d4 f231045d = new d4();

    public d4() {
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
