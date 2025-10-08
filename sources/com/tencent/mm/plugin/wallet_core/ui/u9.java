package com.tencent.mm.plugin.wallet_core.ui;

import android.os.CountDownTimer;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class u9 extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletVerifyCodeUI f170624a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(WalletVerifyCodeUI walletVerifyCodeUI, long j16, long j17) {
        super(j16, j17);
        this.f170624a = walletVerifyCodeUI;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170624a;
        walletVerifyCodeUI.f170080g.setClickable(true);
        walletVerifyCodeUI.f170080g.setEnabled(true);
        walletVerifyCodeUI.f170080g.setText(walletVerifyCodeUI.getString(R.string.l0y));
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170624a;
        walletVerifyCodeUI.f170080g.setText(walletVerifyCodeUI.getString(R.string.l0y) + "(" + (j16 / 1000) + ")");
    }
}
