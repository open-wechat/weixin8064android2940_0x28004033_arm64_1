package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class y4 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168434a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanHomeUI f168435b;

    public y4(WalletLqtPlanHomeUI walletLqtPlanHomeUI, Dialog dialog) {
        this.f168435b = walletLqtPlanHomeUI;
        this.f168434a = dialog;
    }

    @Override // e65.e
    public void a(Object obj) {
        this.f168434a.dismiss();
        if (obj instanceof rf4.j0) {
            ((rf4.j0) obj).a(this.f168435b.getContext(), false);
        }
    }
}
