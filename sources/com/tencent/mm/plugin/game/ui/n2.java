package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class n2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDetailRankLikedUI f133219d;

    public n2(GameDetailRankLikedUI gameDetailRankLikedUI) {
        this.f133219d = gameDetailRankLikedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f133219d.finish();
        return true;
    }
}
