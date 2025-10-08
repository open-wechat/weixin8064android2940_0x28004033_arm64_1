package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class xh implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ SettingsModifyPatSuffixUI f152195d;

    public xh(SettingsModifyPatSuffixUI settingsModifyPatSuffixUI) {
        this.f152195d = settingsModifyPatSuffixUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        SettingsModifyPatSuffixUI settingsModifyPatSuffixUI = this.f152195d;
        settingsModifyPatSuffixUI.f151159i.setText(settingsModifyPatSuffixUI.getString(R.string.ike));
        settingsModifyPatSuffixUI.f151159i.setTextColor(settingsModifyPatSuffixUI.getResources().getColor(R.color.jj));
        return false;
    }
}
