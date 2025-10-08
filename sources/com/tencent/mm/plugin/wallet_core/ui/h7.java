package com.tencent.mm.plugin.wallet_core.ui;

import android.widget.ScrollView;

/* loaded from: classes10.dex */
public class h7 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a */
    public final /* synthetic */ ScrollView f170286a;

    /* renamed from: b */
    public final /* synthetic */ WalletPwdConfirmUI f170287b;

    public h7(WalletPwdConfirmUI walletPwdConfirmUI, ScrollView scrollView) {
        this.f170287b = walletPwdConfirmUI;
        this.f170286a = scrollView;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        ScrollView scrollView = this.f170286a;
        if (!z16) {
            scrollView.scrollTo(0, 0);
        } else {
            WalletPwdConfirmUI walletPwdConfirmUI = this.f170287b;
            walletPwdConfirmUI.scrollToFormEditPosAfterShowTenPay(scrollView, walletPwdConfirmUI.f170044f, 30);
        }
    }
}
