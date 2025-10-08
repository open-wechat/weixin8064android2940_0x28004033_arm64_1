package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class i4 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168189a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanDetailUI f168190b;

    public i4(WalletLqtPlanDetailUI walletLqtPlanDetailUI, Dialog dialog) {
        this.f168190b = walletLqtPlanDetailUI;
        this.f168189a = dialog;
    }

    @Override // e65.e
    public void a(Object obj) {
        this.f168189a.dismiss();
        if (obj instanceof rf4.j0) {
            ((rf4.j0) obj).a(this.f168190b.getContext(), false);
        }
    }
}
