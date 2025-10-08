package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class re implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69804d;

    public re(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69804d = regByMobileRegAIOUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = RegByMobileRegAIOUI.X;
        this.f69804d.M6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
