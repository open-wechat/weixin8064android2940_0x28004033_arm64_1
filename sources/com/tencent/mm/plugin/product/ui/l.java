package com.tencent.mm.plugin.product.ui;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallGalleryUI f144507d;

    public l(MallGalleryUI mallGalleryUI) {
        this.f144507d = mallGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f144507d.finish();
        return false;
    }
}
