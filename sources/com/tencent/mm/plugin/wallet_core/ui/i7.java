package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class i7 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ WalletPwdConfirmUI f170306d;

    public i7(WalletPwdConfirmUI walletPwdConfirmUI) {
        this.f170306d = walletPwdConfirmUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WalletPwdConfirmUI walletPwdConfirmUI = this.f170306d;
        if (walletPwdConfirmUI.f170051p) {
            walletPwdConfirmUI.f170051p = false;
            walletPwdConfirmUI.L6();
        }
        return false;
    }
}
