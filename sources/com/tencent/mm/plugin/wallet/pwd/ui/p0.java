package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.ViewGroup;
import com.tencent.mm.ui.lk;

/* loaded from: classes10.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdVerifyIdUI f169034d;

    public p0(WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI) {
        this.f169034d = walletForgotPwdVerifyIdUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI = this.f169034d;
        walletForgotPwdVerifyIdUI.f168870g.setVisibility(8);
        walletForgotPwdVerifyIdUI.f168873m.setVisibility(8);
        walletForgotPwdVerifyIdUI.f168876p = (ViewGroup.MarginLayoutParams) walletForgotPwdVerifyIdUI.f168875o.getLayoutParams();
        walletForgotPwdVerifyIdUI.f168876p.topMargin = lk.a(walletForgotPwdVerifyIdUI, 47);
        walletForgotPwdVerifyIdUI.f168875o.setLayoutParams(walletForgotPwdVerifyIdUI.f168876p);
        walletForgotPwdVerifyIdUI.f168877q = (ViewGroup.MarginLayoutParams) walletForgotPwdVerifyIdUI.f168872i.getLayoutParams();
        walletForgotPwdVerifyIdUI.f168877q.topMargin = lk.a(walletForgotPwdVerifyIdUI, 48);
        walletForgotPwdVerifyIdUI.f168872i.setLayoutParams(walletForgotPwdVerifyIdUI.f168877q);
    }
}
