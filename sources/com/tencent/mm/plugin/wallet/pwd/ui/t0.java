package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class t0 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdVerifyIdUI f169057d;

    public t0(WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI) {
        this.f169057d = walletForgotPwdVerifyIdUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " lose focus", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " has focus", null);
        int i16 = WalletForgotPwdVerifyIdUI.f168867v;
        this.f169057d.M6();
    }
}
