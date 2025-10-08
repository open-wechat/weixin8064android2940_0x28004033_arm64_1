package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes7.dex */
public class ai implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ VerifyPwdUI f69419d;

    public ai(VerifyPwdUI verifyPwdUI) {
        this.f69419d = verifyPwdUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(editable.toString());
        VerifyPwdUI verifyPwdUI = this.f69419d;
        if (!zK0) {
            verifyPwdUI.f69369g.setEnabled(true);
        } else {
            verifyPwdUI.f69369g.setEnabled(false);
            verifyPwdUI.K6("");
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
