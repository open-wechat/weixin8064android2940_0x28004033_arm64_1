package a90;

import android.content.Intent;
import com.tencent.mm.network.AccInfo;
import com.tencent.mm.network.g1;
import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.b2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes8.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f1758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f1759e;

    public z(p0 p0Var, Intent intent) {
        this.f1759e = p0Var;
        this.f1758d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        AccInfo accInfo;
        try {
            g1 g1VarC = u2.c();
            if (g1VarC == null || (accInfo = g1VarC.f67861n) == null || !accInfo.isLogin() || b2.X()) {
                return;
            }
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (m0.c(8, 86400000L, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_new_install_app_max_report_count, 10))) {
                byte[] bArrRa = xc3.r.INSTANCE.ra(this.f1758d);
                hs6 hs6Var = new hs6();
                nh5 nh5Var = new nh5();
                nh5Var.d(bArrRa);
                hs6Var.f401016r = nh5Var;
                this.f1759e.da(540999696, hs6Var.toByteArray(), false);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "report error: " + th6, null);
        }
    }
}
