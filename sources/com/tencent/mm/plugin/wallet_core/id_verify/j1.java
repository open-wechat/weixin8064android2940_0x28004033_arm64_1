package com.tencent.mm.plugin.wallet_core.id_verify;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes9.dex */
public class j1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameInputAddressUI f169379d;

    public j1(WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI) {
        this.f169379d = wcPayRealnameInputAddressUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = WcPayRealnameInputAddressUI.f169227u;
        this.f169379d.L6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
