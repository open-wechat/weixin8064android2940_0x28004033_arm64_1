package com.tencent.mm.plugin.fav.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class x1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavFilterUI f95905d;

    public x1(FavFilterUI favFilterUI) {
        this.f95905d = favFilterUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = FavFilterUI.G;
        FavFilterUI favFilterUI = this.f95905d;
        if (favFilterUI.O6()) {
            return true;
        }
        favFilterUI.finish();
        return true;
    }
}
