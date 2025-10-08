package sb0;

/* loaded from: classes9.dex */
public final class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f354341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mh4.b2 f354342e;

    public l2(int i16, mh4.b2 b2Var) {
        this.f354341d = i16;
        this.f354342e = b2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("releaseSearchPage scene ");
        sb6.append(this.f354341d);
        sb6.append(" appid: ");
        mh4.b2 b2Var = this.f354342e;
        sb6.append(b2Var.f305019a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchLiteAppJsApiFeatureService", sb6.toString(), null);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        if (g0Var != null) {
            ((com.tencent.mm.feature.lite.i) g0Var).Fd(b2Var.f305019a, b2Var.f305020b);
        }
    }
}
