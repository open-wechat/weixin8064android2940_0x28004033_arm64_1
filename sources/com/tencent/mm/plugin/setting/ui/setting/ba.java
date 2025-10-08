package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class ba implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsChattingBackgroundUI f151417d;

    public ba(SettingsChattingBackgroundUI settingsChattingBackgroundUI) {
        this.f151417d = settingsChattingBackgroundUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsChattingBackgroundUI settingsChattingBackgroundUI = this.f151417d;
        settingsChattingBackgroundUI.hideVKB();
        settingsChattingBackgroundUI.finish();
        return true;
    }
}
