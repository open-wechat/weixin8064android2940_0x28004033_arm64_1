package com.tencent.mm.plugin.wallet_core.id_verify;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class v1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameVerifyCodeUI f169499d;

    public v1(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI) {
        this.f169499d = wcPayRealnameVerifyCodeUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        WcPayRealnameVerifyCodeUI.L6(this.f169499d);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
