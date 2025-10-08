package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import wq4.qi4;
import wq4.uk0;

/* loaded from: classes10.dex */
public class a8 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ uk0 f168076d;

    /* renamed from: e */
    public final /* synthetic */ WalletLqtSaveFetchUI f168077e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(WalletLqtSaveFetchUI walletLqtSaveFetchUI, uk0 uk0Var) {
        super(false);
        this.f168077e = walletLqtSaveFetchUI;
        this.f168076d = uk0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        uk0 uk0Var = this.f168076d;
        qi4 qi4Var = uk0Var.f411695d;
        int i16 = qi4Var.f408299h;
        if (i16 == 1) {
            return;
        }
        if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(this.f168077e.getContext(), uk0Var.f411695d.f408297f, true);
        } else if (i16 == 3) {
            com.tencent.mm.wallet_core.ui.r1.d0(qi4Var.f408300i, qi4Var.f408297f, 0, 1061);
        }
    }
}
