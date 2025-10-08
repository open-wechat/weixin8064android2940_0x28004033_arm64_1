package com.tencent.mm.ui.brandservice;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceNotifyUI f186432d;

    public h(BrandServiceNotifyUI brandServiceNotifyUI) {
        this.f186432d = brandServiceNotifyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f186432d.finish();
        return true;
    }
}
