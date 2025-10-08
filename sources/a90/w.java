package a90;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes11.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f1749e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1750f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f1751g;

    public w(p0 p0Var, String str, boolean z16, int i16) {
        this.f1751g = p0Var;
        this.f1748d = str;
        this.f1749e = z16;
        this.f1750f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            xc3.r rVar = xc3.r.INSTANCE;
            byte[] bArrUg = rVar.Ug(this.f1748d);
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrUg);
            hs6Var.f401006e = nh5Var;
            if (this.f1749e) {
                nh5 nh5Var2 = new nh5();
                nh5Var2.d(rVar.l());
                hs6Var.f401007f = nh5Var2;
            }
            this.f1751g.da(this.f1750f, hs6Var.toByteArray(), false);
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report ci suc", null);
        } catch (Throwable th6) {
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report ci error, msg:" + th6, null);
        }
    }
}
