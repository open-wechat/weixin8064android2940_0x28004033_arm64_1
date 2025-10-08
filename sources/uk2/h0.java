package uk2;

/* loaded from: classes3.dex */
public final class h0 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f373694a;

    public h0(h1 h1Var) {
        this.f373694a = h1Var;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        h1 h1Var = this.f373694a;
        h1Var.S = true;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "notify visitor shopping success times:" + h1Var.R, null);
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        StringBuilder sb6 = new StringBuilder("notify visitor shopping fail times:");
        h1 h1Var = this.f373694a;
        sb6.append(h1Var.R);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", sb6.toString(), null);
        h1Var.z();
    }
}
