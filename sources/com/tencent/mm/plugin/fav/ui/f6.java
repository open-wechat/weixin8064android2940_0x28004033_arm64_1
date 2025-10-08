package com.tencent.mm.plugin.fav.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class f6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavTagEditUI f95252d;

    public f6(FavTagEditUI favTagEditUI) {
        this.f95252d = favTagEditUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = FavTagEditUI.f94867t;
        this.f95252d.L6();
        return true;
    }
}
