package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class x9 implements z95.t {

    /* renamed from: a */
    public final /* synthetic */ WalletVerifyIdCardUI f170766a;

    public x9(WalletVerifyIdCardUI walletVerifyIdCardUI) {
        this.f170766a = walletVerifyIdCardUI;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        this.f170766a.f170095f.postDelayed(new w9(this, z16), 50L);
    }
}
