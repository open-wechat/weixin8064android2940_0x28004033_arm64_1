package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class r2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameDetailUI2 f133282d;

    public r2(GameDetailUI2 gameDetailUI2) {
        this.f133282d = gameDetailUI2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = GameDetailUI2.f132314p;
        this.f133282d.K6();
        return true;
    }
}
