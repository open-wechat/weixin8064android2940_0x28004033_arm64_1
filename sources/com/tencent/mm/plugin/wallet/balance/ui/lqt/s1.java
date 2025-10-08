package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.qi4;
import wq4.y45;

/* loaded from: classes10.dex */
public class s1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f168345d;

    public s1(t1 t1Var) {
        this.f168345d = t1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        qi4 qi4Var;
        int i17;
        String string;
        int itemId = menuItem.getItemId();
        t1 t1Var = this.f168345d;
        if (itemId == -1) {
            y45 y45Var = t1Var.f168353d.f167923g;
            if (!y45Var.B) {
                if (x8.K0(y45Var.I)) {
                    WalletLqtDetailUI walletLqtDetailUI = t1Var.f168353d;
                    string = walletLqtDetailUI.f167923g.C == 0 ? walletLqtDetailUI.getString(R.string.koz) : walletLqtDetailUI.getString(R.string.koj);
                } else {
                    string = t1Var.f168353d.f167923g.I;
                }
                WalletLqtDetailUI walletLqtDetailUI2 = t1Var.f168353d;
                tw4.e1.x(walletLqtDetailUI2, string, "", walletLqtDetailUI2.getString(R.string.b9a), new r1(this));
                return;
            }
        }
        LinkedList linkedList = t1Var.f168353d.f167923g.U;
        if (linkedList == null || linkedList.size() <= 0 || menuItem.getItemId() >= t1Var.f168353d.f167923g.U.size() || (i17 = (qi4Var = (qi4) t1Var.f168353d.f167923g.U.get(menuItem.getItemId())).f408299h) == 1) {
            return;
        }
        if (i17 == 2) {
            if (x8.K0(qi4Var.f408297f)) {
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.a0(t1Var.f168353d, qi4Var.f408297f, false);
        } else {
            if (i17 != 3 || x8.K0(qi4Var.f408300i) || x8.K0(qi4Var.f408297f)) {
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.d0(qi4Var.f408300i, qi4Var.f408297f, 0, 1061);
        }
    }
}
