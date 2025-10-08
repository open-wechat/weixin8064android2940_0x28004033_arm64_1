package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;

/* loaded from: classes11.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final v0 f231208d = new v0();

    public v0() {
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
