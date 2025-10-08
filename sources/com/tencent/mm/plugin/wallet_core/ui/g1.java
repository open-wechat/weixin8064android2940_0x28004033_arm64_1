package com.tencent.mm.plugin.wallet_core.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class g1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardIdUI f170250d;

    public g1(WalletBankcardIdUI walletBankcardIdUI) {
        this.f170250d = walletBankcardIdUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        WalletBankcardIdUI walletBankcardIdUI = this.f170250d;
        if (!walletBankcardIdUI.f169830f.n() || walletBankcardIdUI.f169835n) {
            return;
        }
        walletBankcardIdUI.f169835n = true;
        walletBankcardIdUI.f169830f.d();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
