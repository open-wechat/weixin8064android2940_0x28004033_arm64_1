package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class b0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCategoryUI f132603d;

    public b0(GameCategoryUI gameCategoryUI) {
        this.f132603d = gameCategoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f132603d.finish();
        return true;
    }
}
