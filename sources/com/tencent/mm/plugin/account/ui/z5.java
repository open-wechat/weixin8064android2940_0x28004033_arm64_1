package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class z5 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ LoginSmsUI f69989d;

    public z5(LoginSmsUI loginSmsUI) {
        this.f69989d = loginSmsUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        LoginSmsUI loginSmsUI = this.f69989d;
        if (loginSmsUI.M.getText().toString().length() > 0) {
            loginSmsUI.f69070g.setEnabled(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
