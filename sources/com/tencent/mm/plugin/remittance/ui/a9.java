package com.tencent.mm.plugin.remittance.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class a9 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WalletMerchantPayUI f148317d;

    public a9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148317d = walletMerchantPayUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        WalletMerchantPayUI walletMerchantPayUI = this.f148317d;
        if (!walletMerchantPayUI.f148295s || walletMerchantPayUI.V.getVisibility() != 0 || editable.length() <= 0 || walletMerchantPayUI.f148301y <= 0.0d) {
            walletMerchantPayUI.V.setEnabled(false);
        } else {
            walletMerchantPayUI.V.setEnabled(true);
        }
        if (editable.length() > 0) {
            walletMerchantPayUI.f148302z = editable.toString();
        } else {
            walletMerchantPayUI.f148302z = "";
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
