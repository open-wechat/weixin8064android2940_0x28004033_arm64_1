package com.tencent.mm.modelsimple;

/* loaded from: classes11.dex */
public class s0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ t0 f67263d;

    public s0(t0 t0Var) {
        this.f67263d = t0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        t0 t0Var = this.f67263d;
        if (i16 == 0 && i17 == 0) {
            v0 v0Var = t0Var.f67269e;
            v0Var.doScene(v0Var.dispatcher(), t0Var.f67269e.f67280d);
        } else {
            v0 v0Var2 = t0Var.f67269e;
            v0Var2.f67280d.onSceneEnd(i16, i17, "", v0Var2);
        }
    }
}
