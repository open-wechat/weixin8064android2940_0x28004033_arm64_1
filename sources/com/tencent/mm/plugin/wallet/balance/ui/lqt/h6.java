package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class h6 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168180d;

    public h6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168180d = walletLqtSaveFetchUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168180d;
        if (iIndexOf >= 0 && length - iIndexOf > 3) {
            WalletFormView.g(walletLqtSaveFetchUI.f168032i.getContentEt(), string, iIndexOf + 3, length);
        } else if (iIndexOf > 12) {
            WalletFormView.g(walletLqtSaveFetchUI.f168032i.getContentEt(), string, 12, iIndexOf);
        } else if (iIndexOf == -1 && length > 12) {
            WalletFormView.g(walletLqtSaveFetchUI.f168032i.getContentEt(), string, 12, length);
        }
        String string2 = editable.toString();
        int i16 = WalletLqtSaveFetchUI.L1;
        walletLqtSaveFetchUI.j7(string2, false);
        walletLqtSaveFetchUI.f168045s1 = string2;
        if (x8.K0(string2)) {
            walletLqtSaveFetchUI.C.setVisibility(8);
        } else {
            walletLqtSaveFetchUI.C.setVisibility(0);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
