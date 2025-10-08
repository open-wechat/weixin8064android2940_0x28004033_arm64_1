package a90;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes11.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f1695e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f1696f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1697g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p0 f1698h;

    public c0(p0 p0Var, String str, long j16, String str2, int i16) {
        this.f1698h = p0Var;
        this.f1694d = str;
        this.f1695e = j16;
        this.f1696f = str2;
        this.f1697g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            byte[] bArrD = com.tencent.mm.normsg.j.d(this.f1694d, this.f1695e, this.f1696f, this.f1697g);
            if (bArrD == null) {
                m2.e("MicroMsg.SecInfoReporterImpl", "get cssi failed", null);
                return;
            }
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrD);
            hs6Var.f401017s = nh5Var;
            this.f1698h.da(540999707, hs6Var.toByteArray(), false);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "report cssi error: %s", th6.toString());
        }
    }
}
