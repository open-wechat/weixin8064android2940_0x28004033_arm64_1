package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class e4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLibraryUI f132934d;

    public e4(GameLibraryUI gameLibraryUI) {
        this.f132934d = gameLibraryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = GameLibraryUI.K;
        this.f132934d.M6();
        return true;
    }
}
