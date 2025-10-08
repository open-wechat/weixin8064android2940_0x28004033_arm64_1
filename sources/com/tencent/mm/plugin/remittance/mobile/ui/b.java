package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BankMobileRemittanceChooseUI f147333d;

    public b(BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI) {
        this.f147333d = bankMobileRemittanceChooseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f147333d.finish();
        return true;
    }
}
