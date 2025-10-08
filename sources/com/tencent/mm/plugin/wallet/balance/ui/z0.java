package com.tencent.mm.plugin.wallet.balance.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.storage.y2;

/* loaded from: classes4.dex */
public class z0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f168519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(WalletBalanceManagerUI walletBalanceManagerUI) {
        super(false);
        this.f168519d = walletBalanceManagerUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_LQT_LINK_RED_DOT_INT, -1);
        Bundle bundle = new Bundle();
        bundle.putInt("real_name_verify_mode", 0);
        bundle.putString("realname_verify_process_jump_plugin", "wallet");
        bundle.putString("realname_verify_process_jump_activity", "com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI");
        bundle.putInt("entry_scene", 1009);
        com.tencent.mm.wallet_core.a.j(this.f168519d, com.tencent.mm.plugin.wallet_core.id_verify.a.class, bundle, null);
    }
}
