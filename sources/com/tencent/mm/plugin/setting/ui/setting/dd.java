package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class dd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidInitUI f151494d;

    public dd(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151494d = settingsHearingAidInitUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        SettingsHearingAidInitUI settingsHearingAidInitUI = this.f151494d;
        settingsHearingAidInitUI.setResult(0);
        settingsHearingAidInitUI.finish();
        return false;
    }
}
