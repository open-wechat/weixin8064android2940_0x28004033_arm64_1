package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class i3 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f168187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168188b;

    public i3(WalletLqtPlanAddUI walletLqtPlanAddUI, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f168188b = walletLqtPlanAddUI;
        this.f168187a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f168187a;
        b0Var.d();
        if (z16) {
            WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168188b;
            walletLqtPlanAddUI.f167958J.f403510d = b0Var.b() + 1;
            walletLqtPlanAddUI.X6();
            WalletLqtPlanAddUI.Q6(walletLqtPlanAddUI);
        }
    }
}
