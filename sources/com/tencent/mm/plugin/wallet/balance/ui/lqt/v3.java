package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class v3 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168391a;

    public v3(WalletLqtPlanAddUI walletLqtPlanAddUI, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f168391a = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "click disagree ", null);
        this.f168391a.z();
    }
}
