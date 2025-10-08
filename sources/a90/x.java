package a90;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes11.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc3.q f1752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f1753e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1754f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f1755g;

    public x(p0 p0Var, xc3.q qVar, String str, int i16) {
        this.f1755g = p0Var;
        this.f1752d = qVar;
        this.f1753e = str;
        this.f1754f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArrPh;
        int i16 = this.f1754f;
        xc3.q qVar = this.f1752d;
        try {
            int i17 = qVar.f422376b;
            if ((i17 == 1 || i17 == 2) && (bArrPh = xc3.r.INSTANCE.ph(this.f1753e, true)) != null && bArrPh.length != 0) {
                if (qVar.f422376b == 1) {
                    int i18 = 10;
                    int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_normsg_common_evil_click_report_count_daily, 10);
                    if (iSa >= 0) {
                        i18 = iSa;
                    }
                    if (!m0.c(11, 86400000L, i18)) {
                        return;
                    }
                }
                hs6 hs6Var = new hs6();
                nh5 nh5Var = new nh5();
                nh5Var.d(bArrPh);
                hs6Var.f401006e = nh5Var;
                nh5 nh5Var2 = new nh5();
                nh5Var2.d(com.tencent.mm.normsg.j.e(1008));
                hs6Var.f401007f = nh5Var2;
                this.f1755g.da(i16, hs6Var.toByteArray(), false);
                m2.j("MicroMsg.SecInfoReporterImpl", "[+] report eci suc, context=" + i16, null);
            }
        } catch (Throwable th6) {
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report eci error, msg:" + th6, null);
        }
    }
}
