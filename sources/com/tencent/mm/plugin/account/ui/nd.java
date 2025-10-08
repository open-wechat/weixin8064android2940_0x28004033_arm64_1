package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes9.dex */
public class nd implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ RegAffiliateAccountUI f69719d;

    public nd(RegAffiliateAccountUI regAffiliateAccountUI) {
        this.f69719d = regAffiliateAccountUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        RegAffiliateAccountUI regAffiliateAccountUI = this.f69719d;
        regAffiliateAccountUI.f69253s = regAffiliateAccountUI.f69243f.getText().toString().trim();
        RegAffiliateAccountUI.K6(regAffiliateAccountUI);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
