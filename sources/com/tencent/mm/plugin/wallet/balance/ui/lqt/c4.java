package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class c4 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168099d;

    public c4(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168099d = walletLqtPlanAddUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        if (iIndexOf >= 0 && length - iIndexOf > 2) {
            editable.delete(iIndexOf + 3, length);
        }
        int i16 = WalletLqtPlanAddUI.f167957l1;
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168099d;
        walletLqtPlanAddUI.Y6();
        WalletLqtPlanAddUI.Q6(walletLqtPlanAddUI);
        if (length == 0) {
            walletLqtPlanAddUI.f167975x.e(false);
        } else {
            walletLqtPlanAddUI.f167975x.e(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
