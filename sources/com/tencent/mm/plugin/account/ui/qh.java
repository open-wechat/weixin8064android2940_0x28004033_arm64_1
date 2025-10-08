package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public class qh implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleLoginUI f69785d;

    public qh(SimpleLoginUI simpleLoginUI) {
        this.f69785d = simpleLoginUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        SimpleLoginUI simpleLoginUI = this.f69785d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(simpleLoginUI.f69354h.getText().toString()) || com.tencent.mm.sdk.platformtools.x8.K0(simpleLoginUI.f69355i.getText().toString())) {
            simpleLoginUI.f69362s.setEnabled(false);
        } else {
            simpleLoginUI.f69362s.setEnabled(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
