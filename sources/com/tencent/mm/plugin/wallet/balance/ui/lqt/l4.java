package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.ec4;
import wq4.kw4;

/* loaded from: classes10.dex */
public class l4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kw4 f168241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanDetailUI f168242e;

    public l4(WalletLqtPlanDetailUI walletLqtPlanDetailUI, kw4 kw4Var) {
        this.f168242e = walletLqtPlanDetailUI;
        this.f168241d = kw4Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        kw4 kw4Var = this.f168241d;
        ec4 ec4Var = kw4Var.f403518o;
        if (ec4Var != null) {
            boolean z16 = ec4Var.f398100d;
            WalletLqtPlanDetailUI walletLqtPlanDetailUI = this.f168242e;
            if (!z16 || x8.K0(ec4Var.f398101e)) {
                LinkedList linkedList = kw4Var.f403518o.f398102f;
                int i16 = WalletLqtPlanDetailUI.E;
                walletLqtPlanDetailUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanDetailUI", "show operation menu: %s", linkedList);
                if (linkedList != null && !linkedList.isEmpty()) {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) walletLqtPlanDetailUI.getContext(), 1, false);
                    i1Var.f198461i = new m4(walletLqtPlanDetailUI, linkedList);
                    i1Var.f198469q = new p4(walletLqtPlanDetailUI, kw4Var);
                    i1Var.u();
                }
            } else {
                tw4.e1.x(walletLqtPlanDetailUI.getContext(), kw4Var.f403518o.f398101e, "", walletLqtPlanDetailUI.getString(R.string.f46426vj), new k4(this));
            }
        }
        return false;
    }
}
