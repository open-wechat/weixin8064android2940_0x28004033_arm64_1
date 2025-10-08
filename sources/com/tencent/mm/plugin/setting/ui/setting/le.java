package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class le implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidVolumeConfirmUI f151778d;

    public le(SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI) {
        this.f151778d = settingsHearingAidVolumeConfirmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        SettingsHearingAidVolumeConfirmUI settingsHearingAidVolumeConfirmUI = this.f151778d;
        settingsHearingAidVolumeConfirmUI.setResult(0);
        settingsHearingAidVolumeConfirmUI.finish();
        return false;
    }
}
