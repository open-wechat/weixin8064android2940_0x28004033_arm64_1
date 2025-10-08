package com.tencent.mm.plugin.wallet.pwd.ui;

import android.widget.Toast;

/* loaded from: classes10.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Toast f169104d;

    /* renamed from: e */
    public final /* synthetic */ WalletIdCardCheckUI f169105e;

    public y0(WalletIdCardCheckUI walletIdCardCheckUI, Toast toast) {
        this.f169105e = walletIdCardCheckUI;
        this.f169104d = toast;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f169104d.cancel();
        WalletIdCardCheckUI walletIdCardCheckUI = this.f169105e;
        walletIdCardCheckUI.setResult(-1);
        walletIdCardCheckUI.finish();
    }
}
