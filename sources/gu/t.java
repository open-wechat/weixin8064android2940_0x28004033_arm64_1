package gu;

/* loaded from: classes12.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f256052d;

    public t(String str) {
        this.f256052d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.aff.brand_service.u uVarB;
        if (f0.f255903b) {
            f0.f255903b = false;
            f0.f255904c = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceFlutterInstantsHelper", "killFlutterInstants from = " + this.f256052d, null);
            g2 g2Var = (g2) ((iu.j) bv4.n0.c(iu.j.class));
            kotlinx.coroutines.l.d(g2Var.f255919e, null, null, new s1(g2Var, null), 3, null);
            if (!r.f256012a.f() || (uVarB = cv.n2.f206282a.b()) == null) {
                return;
            }
            uVarB.t(false, s.f256046a);
        }
    }
}
