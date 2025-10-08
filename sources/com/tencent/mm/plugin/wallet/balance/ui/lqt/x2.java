package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class x2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168415a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168416b;

    public x2(WalletLqtPlanAddUI walletLqtPlanAddUI, Dialog dialog) {
        this.f168416b = walletLqtPlanAddUI;
        this.f168415a = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) {
        this.f168415a.dismiss();
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168416b;
        walletLqtPlanAddUI.setResult(-1);
        walletLqtPlanAddUI.finish();
        return null;
    }
}
