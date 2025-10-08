package rz0;

/* loaded from: classes11.dex */
public class i1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ j1 f350942d;

    public i1(j1 j1Var) {
        this.f350942d = j1Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        j1 j1Var = this.f350942d;
        if (i16 == 0 && i17 == 0) {
            l1 l1Var = j1Var.f350946e;
            l1Var.doScene(l1Var.dispatcher(), j1Var.f350946e.f350959e);
        } else {
            l1 l1Var2 = j1Var.f350946e;
            l1Var2.f350959e.onSceneEnd(i16, i17, "", l1Var2);
        }
    }
}
