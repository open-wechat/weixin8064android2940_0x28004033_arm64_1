package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class u2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDownloadGuidanceUI f133332d;

    public u2(GameDownloadGuidanceUI gameDownloadGuidanceUI) {
        this.f133332d = gameDownloadGuidanceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f133332d.finish();
        return true;
    }
}
