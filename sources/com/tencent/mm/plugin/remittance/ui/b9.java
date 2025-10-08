package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes6.dex */
public class b9 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ WalletMerchantPayUI f148329d;

    public b9(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148329d = walletMerchantPayUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        boolean zIsFocused = view.isFocused();
        WalletMerchantPayUI walletMerchantPayUI = this.f148329d;
        if (zIsFocused) {
            walletMerchantPayUI.f148294r.setHint("");
            ((InputMethodManager) walletMerchantPayUI.getContext().getSystemService("input_method")).showSoftInput(walletMerchantPayUI.f148294r, 0);
        } else {
            if (walletMerchantPayUI.f148294r.getText().length() > 0) {
                return;
            }
            walletMerchantPayUI.f148294r.setHint(walletMerchantPayUI.f148296t);
        }
    }
}
