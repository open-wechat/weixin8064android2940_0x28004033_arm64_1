package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class cb implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69458d;

    public cb(MobileInputUI mobileInputUI) {
        this.f69458d = mobileInputUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f69458d.f69190s.setEnabled(true);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
