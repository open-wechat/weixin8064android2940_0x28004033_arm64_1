package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class v6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsAboutSystemUI f152110d;

    public v6(SettingsAboutSystemUI settingsAboutSystemUI) {
        this.f152110d = settingsAboutSystemUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SettingsAboutSystemUI settingsAboutSystemUI = this.f152110d;
        settingsAboutSystemUI.getDefaultSharedPreferences().edit().putBoolean("settings_voicerecorder_mode", true).commit();
        ((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) settingsAboutSystemUI.f150888f).h("settings_voicerecorder_mode")).W(true);
        ((com.tencent.mm.ui.base.preference.h0) settingsAboutSystemUI.f150888f).notifyDataSetChanged();
    }
}
