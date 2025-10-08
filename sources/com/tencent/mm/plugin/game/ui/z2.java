package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class z2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDownloadGuidanceUI f133441d;

    public z2(GameDownloadGuidanceUI gameDownloadGuidanceUI) {
        this.f133441d = gameDownloadGuidanceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        GameDownloadGuidanceUI gameDownloadGuidanceUI = this.f133441d;
        com.tencent.mm.game.report.l.c(gameDownloadGuidanceUI.getContext(), 10, 1008, 1, aw2.f.v(gameDownloadGuidanceUI.getContext(), gameDownloadGuidanceUI.f132329y, null, null), gameDownloadGuidanceUI.f132271m, null);
        return true;
    }
}
