package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;

/* loaded from: classes11.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f231179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(u0 u0Var) {
        super(0);
        this.f231179d = u0Var;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        b bVar = AccBinderCallsStats.Companion;
        AccBinderCallsStats accProxyCallsStats = this.f231179d.c();
        bVar.getClass();
        kotlin.jvm.internal.o.g(accProxyCallsStats, "accProxyCallsStats");
        if (!accProxyCallsStats.getAccBinderCallsStats().isEmpty()) {
            String str = com.tencent.mm.app.z.f51272c;
            kotlin.jvm.internal.o.f(str, "getProcessName(...)");
            accProxyCallsStats.setAccProcName(str);
            tg.k.f364306a.b("key_proc_binder_calls_prefix_" + yh.i.h(accProxyCallsStats.getAccProcName()), accProxyCallsStats, "full-charge-proc-life-stats.bin");
        }
        return oh5.f0.f319900a;
    }
}
