package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class q5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameRegionSelectUI f133277d;

    public q5(GameRegionSelectUI gameRegionSelectUI) {
        this.f133277d = gameRegionSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        GameRegionSelectUI gameRegionSelectUI = this.f133277d;
        gameRegionSelectUI.setResult(0);
        gameRegionSelectUI.hideVKB();
        gameRegionSelectUI.finish();
        return true;
    }
}
