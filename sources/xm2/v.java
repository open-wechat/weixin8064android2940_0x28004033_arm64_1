package xm2;

/* loaded from: classes13.dex */
public final class v implements fn0.a {

    /* renamed from: a */
    public final /* synthetic */ x f425226a;

    public v(x xVar) {
        this.f425226a = xVar;
    }

    @Override // fn0.a
    public String b() {
        return "";
    }

    @Override // fn0.a
    public int c() {
        if (com.tencent.mm.sdk.platformtools.r4.G().getBoolean("mediacodec_create_error", false)) {
            return 1;
        }
        if (!ei3.t.f221692e) {
            return this.f425226a.f221616d.f146458g;
        }
        Object objD = v55.c1.f378898a.d(v55.y.RepairerConfig_Media_CaptureSoft_Int, 0);
        if (!kotlin.jvm.internal.o.b(objD, 0)) {
            return kotlin.jvm.internal.o.b(objD, 1) ? 1 : 2;
        }
        v63.f0 f0Var = v63.w.f379439d;
        if (f0Var == null || !ei3.t.f221692e) {
            return 2;
        }
        return f0Var.f379369a;
    }

    @Override // fn0.a
    public String getFilePath() {
        kk3.c0 c0Var = kk3.c0.f290904a;
        String strSa = aw0.m2.fa().sa();
        kotlin.jvm.internal.o.f(strSa, "getSubVideoPath(...)");
        if (!com.tencent.mm.vfs.w6.k(strSa)) {
            String strSa2 = aw0.m2.fa().sa();
            kotlin.jvm.internal.o.f(strSa2, "getSubVideoPath(...)");
            com.tencent.mm.vfs.w6.v(strSa2);
        }
        return aw0.m2.fa().sa() + '/' + System.currentTimeMillis();
    }
}
