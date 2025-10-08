package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class y4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainBizAcct f163288d;

    public y4(SettingsTeenModeMainBizAcct settingsTeenModeMainBizAcct) {
        this.f163288d = settingsTeenModeMainBizAcct;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f163288d.onBackPressed();
        return true;
    }
}
