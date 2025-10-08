package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class og implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69749d;

    public og(RegSetInfoUI regSetInfoUI) {
        this.f69749d = regSetInfoUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        RegSetInfoUI regSetInfoUI = this.f69749d;
        String strTrim = regSetInfoUI.f69321e.getText().toString().trim();
        if (strTrim != null && strTrim.length() > 16) {
            regSetInfoUI.f69321e.setText(strTrim.substring(0, 16));
            return;
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = regSetInfoUI.V;
        if (!e4Var.e()) {
            e4Var.d();
        }
        regSetInfoUI.f69323g.setEnabled(!com.tencent.mm.sdk.platformtools.x8.K0(regSetInfoUI.f69321e.getText().toString().trim()));
        if (regSetInfoUI.L) {
            return;
        }
        regSetInfoUI.f69322f.setText(strTrim);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
