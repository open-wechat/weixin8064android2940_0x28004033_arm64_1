package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class w2 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168400a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168401b;

    public w2(WalletLqtPlanAddUI walletLqtPlanAddUI, Dialog dialog) {
        this.f168401b = walletLqtPlanAddUI;
        this.f168400a = dialog;
    }

    @Override // e65.e
    public void a(Object obj) {
        this.f168400a.dismiss();
        if (obj instanceof rf4.j0) {
            ((rf4.j0) obj).a(this.f168401b.getContext(), false);
        }
    }
}
