package a90;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes11.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f1746e;

    public u(p0 p0Var, String str) {
        this.f1746e = p0Var;
        this.f1745d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            byte[] bArrI = com.tencent.mm.normsg.j.i(this.f1745d);
            if (bArrI != null && bArrI.length != 0) {
                hs6 hs6Var = new hs6();
                nh5 nh5Var = new nh5();
                nh5Var.d(bArrI);
                hs6Var.A = nh5Var;
                this.f1746e.da(540999717, hs6Var.toByteArray(), false);
                return;
            }
            m2.e("MicroMsg.SecInfoReporterImpl", "pouissi is null", null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[+] report pouissi error: " + th6, null);
        }
    }
}
