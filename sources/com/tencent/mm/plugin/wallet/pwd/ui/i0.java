package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.a4;

/* loaded from: classes10.dex */
public class i0 implements a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletForgotPwdUI f168996a;

    public i0(WalletForgotPwdUI walletForgotPwdUI) {
        this.f168996a = walletForgotPwdUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        WalletForgotPwdUI walletForgotPwdUI = this.f168996a;
        walletForgotPwdUI.f168862q = true;
        walletForgotPwdUI.M6();
    }
}
