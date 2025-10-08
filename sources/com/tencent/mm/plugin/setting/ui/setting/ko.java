package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class ko implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f151754d;

    public ko(UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f151754d = unfamiliarContactDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151754d.finish();
        return true;
    }
}
