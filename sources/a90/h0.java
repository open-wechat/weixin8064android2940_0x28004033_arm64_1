package a90;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes11.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f1711d;

    public h0(p0 p0Var) {
        this.f1711d = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            xc3.r rVar = xc3.r.INSTANCE;
            byte[] bArrUg = rVar.Ug("ce_pp");
            if (bArrUg == null) {
                m2.j("MicroMsg.SecInfoReporterImpl", "[+] pci is null", null);
                return;
            }
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrUg);
            hs6Var.f401006e = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(rVar.l());
            hs6Var.f401007f = nh5Var2;
            this.f1711d.da(540999713, hs6Var.toByteArray(), false);
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report pci suc", null);
        } catch (Throwable th6) {
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report pci error, msg:" + th6, null);
        }
    }
}
