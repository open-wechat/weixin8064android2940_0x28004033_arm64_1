package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class u2 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168373a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168374b;

    public u2(WalletLqtPlanAddUI walletLqtPlanAddUI, Dialog dialog) {
        this.f168374b = walletLqtPlanAddUI;
        this.f168373a = dialog;
    }

    @Override // e65.e
    public void a(Object obj) {
        this.f168373a.dismiss();
        if (obj instanceof rf4.j0) {
            ((rf4.j0) obj).a(this.f168374b.getContext(), false);
        }
    }
}
