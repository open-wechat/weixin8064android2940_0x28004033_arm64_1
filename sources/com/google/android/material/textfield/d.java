package com.google.android.material.textfield;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public class d implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f26254d;

    public d(TextInputLayout textInputLayout) {
        this.f26254d = textInputLayout;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f26254d;
        textInputLayout.n(!textInputLayout.f26219w1, false);
        if (textInputLayout.f26197h) {
            textInputLayout.k(editable.length());
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
