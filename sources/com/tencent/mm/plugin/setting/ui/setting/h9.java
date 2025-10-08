package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class h9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f151632d;

    public h9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151632d = settingsCareModeIntro;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151632d.finish();
        return true;
    }
}
