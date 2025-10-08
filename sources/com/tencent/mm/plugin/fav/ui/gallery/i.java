package com.tencent.mm.plugin.fav.ui.gallery;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavMediaGalleryUI f95373d;

    public i(FavMediaGalleryUI favMediaGalleryUI) {
        this.f95373d = favMediaGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = FavMediaGalleryUI.D;
        this.f95373d.K6();
        return true;
    }
}
