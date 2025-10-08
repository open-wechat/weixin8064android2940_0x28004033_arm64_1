package com.tencent.mm.plugin.wallet.pay.ui;

/* loaded from: classes10.dex */
public class q0 implements com.tencent.mm.wallet_core.model.r {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.wallet_core.model.p0 f168785a;

    /* renamed from: b */
    public final /* synthetic */ te4.f f168786b;

    /* renamed from: c */
    public final /* synthetic */ WalletPayUI f168787c;

    public q0(WalletPayUI walletPayUI, com.tencent.mm.wallet_core.model.p0 p0Var, te4.f fVar) {
        this.f168787c = walletPayUI;
        this.f168785a = p0Var;
        this.f168786b = fVar;
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onCancel() {
        boolean zB = this.f168785a.b();
        WalletPayUI walletPayUI = this.f168787c;
        if (!zB) {
            walletPayUI.finish();
        } else {
            boolean z16 = WalletPayUI.f168692w1;
            walletPayUI.O6(this.f168786b);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onEnter() {
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onUrlCancel() {
        boolean zB = this.f168785a.b();
        WalletPayUI walletPayUI = this.f168787c;
        if (!zB) {
            walletPayUI.finish();
        } else {
            boolean z16 = WalletPayUI.f168692w1;
            walletPayUI.O6(this.f168786b);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onUrlOk() {
        boolean zB = this.f168785a.b();
        WalletPayUI walletPayUI = this.f168787c;
        if (!zB) {
            walletPayUI.U6();
        } else {
            boolean z16 = WalletPayUI.f168692w1;
            walletPayUI.O6(this.f168786b);
        }
    }
}
