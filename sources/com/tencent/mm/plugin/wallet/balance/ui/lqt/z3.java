package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.widget.CompoundButton;

/* loaded from: classes10.dex */
public class z3 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168450a;

    public z3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168450a = walletLqtPlanAddUI;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        WalletLqtPlanAddUI.Q6(this.f168450a);
    }
}
