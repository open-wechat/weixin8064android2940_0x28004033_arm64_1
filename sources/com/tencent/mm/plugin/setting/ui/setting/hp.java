package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class hp implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ UnfamiliarContactUI f151650d;

    public hp(UnfamiliarContactUI unfamiliarContactUI) {
        this.f151650d = unfamiliarContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151650d.finish();
        return true;
    }
}
