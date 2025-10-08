package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.io.IOException;
import wq4.kw4;

/* loaded from: classes10.dex */
public class p4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kw4 f168304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanDetailUI f168305e;

    public p4(WalletLqtPlanDetailUI walletLqtPlanDetailUI, kw4 kw4Var) {
        this.f168305e = walletLqtPlanDetailUI;
        this.f168304d = kw4Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        kw4 kw4Var = this.f168304d;
        int i17 = kw4Var.f403519p;
        WalletLqtPlanDetailUI walletLqtPlanDetailUI = this.f168305e;
        walletLqtPlanDetailUI.A = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "operType\uff1a%s", Integer.valueOf(itemId));
        if (itemId == 1) {
            WalletLqtPlanDetailUI.L6(walletLqtPlanDetailUI, itemId);
            return;
        }
        if (itemId == 2) {
            tw4.e1.K(walletLqtPlanDetailUI.getContext(), true, walletLqtPlanDetailUI.getString(R.string.kql), "", walletLqtPlanDetailUI.getString(R.string.kqk), walletLqtPlanDetailUI.getString(R.string.f46319sg), new n4(this, itemId), new o4(this), R.color.f36137vo, R.color.a0c);
            return;
        }
        if (itemId == 3) {
            WalletLqtPlanDetailUI.L6(walletLqtPlanDetailUI, itemId);
            return;
        }
        if (itemId != 4) {
            return;
        }
        walletLqtPlanDetailUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "go to add plan ui -> modify", null);
        Intent intent = new Intent(walletLqtPlanDetailUI, (Class<?>) WalletLqtPlanAddUI.class);
        intent.putExtra("key_mode", 2);
        try {
            intent.putExtra("key_plan_item", kw4Var.toByteArray());
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtPlanDetailUI", e16, "", new Object[0]);
        }
        walletLqtPlanDetailUI.startActivityForResult(intent, 65281);
    }
}
