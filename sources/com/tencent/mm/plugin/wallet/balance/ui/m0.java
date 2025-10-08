package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.x2;

/* loaded from: classes10.dex */
public class m0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f168460d;

    public m0(WalletBalanceManagerUI walletBalanceManagerUI) {
        this.f168460d = walletBalanceManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        WalletBalanceManagerUI walletBalanceManagerUI = this.f168460d;
        if (x8.K0(walletBalanceManagerUI.f167786r.L2)) {
            intent.putExtra("rawUrl", walletBalanceManagerUI.f167786r.K2);
        } else {
            m2.j("MicroMsg.WalletBalanceManagerUI", "carson: entry_url: %s", walletBalanceManagerUI.f167786r.L2);
            intent.putExtra("rawUrl", walletBalanceManagerUI.f167786r.L2);
        }
        intent.putExtra("showShare", false);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra("KPublisherId", "pay_blance_list");
        intent.putExtra("geta8key_scene", 33);
        intent.putExtra(x2.f199149r, true);
        com.tencent.mm.wallet_core.ui.r1.W(walletBalanceManagerUI.getContext(), intent);
        com.tencent.mm.wallet_core.ui.r1.s0(16, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16503, 1, "balanceBill");
        return true;
    }
}
