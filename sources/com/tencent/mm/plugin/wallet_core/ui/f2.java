package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class f2 implements z95.i0 {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170232d;

    public f2(WalletCardElementUI walletCardElementUI) {
        this.f170232d = walletCardElementUI;
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        WalletCardElementUI walletCardElementUI = this.f170232d;
        if (!z16) {
            walletCardElementUI.f169901x0 = null;
            walletCardElementUI.getInput().putParcelable("key_history_bankcard", null);
        }
        int i16 = WalletCardElementUI.f169862k2;
        walletCardElementUI.L6();
    }
}
