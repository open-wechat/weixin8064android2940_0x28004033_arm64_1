package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;
import wq4.cq3;

/* loaded from: classes10.dex */
public class b6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148325d;

    public b6(RemittanceDetailUI remittanceDetailUI) {
        this.f148325d = remittanceDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        RemittanceDetailUI remittanceDetailUI = this.f148325d;
        if (remittanceDetailUI.f148072z1) {
            com.tencent.mm.plugin.remittance.model.k1 k1Var = remittanceDetailUI.f148056s1;
            if (k1Var == null) {
                remittanceDetailUI.finish();
                return false;
            }
            cq3 cq3Var = k1Var.f147566r.f406828i;
            if (cq3Var == null) {
                remittanceDetailUI.finish();
                return false;
            }
            if (!com.tencent.mm.plugin.wallet_core.utils.k0.e(cq3Var)) {
                remittanceDetailUI.finish();
                return false;
            }
            remittanceDetailUI.Q1.c(remittanceDetailUI.f148056s1.f147566r.f406828i, new z5(this));
            remittanceDetailUI.f148056s1.f147566r.f406828i = null;
        } else {
            com.tencent.mm.plugin.remittance.model.n0 n0Var = remittanceDetailUI.f148054r1;
            if (n0Var == null) {
                remittanceDetailUI.finish();
                return false;
            }
            com.tencent.mm.plugin.wallet_core.utils.n nVar = n0Var.f147602f;
            if (nVar == null) {
                remittanceDetailUI.finish();
                return false;
            }
            if (!com.tencent.mm.plugin.wallet_core.utils.k0.d(nVar)) {
                remittanceDetailUI.finish();
                return false;
            }
            remittanceDetailUI.Q1.b(remittanceDetailUI.f148054r1.f147602f, new a6(this));
            remittanceDetailUI.f148054r1.f147602f = null;
        }
        return false;
    }
}
