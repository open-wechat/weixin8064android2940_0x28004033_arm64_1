package com.tencent.mm.plugin.scanner.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class e0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProductPurchaseAreaUI f150200d;

    public e0(ProductPurchaseAreaUI productPurchaseAreaUI) {
        this.f150200d = productPurchaseAreaUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f150200d.finish();
        return false;
    }
}
