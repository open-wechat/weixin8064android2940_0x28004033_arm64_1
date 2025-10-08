package com.tencent.mm.plugin.fav.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class j3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95526d;

    public j3(FavImgGalleryUI favImgGalleryUI) {
        this.f95526d = favImgGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f95526d.f94819n.a(true);
        return true;
    }
}
