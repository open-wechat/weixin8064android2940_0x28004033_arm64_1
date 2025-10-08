package aw0;

/* loaded from: classes7.dex */
public class c1 implements com.tencent.mm.modelimage.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f9705a;

    public c1(u0 u0Var) {
        this.f9705a = u0Var;
    }

    @Override // com.tencent.mm.modelimage.d0
    public void a(int i16, int i17) {
        if (i16 == 4 && i17 == 102) {
            rg0.j1.e().j(new b1(this));
            return;
        }
        u0 u0Var = this.f9705a;
        b.a(u0Var.f9997n, 0);
        u0Var.f9997n = b3.g(u0Var.f9992f);
        t2 t2Var = u0Var.f9997n;
        if (t2Var != null && t2Var.f9972i == 105) {
            u0Var.f9995i = 0 - (eo.k.a() + 10000);
        }
        u0Var.f9990d.onSceneEnd(i16, i17, "", u0Var);
    }
}
