package com.tencent.mm.plugin.fav.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class l5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavSelectUI f95567d;

    public l5(FavSelectUI favSelectUI) {
        this.f95567d = favSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f95567d.finish();
        return true;
    }
}
