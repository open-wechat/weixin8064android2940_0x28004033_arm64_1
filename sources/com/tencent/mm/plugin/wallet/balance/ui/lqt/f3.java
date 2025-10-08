package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168153d;

    public f3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168153d = walletLqtPlanAddUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletFormView walletFormView = this.f168153d.f167964n;
        TenpaySecureEditText tenpaySecureEditText = walletFormView.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setFocusable(true);
            walletFormView.f200804h.requestFocus();
        }
    }
}
