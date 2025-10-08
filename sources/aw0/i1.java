package aw0;

/* loaded from: classes7.dex */
public class i1 implements com.tencent.mm.modelimage.d0 {

    /* renamed from: a */
    public final /* synthetic */ t2 f9777a;

    /* renamed from: b */
    public final /* synthetic */ j1 f9778b;

    public i1(j1 j1Var, t2 t2Var) {
        this.f9778b = j1Var;
        this.f9777a = t2Var;
    }

    @Override // com.tencent.mm.modelimage.d0
    public void a(int i16, int i17) {
        if (i16 == 4 && i17 == 102) {
            rg0.j1.e().j(new h1(this));
        } else {
            u0 u0Var = this.f9778b.f9798a;
            u0Var.f9990d.onSceneEnd(i16, i17, "", u0Var);
        }
    }
}
