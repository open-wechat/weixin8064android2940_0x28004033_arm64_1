package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.qi4;

/* loaded from: classes10.dex */
public class q1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f168314d;

    public q1(t1 t1Var) {
        this.f168314d = t1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        t1 t1Var = this.f168314d;
        LinkedList linkedList = t1Var.f168353d.f167923g.U;
        if (linkedList != null && linkedList.size() > 0) {
            Iterator it = t1Var.f168353d.f167923g.U.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                qi4 qi4Var = (qi4) it.next();
                if (!x8.K0(qi4Var.f408295d)) {
                    g4Var.f(i16, qi4Var.f408295d);
                }
                i16++;
            }
        }
        WalletLqtDetailUI walletLqtDetailUI = t1Var.f168353d;
        if (walletLqtDetailUI.f167923g.B) {
            return;
        }
        g4Var.d(-1, walletLqtDetailUI.getContext().getResources().getColor(R.color.f35373ac), t1Var.f168353d.getString(R.string.kox));
    }
}
