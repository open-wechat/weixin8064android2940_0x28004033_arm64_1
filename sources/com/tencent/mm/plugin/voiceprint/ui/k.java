package com.tencent.mm.plugin.voiceprint.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsVoicePrintUI f166203d;

    public k(SettingsVoicePrintUI settingsVoicePrintUI) {
        this.f166203d = settingsVoicePrintUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f166203d.finish();
        return true;
    }
}
