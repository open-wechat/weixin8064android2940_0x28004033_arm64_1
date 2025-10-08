package com.tencent.mm.plugin.wallet.balance.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class d2 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f167852d;

    public d2(WalletBalanceSaveUI walletBalanceSaveUI) {
        this.f167852d = walletBalanceSaveUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        WalletBalanceSaveUI walletBalanceSaveUI = this.f167852d;
        if (iIndexOf >= 0 && length - iIndexOf > 3) {
            WalletFormView.g(walletBalanceSaveUI.f167807i.getContentEt(), string, iIndexOf + 3, length);
        } else if (iIndexOf > 10) {
            WalletFormView.g(walletBalanceSaveUI.f167807i.getContentEt(), string, 10, iIndexOf);
        } else if (iIndexOf == -1 && length > 10) {
            WalletFormView.g(walletBalanceSaveUI.f167807i.getContentEt(), string, 10, length);
        }
        int i16 = WalletBalanceSaveUI.B;
        walletBalanceSaveUI.P6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
