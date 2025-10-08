package com.tencent.mm.modelsimple;

/* loaded from: classes11.dex */
public class x0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ y0 f67302d;

    public x0(y0 y0Var) {
        this.f67302d = y0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        y0 y0Var = this.f67302d;
        if (i16 == 0 && i17 == 0) {
            z0 z0Var = y0Var.f67306e;
            z0Var.doScene(z0Var.dispatcher(), y0Var.f67306e.f67309d);
        } else {
            z0 z0Var2 = y0Var.f67306e;
            z0Var2.f67309d.onSceneEnd(i16, i17, "", z0Var2);
        }
    }
}
