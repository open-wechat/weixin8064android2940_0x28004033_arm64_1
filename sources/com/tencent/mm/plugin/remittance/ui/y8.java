package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class y8 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ WalletMerchantPayUI f148724d;

    public y8(WalletMerchantPayUI walletMerchantPayUI) {
        this.f148724d = walletMerchantPayUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            this.f148724d.showNormalStWcKb();
        }
    }
}
