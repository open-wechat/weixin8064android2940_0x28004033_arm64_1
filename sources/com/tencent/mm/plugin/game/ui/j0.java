package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCenterUI5 f132994d;

    public j0(GameCenterUI5 gameCenterUI5) {
        this.f132994d = gameCenterUI5;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f132994d.finish();
        return true;
    }
}
