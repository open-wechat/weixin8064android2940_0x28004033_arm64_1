package fl0;

import com.tencent.mm.matrix.battery.AccNetworkStats;

/* loaded from: classes11.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v3 f231214d = new v3();

    public v3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        d dVar = AccNetworkStats.Companion;
        AccNetworkStats accStats = w3.f231231a.a();
        dVar.getClass();
        kotlin.jvm.internal.o.g(accStats, "accStats");
        if ((!accStats.getAccRxStats().isEmpty()) || (!accStats.getAccTxStats().isEmpty())) {
            String str = com.tencent.mm.app.z.f51272c;
            kotlin.jvm.internal.o.f(str, "getProcessName(...)");
            accStats.setAccProcName(str);
            tg.k.f364306a.b("key_proc_network_stats_prefix" + yh.i.h(accStats.getAccProcName()), accStats, "full-charge-proc-life-stats.bin");
        }
        return oh5.f0.f319900a;
    }
}
