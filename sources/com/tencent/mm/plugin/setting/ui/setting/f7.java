package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class f7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAliasResultUI f151557d;

    public f7(SettingsAliasResultUI settingsAliasResultUI) {
        this.f151557d = settingsAliasResultUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151557d.finish();
        return true;
    }
}
