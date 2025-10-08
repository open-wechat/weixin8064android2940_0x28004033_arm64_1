package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class a7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAboutTimelineUI f151378d;

    public a7(SettingsAboutTimelineUI settingsAboutTimelineUI) {
        this.f151378d = settingsAboutTimelineUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsAboutTimelineUI settingsAboutTimelineUI = this.f151378d;
        settingsAboutTimelineUI.hideVKB();
        settingsAboutTimelineUI.finish();
        return true;
    }
}
