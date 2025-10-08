package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class b0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitNumberInputUI f147334d;

    public b0(MobileRemitNumberInputUI mobileRemitNumberInputUI) {
        this.f147334d = mobileRemitNumberInputUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = MobileRemitNumberInputUI.f147266w;
        MobileRemitNumberInputUI mobileRemitNumberInputUI = this.f147334d;
        mobileRemitNumberInputUI.getClass();
        mobileRemitNumberInputUI.hideVKB();
        mobileRemitNumberInputUI.finish();
        return true;
    }
}
