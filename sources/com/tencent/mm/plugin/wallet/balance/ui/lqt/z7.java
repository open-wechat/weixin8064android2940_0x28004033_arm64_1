package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import wq4.x30;

/* loaded from: classes10.dex */
public class z7 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x30 f168455a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f168456b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168457c;

    public z7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, x30 x30Var, int i16) {
        this.f168457c = walletLqtSaveFetchUI;
        this.f168455a = x30Var;
        this.f168456b = i16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        x30 x30Var = this.f168455a;
        int i16 = x30Var.f413969f;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168457c;
        if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(walletLqtSaveFetchUI.getContext(), x30Var.f413970g, true);
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.wallet_core.ui.r1.d0(x30Var.f413971h, x30Var.f413970g, 0, 1000);
        } else {
            if (i16 != 4) {
                return;
            }
            new com.tencent.mm.plugin.wallet.balance.model.lqt.g(com.tencent.mm.wallet_core.ui.r1.l0(walletLqtSaveFetchUI.f168045s1 + "", "100"), this.f168456b).j().s(new y7(this));
        }
    }
}
