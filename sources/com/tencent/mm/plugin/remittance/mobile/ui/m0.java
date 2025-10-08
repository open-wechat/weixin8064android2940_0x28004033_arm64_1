package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class m0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitNumberInputUI f147383d;

    public m0(MobileRemitNumberInputUI mobileRemitNumberInputUI) {
        this.f147383d = mobileRemitNumberInputUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f147383d.getContext(), 1, false);
        i1Var.f198461i = new j0(this);
        i1Var.f198469q = new l0(this);
        i1Var.u();
        return false;
    }
}
