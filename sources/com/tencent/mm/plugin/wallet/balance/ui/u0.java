package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class u0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.a1 f168495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f168496e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(WalletBalanceManagerUI walletBalanceManagerUI, rf4.a1 a1Var) {
        super(false);
        this.f168496e = walletBalanceManagerUI;
        this.f168495d = a1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WalletBalanceManagerUI", "click freeze layout", null);
        WalletBalanceManagerUI walletBalanceManagerUI = this.f168496e;
        com.tencent.mm.wallet_core.ui.r1.a0(walletBalanceManagerUI.getContext(), this.f168495d.f344974e, true);
        rf4.a1.c("");
        walletBalanceManagerUI.f167789u.setVisibility(8);
    }
}
