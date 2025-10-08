package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import com.tencent.mm.storage.y2;

/* loaded from: classes10.dex */
public class b1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf4.x1 f167838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f167839e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(WalletBalanceManagerUI walletBalanceManagerUI, rf4.x1 x1Var) {
        super(false);
        this.f167839e = walletBalanceManagerUI;
        this.f167838d = x1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_LQT_LINK_RED_DOT_INT, -1);
        rf4.v1 v1Var = this.f167838d.f345168f;
        com.tencent.mm.wallet_core.ui.r1.a0(this.f167839e, v1Var != null ? v1Var.field_lct_url : null, true);
    }
}
