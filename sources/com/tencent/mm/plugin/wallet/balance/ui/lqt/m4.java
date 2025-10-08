package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.R;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class m4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ List f168252d;

    /* renamed from: e */
    public final /* synthetic */ WalletLqtPlanDetailUI f168253e;

    public m4(WalletLqtPlanDetailUI walletLqtPlanDetailUI, List list) {
        this.f168253e = walletLqtPlanDetailUI;
        this.f168252d = list;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        Iterator it = this.f168252d.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue != 1) {
                WalletLqtPlanDetailUI walletLqtPlanDetailUI = this.f168253e;
                if (iIntValue == 2) {
                    g4Var.f(iIntValue, walletLqtPlanDetailUI.getString(R.string.kqe));
                } else if (iIntValue == 3) {
                    g4Var.d(iIntValue, walletLqtPlanDetailUI.getContext().getResources().getColor(R.color.ac), walletLqtPlanDetailUI.getString(R.string.kqb));
                } else if (iIntValue == 4) {
                    g4Var.a(iIntValue, R.string.kqc);
                }
            } else {
                g4Var.a(iIntValue, R.string.kqd);
            }
        }
    }
}
