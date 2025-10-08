package f73;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.text.SimpleDateFormat;
import java.util.Date;
import tq4.lf;

/* loaded from: classes8.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f226524d;

    public q1(g2 g2Var) {
        this.f226524d = g2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue;
        long jLongValue;
        try {
            rg0.j1.i();
            iIntValue = ((Integer) rg0.j1.u().d().m(y2.USERINFO_INSTALL_FIRST_CLIENT_VERSION_INT, 0)).intValue();
            rg0.j1.i();
            jLongValue = ((Long) rg0.j1.u().d().m(y2.USERINFO_INSTALL_FIRST_TIME_LONG, 0L)).longValue();
        } catch (Exception e16) {
            e = e16;
        }
        try {
            long jDa = g2.da(this.f226524d);
            boolean z16 = iIntValue <= 0 || lf.f366626g == iIntValue;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(iIntValue);
            sb6.append(";");
            sb6.append(lf.f366626g);
            sb6.append(";");
            sb6.append(z16 ? 1 : 0);
            sb6.append(";");
            sb6.append(new SimpleDateFormat("yyyyMMdd").format(new Date(jLongValue)));
            sb6.append(";");
            sb6.append(jDa);
            String string = sb6.toString();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(418L, 1L, 1L, true);
            g0Var.g(13778, false, false, true, 3, 1, string);
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerreportVersion install result[%s]", string);
        } catch (Exception e17) {
            e = e17;
            m2.n("MicroMsg.SubCoreBaseMonitor", e, "reportVersion err!", new Object[0]);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(418L, 2L, 1L, true);
        }
    }
}
