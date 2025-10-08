package com.tencent.mm.plugin.remittance.ui;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

/* loaded from: classes10.dex */
public class k9 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ View.OnClickListener f148474d;

    /* renamed from: e */
    public final /* synthetic */ WalletMerchantPayUI f148475e;

    public k9(WalletMerchantPayUI walletMerchantPayUI, View.OnClickListener onClickListener) {
        this.f148475e = walletMerchantPayUI;
        this.f148474d = onClickListener;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "click enter", null);
            WalletMerchantPayUI walletMerchantPayUI = this.f148475e;
            if (walletMerchantPayUI.f148295s) {
                walletMerchantPayUI.hideWcKb();
                walletMerchantPayUI.f148294r.requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) walletMerchantPayUI.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(walletMerchantPayUI.f148294r, 0);
                }
            } else {
                this.f148474d.onClick(null);
            }
        }
        return true;
    }
}
