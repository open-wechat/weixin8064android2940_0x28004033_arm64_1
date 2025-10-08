package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class w3 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168402a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168403b;

    public w3(WalletLqtPlanAddUI walletLqtPlanAddUI, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f168403b = walletLqtPlanAddUI;
        this.f168402a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "click agree ", null);
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168403b;
        if (walletLqtPlanAddUI.D == 1) {
            walletLqtPlanAddUI.U6(0);
        } else {
            walletLqtPlanAddUI.U6(4);
        }
        this.f168402a.z();
    }
}
