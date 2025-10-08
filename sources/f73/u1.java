package f73;

import com.tencent.mm.sdk.platformtools.m2;
import tq4.pf;

/* loaded from: classes8.dex */
public class u1 implements Runnable {
    public u1(g2 g2Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.SubCoreBaseMonitor", "reportECDHAuth USE_ECDH[%s] USE_ML[%b]", Boolean.valueOf(pf.f366649a), Boolean.valueOf(pf.f366650b));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(148L, pf.f366649a ? 100L : 101L, 1L, true);
        g0Var.idkeyStat(148L, pf.f366650b ? 102L : 103L, 1L, true);
    }
}
