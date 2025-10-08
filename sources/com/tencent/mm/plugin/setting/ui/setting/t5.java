package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class t5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsAboutMicroMsgFlavorBlue f152027d;

    public t5(SettingsAboutMicroMsgFlavorBlue settingsAboutMicroMsgFlavorBlue) {
        this.f152027d = settingsAboutMicroMsgFlavorBlue;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsAboutMicroMsgFlavorBlue settingsAboutMicroMsgFlavorBlue = this.f152027d;
        settingsAboutMicroMsgFlavorBlue.hideVKB();
        settingsAboutMicroMsgFlavorBlue.finish();
        return true;
    }
}
