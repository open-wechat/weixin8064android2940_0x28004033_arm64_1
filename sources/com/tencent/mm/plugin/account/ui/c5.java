package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public class c5 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69452d;

    public c5(LoginIndepPass loginIndepPass) {
        this.f69452d = loginIndepPass;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        LoginIndepPass loginIndepPass = this.f69452d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(loginIndepPass.f69090e.getText().toString().trim())) {
            loginIndepPass.enableOptionMenu(false);
        } else {
            loginIndepPass.enableOptionMenu(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
