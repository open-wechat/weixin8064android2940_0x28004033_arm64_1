package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;

/* loaded from: classes11.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final l0 f231105d = new l0();

    public l0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        AccBinderCallsStats accBinderCallsStats = new AccBinderCallsStats();
        String str = com.tencent.mm.app.z.f51272c;
        kotlin.jvm.internal.o.f(str, "getProcessName(...)");
        accBinderCallsStats.setAccProcName(str);
        return accBinderCallsStats;
    }
}
