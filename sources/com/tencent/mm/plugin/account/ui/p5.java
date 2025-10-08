package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class p5 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ LoginPasswordUI f69757d;

    public p5(LoginPasswordUI loginPasswordUI) {
        this.f69757d = loginPasswordUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        LoginPasswordUI loginPasswordUI = this.f69757d;
        if (loginPasswordUI.f69069f.getText().toString().length() > 0) {
            loginPasswordUI.f69070g.setEnabled(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
