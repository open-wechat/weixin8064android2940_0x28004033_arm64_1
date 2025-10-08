package f73;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;

/* loaded from: classes11.dex */
public class b2 implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f226362a;

    public b2(d2 d2Var) {
        this.f226362a = d2Var;
    }

    public void a(int i16, c1 c1Var) {
        d2 d2Var = this.f226362a;
        d2Var.f226384a.f226417u = System.currentTimeMillis();
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv callback errType[%d] lastScanTime[%d], result[%s][%s]", Integer.valueOf(i16), Long.valueOf(d2Var.f226384a.f226417u), d2Var.f226384a.f226419w, c1Var);
        d2Var.f226384a.f226419w = null;
        if (i16 != 0 || c1Var.f226374j) {
            return;
        }
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_WECHAT_FILE_SCAN_LAST_TIME_LONG, Long.valueOf(d2Var.f226384a.f226417u));
        rg0.j1.i();
        rg0.j1.u().d().i(false);
        try {
            g2.aa(d2Var.f226384a, c1Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.SubCoreBaseMonitor", e16, "doReportSDInfo err!", new Object[0]);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(418L, 6L, 1L, true);
        }
    }
}
