package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class sg implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69822d;

    public sg(RegSetInfoUI regSetInfoUI) {
        this.f69822d = regSetInfoUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        RegSetInfoUI regSetInfoUI = this.f69822d;
        if (!regSetInfoUI.V.e()) {
            regSetInfoUI.V.d();
        }
        String strTrim = regSetInfoUI.f69322f.getText().toString().trim();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
            regSetInfoUI.f69332s.setText(regSetInfoUI.getString(R.string.hxy));
            regSetInfoUI.R6(false, false);
            tw4.d5 d5Var = regSetInfoUI.f69320J;
            if (d5Var != null) {
                d5Var.dismiss();
                regSetInfoUI.f69320J = null;
            }
            regSetInfoUI.f69322f.postDelayed(new rg(this), 50L);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strTrim) && (regSetInfoUI.O6() || !strTrim.equals(regSetInfoUI.D))) {
            regSetInfoUI.R6(false, false);
            regSetInfoUI.V.c(500L, 500L);
        }
        regSetInfoUI.D = strTrim;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
