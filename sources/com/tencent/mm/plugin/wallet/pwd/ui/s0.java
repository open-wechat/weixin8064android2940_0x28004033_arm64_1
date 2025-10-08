package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.ViewGroup;
import com.tencent.mm.ui.lk;

/* loaded from: classes10.dex */
public class s0 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a */
    public final /* synthetic */ WalletForgotPwdVerifyIdUI f169053a;

    public s0(WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI) {
        this.f169053a = walletForgotPwdVerifyIdUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI = this.f169053a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " TenpayKBS visible", null);
            walletForgotPwdVerifyIdUI.scrollToFormEditPosAfterShowTenPay(walletForgotPwdVerifyIdUI.f168874n, walletForgotPwdVerifyIdUI.f168871h, 10);
            walletForgotPwdVerifyIdUI.M6();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " TenpayKBS unvisible", null);
        int i16 = WalletForgotPwdVerifyIdUI.f168867v;
        walletForgotPwdVerifyIdUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdVerifyIdUI", " resetParams()", null);
        walletForgotPwdVerifyIdUI.f168870g.setVisibility(0);
        walletForgotPwdVerifyIdUI.f168873m.setVisibility(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) walletForgotPwdVerifyIdUI.f168875o.getLayoutParams();
        walletForgotPwdVerifyIdUI.f168876p = marginLayoutParams;
        marginLayoutParams.topMargin = lk.a(walletForgotPwdVerifyIdUI, 59);
        walletForgotPwdVerifyIdUI.f168875o.setLayoutParams(walletForgotPwdVerifyIdUI.f168876p);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) walletForgotPwdVerifyIdUI.f168872i.getLayoutParams();
        walletForgotPwdVerifyIdUI.f168877q = marginLayoutParams2;
        marginLayoutParams2.topMargin = lk.a(walletForgotPwdVerifyIdUI, 114);
        walletForgotPwdVerifyIdUI.f168872i.setLayoutParams(walletForgotPwdVerifyIdUI.f168877q);
        walletForgotPwdVerifyIdUI.f168874n.scrollTo(0, 0);
    }
}
