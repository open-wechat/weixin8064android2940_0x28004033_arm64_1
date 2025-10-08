package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class kd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestEnvironmentUI f151740d;

    public kd(SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI) {
        this.f151740d = settingsHearingAidTestEnvironmentUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI = this.f151740d;
        settingsHearingAidTestEnvironmentUI.setResult(0);
        settingsHearingAidTestEnvironmentUI.finish();
        return false;
    }
}
