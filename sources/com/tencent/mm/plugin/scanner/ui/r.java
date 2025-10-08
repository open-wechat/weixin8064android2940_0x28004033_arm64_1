package com.tencent.mm.plugin.scanner.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProductFurtherInfoUI f150277d;

    public r(ProductFurtherInfoUI productFurtherInfoUI) {
        this.f150277d = productFurtherInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f150277d.finish();
        return false;
    }
}
