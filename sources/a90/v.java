package a90;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes8.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f1747d;

    public v(p0 p0Var) {
        this.f1747d = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(xc3.r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            this.f1747d.da(540999718, hs6Var.toByteArray(), false);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[+] report posi error: " + th6, null);
        }
    }
}
