package com.tencent.mm.modelsimple;

/* loaded from: classes4.dex */
public class k0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67218d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.network.v0 f67219e = new com.tencent.mm.modelbase.m1();

    public k0(int i16) {
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67218d = u0Var;
        return dispatch(sVar, this.f67219e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 381;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean needCheckCallback() {
        return false;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f67218d.onSceneEnd(i17, i18, str, this);
    }
}
