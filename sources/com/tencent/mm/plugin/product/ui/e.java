package com.tencent.mm.plugin.product.ui;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallBaseUI f144475d;

    public e(MallBaseUI mallBaseUI) {
        this.f144475d = mallBaseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f144475d.finish();
        return true;
    }
}
