package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public class ed implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileVerifyUI f69506d;

    public ed(MobileVerifyUI mobileVerifyUI) {
        this.f69506d = mobileVerifyUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        MobileVerifyUI mobileVerifyUI = this.f69506d;
        if (mobileVerifyUI.f69220f.getText() == null || mobileVerifyUI.f69220f.getText().toString().length() <= 0) {
            mobileVerifyUI.f69222h.setEnabled(false);
        } else {
            mobileVerifyUI.f69222h.setEnabled(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
