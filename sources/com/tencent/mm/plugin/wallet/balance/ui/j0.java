package com.tencent.mm.plugin.wallet.balance.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes7.dex */
public class j0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167877d;

    public j0(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f167877d = walletBalanceFetchUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int iLastIndexOf = string.lastIndexOf(".");
        int length = string.length();
        WalletBalanceFetchUI walletBalanceFetchUI = this.f167877d;
        if (iIndexOf >= 0 && length - iIndexOf > 3) {
            WalletFormView.g(walletBalanceFetchUI.f167761m.getContentEt(), string, iIndexOf + 3, length);
        } else if (iLastIndexOf != iIndexOf) {
            WalletFormView.g(walletBalanceFetchUI.f167761m.getContentEt(), string, iLastIndexOf, length);
        }
        walletBalanceFetchUI.f167758g = x8.F(editable.toString(), 0.0d);
        walletBalanceFetchUI.getClass();
        walletBalanceFetchUI.X6();
        walletBalanceFetchUI.W6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
