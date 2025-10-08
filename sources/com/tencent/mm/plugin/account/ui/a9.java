package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public final class a9 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MMLoginVerifyPwdUI f69408d;

    public a9(MMLoginVerifyPwdUI mMLoginVerifyPwdUI) {
        this.f69408d = mMLoginVerifyPwdUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = MMLoginVerifyPwdUI.f69170u;
        this.f69408d.R6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
