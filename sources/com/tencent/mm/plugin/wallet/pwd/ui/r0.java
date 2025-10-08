package com.tencent.mm.plugin.wallet.pwd.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public class r0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdVerifyIdUI f169048d;

    public r0(WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI) {
        this.f169048d = walletForgotPwdVerifyIdUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI = this.f169048d;
        if (walletForgotPwdVerifyIdUI.f168871h.getText() != null) {
            walletForgotPwdVerifyIdUI.f168881u = true;
        } else {
            walletForgotPwdVerifyIdUI.f168881u = false;
        }
        WalletForgotPwdVerifyIdUI.L6(walletForgotPwdVerifyIdUI);
    }
}
