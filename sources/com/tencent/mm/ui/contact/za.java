package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class za implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsAddressUI f194336d;

    public za(SnsAddressUI snsAddressUI) {
        this.f194336d = snsAddressUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsAddressUI snsAddressUI = this.f194336d;
        snsAddressUI.finish();
        if (!snsAddressUI.getIntent().getBooleanExtra("stay_in_wechat", true)) {
            snsAddressUI.moveTaskToBack(true);
        }
        return true;
    }
}
