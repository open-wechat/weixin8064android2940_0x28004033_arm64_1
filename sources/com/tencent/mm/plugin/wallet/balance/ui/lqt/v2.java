package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class v2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168389a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168390b;

    public v2(WalletLqtPlanAddUI walletLqtPlanAddUI, Dialog dialog) {
        this.f168390b = walletLqtPlanAddUI;
        this.f168389a = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) {
        this.f168389a.dismiss();
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168390b;
        walletLqtPlanAddUI.setResult(-1);
        walletLqtPlanAddUI.finish();
        return null;
    }
}
