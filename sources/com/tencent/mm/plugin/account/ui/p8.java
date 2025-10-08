package com.tencent.mm.plugin.account.ui;

/* loaded from: classes13.dex */
public class p8 extends j {

    /* renamed from: d */
    public final /* synthetic */ MMFBLoginUI f69759d;

    public p8(MMFBLoginUI mMFBLoginUI) {
        this.f69759d = mMFBLoginUI;
    }

    @Override // com.tencent.mm.plugin.account.ui.j
    public com.tencent.mm.modelbase.n1 c(com.tencent.mm.modelbase.n1 n1Var, String str) {
        com.tencent.mm.modelsimple.v0 v0Var = (com.tencent.mm.modelsimple.v0) n1Var;
        return new com.tencent.mm.modelsimple.v0("facebook@wechat_auth", this.f69759d.f69161f, v0Var.Q(), str, v0Var.P(), v0Var.O(), 0, "", true, false);
    }
}
