package aw0;

/* loaded from: classes7.dex */
public class e1 implements com.tencent.mm.modelimage.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dm.g f9732a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f1 f9733b;

    public e1(f1 f1Var, dm.g gVar) {
        this.f9733b = f1Var;
        this.f9732a = gVar;
    }

    @Override // com.tencent.mm.modelimage.d0
    public void a(int i16, int i17) {
        if (i16 == 4 && i17 == 102) {
            rg0.j1.e().j(new d1(this));
            return;
        }
        f1 f1Var = this.f9733b;
        b.a(f1Var.f9746d.f9997n, 0);
        f1Var.f9746d.P(this.f9732a);
        u0 u0Var = f1Var.f9746d;
        u0Var.f9997n = b3.g(u0Var.f9992f);
        u0 u0Var2 = f1Var.f9746d;
        t2 t2Var = u0Var2.f9997n;
        if (t2Var != null && t2Var.f9972i == 105) {
            u0Var2.f9995i = 0 - (eo.k.a() + 10000);
        }
        u0 u0Var3 = f1Var.f9746d;
        u0Var3.f9990d.onSceneEnd(i16, i17, "", u0Var3);
    }
}
