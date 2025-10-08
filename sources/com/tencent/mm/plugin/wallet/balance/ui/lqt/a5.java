package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;

/* loaded from: classes10.dex */
public class a5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168073a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanHomeUI f168074b;

    public a5(WalletLqtPlanHomeUI walletLqtPlanHomeUI, Dialog dialog) {
        this.f168074b = walletLqtPlanHomeUI;
        this.f168073a = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) {
        int i16 = WalletLqtPlanHomeUI.f167999t;
        this.f168074b.L6(false);
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new z4(this), 800L);
        return null;
    }
}
