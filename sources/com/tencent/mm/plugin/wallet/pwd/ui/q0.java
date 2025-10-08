package com.tencent.mm.plugin.wallet.pwd.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public class q0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdVerifyIdUI f169044d;

    public q0(WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI) {
        this.f169044d = walletForgotPwdVerifyIdUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        StringBuilder sb6 = new StringBuilder(" haveNameext\uff1a");
        WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI = this.f169044d;
        sb6.append((Object) walletForgotPwdVerifyIdUI.f168868e.getText());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", sb6.toString(), null);
        if (walletForgotPwdVerifyIdUI.f168868e.getText() == null || "".equals(walletForgotPwdVerifyIdUI.f168868e.getText().toString())) {
            walletForgotPwdVerifyIdUI.f168880t = false;
        } else {
            walletForgotPwdVerifyIdUI.f168880t = true;
        }
        WalletForgotPwdVerifyIdUI.L6(walletForgotPwdVerifyIdUI);
    }
}
