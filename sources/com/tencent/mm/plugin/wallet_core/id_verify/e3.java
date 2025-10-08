package com.tencent.mm.plugin.wallet_core.id_verify;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class e3 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169351d;

    public e3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169351d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169351d;
        p3 p3Var = wcPayRealnameVerifyIdInputUI.B;
        p3Var.f169440d.setValue(wcPayRealnameVerifyIdInputUI.f169262e.getText());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
