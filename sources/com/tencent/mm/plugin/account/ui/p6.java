package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public class p6 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginUI f69758d;

    public p6(LoginUI loginUI) {
        this.f69758d = loginUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        LoginUI loginUI = this.f69758d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(loginUI.f69112e.getText().toString()) || com.tencent.mm.sdk.platformtools.x8.K0(loginUI.f69113f.getText().toString())) {
            loginUI.f69125u.setEnabled(false);
        } else {
            loginUI.f69125u.setEnabled(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
