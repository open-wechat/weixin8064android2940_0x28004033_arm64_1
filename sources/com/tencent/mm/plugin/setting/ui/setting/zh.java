package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class zh implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyPatSuffixUI f152270d;

    public zh(SettingsModifyPatSuffixUI settingsModifyPatSuffixUI) {
        this.f152270d = settingsModifyPatSuffixUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f152270d.onBackPressed();
        return true;
    }
}
