package com.tencent.mm.plugin.wallet_core.id_verify;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class g3 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169360d;

    public g3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169360d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string = editable.toString();
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169360d;
        wcPayRealnameVerifyIdInputUI.D = string;
        wcPayRealnameVerifyIdInputUI.E = wcPayRealnameVerifyIdInputUI.f169264g.getText();
        p3 p3Var = wcPayRealnameVerifyIdInputUI.B;
        p3Var.f169443g.setValue(wcPayRealnameVerifyIdInputUI.E);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
