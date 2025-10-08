package com.tencent.mm.plugin.remittance.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class z8 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletMerchantPayUI f148737d;

    public z8(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148737d = walletMerchantPayUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = WalletMerchantPayUI.Y;
        this.f148737d.U6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
