package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import wq4.x30;

/* loaded from: classes10.dex */
public class e7 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f168142a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x30 f168143b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.g0 f168144c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.g0 f168145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168147f;

    public e7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, int i16, x30 x30Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var2, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f168147f = walletLqtSaveFetchUI;
        this.f168142a = i16;
        this.f168143b = x30Var;
        this.f168144c = g0Var;
        this.f168145d = g0Var2;
        this.f168146e = o3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        int i16 = this.f168142a;
        Integer numValueOf = Integer.valueOf(i16);
        x30 x30Var = this.f168143b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "showCommonPromptText, scene: %s, promptInfo.jump_type: %s", numValueOf, Integer.valueOf(x30Var.f413969f));
        if (i16 >= 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, Integer.valueOf(i16));
        }
        int i17 = x30Var.f413969f;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168147f;
        if (i17 != 1) {
            if (i17 == 2) {
                com.tencent.mm.wallet_core.ui.r1.Y(walletLqtSaveFetchUI.getContext(), x30Var.f413970g, true);
                return;
            } else {
                if (i17 != 3) {
                    return;
                }
                com.tencent.mm.wallet_core.ui.r1.d0(x30Var.f413971h, x30Var.f413970g, 0, 1000);
                return;
            }
        }
        int i18 = WalletLqtSaveFetchUI.L1;
        com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var = this.f168144c;
        com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var2 = this.f168145d;
        com.tencent.mm.ui.widget.dialog.o3 o3VarF7 = walletLqtSaveFetchUI.f7(g0Var, g0Var2, null);
        walletLqtSaveFetchUI.S6(o3VarF7, g0Var2);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f168146e;
        if (o3Var != null) {
            o3Var.z();
        }
        if (o3VarF7 == null || o3VarF7.h()) {
            return;
        }
        o3VarF7.A();
    }
}
