package aw0;

/* loaded from: classes7.dex */
public class l1 implements com.tencent.mm.modelimage.d0 {

    /* renamed from: a */
    public final /* synthetic */ dm.g f9809a;

    /* renamed from: b */
    public final /* synthetic */ m1 f9810b;

    public l1(m1 m1Var, dm.g gVar) {
        this.f9810b = m1Var;
        this.f9809a = gVar;
    }

    @Override // com.tencent.mm.modelimage.d0
    public void a(int i16, int i17) {
        if (i16 == 4 && i17 == 102) {
            rg0.j1.e().j(new k1(this));
            return;
        }
        m1 m1Var = this.f9810b;
        b.a(m1Var.f9813d.f9997n, 0);
        m1Var.f9813d.P(this.f9809a);
        u0 u0Var = m1Var.f9813d;
        u0Var.f9990d.onSceneEnd(i16, i17, "", u0Var);
    }
}
