package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.qi4;

/* loaded from: classes6.dex */
public class o1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qi4 f168279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168280e;

    public o1(WalletLqtDetailUI walletLqtDetailUI, qi4 qi4Var) {
        this.f168280e = walletLqtDetailUI;
        this.f168279d = qi4Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        qi4 qi4Var = this.f168279d;
        int i16 = qi4Var.f408299h;
        if (i16 != 1) {
            if (i16 == 2) {
                if (!x8.K0(qi4Var.f408297f)) {
                    com.tencent.mm.wallet_core.ui.r1.a0(this.f168280e, qi4Var.f408297f, false);
                }
            } else if (i16 == 3 && !x8.K0(qi4Var.f408300i) && !x8.K0(qi4Var.f408297f)) {
                com.tencent.mm.wallet_core.ui.r1.d0(qi4Var.f408300i, qi4Var.f408297f, 0, 1061);
            }
        }
        return false;
    }
}
