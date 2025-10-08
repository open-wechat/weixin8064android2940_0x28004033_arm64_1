package com.tencent.mm.plugin.wallet.balance.ui;

/* loaded from: classes10.dex */
public class n implements com.tencent.mm.wallet_core.model.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.wallet_core.model.p0 f168461a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jf4.e0 f168462b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f168463c;

    public n(WalletBalanceFetchUI walletBalanceFetchUI, com.tencent.mm.wallet_core.model.p0 p0Var, jf4.e0 e0Var) {
        this.f168463c = walletBalanceFetchUI;
        this.f168461a = p0Var;
        this.f168462b = e0Var;
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onCancel() {
        if (this.f168461a.b()) {
            this.f168463c.finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onEnter() {
        this.f168461a.getClass();
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onUrlCancel() {
        if (this.f168461a.b()) {
            this.f168463c.finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.model.r
    public void onUrlOk() throws Throwable {
        if (this.f168461a.b()) {
            int i16 = WalletBalanceFetchUI.X;
            this.f168463c.Q6(this.f168462b);
        }
    }
}
