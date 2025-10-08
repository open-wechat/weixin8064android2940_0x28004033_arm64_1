package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.jw4;

/* loaded from: classes10.dex */
public class x4 implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f168418a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanHomeUI f168419b;

    public x4(WalletLqtPlanHomeUI walletLqtPlanHomeUI, boolean z16) {
        this.f168419b = walletLqtPlanHomeUI;
        this.f168418a = z16;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void a(Object obj) {
        jw4 jw4Var = (jw4) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "on index cache callback", null);
        if (jw4Var == null || !this.f168418a) {
            return;
        }
        int i16 = WalletLqtPlanHomeUI.f167999t;
        this.f168419b.O6(jw4Var);
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        jw4 jw4Var = (jw4) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "on index response callback", null);
        WalletLqtPlanHomeUI walletLqtPlanHomeUI = this.f168419b;
        if (jw4Var == null) {
            rf4.j0.b(-1, -1).a(walletLqtPlanHomeUI.getContext(), true);
            return;
        }
        int i18 = jw4Var.f402722d;
        if (i18 != 0) {
            rf4.j0.c(i18, jw4Var.f402723e).a(walletLqtPlanHomeUI.getContext(), true);
        } else {
            int i19 = WalletLqtPlanHomeUI.f167999t;
            walletLqtPlanHomeUI.O6(jw4Var);
        }
    }
}
