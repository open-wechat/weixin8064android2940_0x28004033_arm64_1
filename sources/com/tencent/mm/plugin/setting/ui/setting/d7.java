package com.tencent.mm.plugin.setting.ui.setting;

import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.widget.TimePicker;

/* loaded from: classes9.dex */
public class d7 implements TimePickerDialog.OnTimeSetListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsActiveTimeUI f151481a;

    public d7(SettingsActiveTimeUI settingsActiveTimeUI) {
        this.f151481a = settingsActiveTimeUI;
    }

    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public void onTimeSet(TimePicker timePicker, int i16, int i17) {
        SettingsActiveTimeUI settingsActiveTimeUI = this.f151481a;
        if (settingsActiveTimeUI.f150906m) {
            settingsActiveTimeUI.f150902f = i16;
            settingsActiveTimeUI.f150903g = i17;
            SharedPreferences sharedPreferencesS = ho.b.s();
            sharedPreferencesS.edit().putInt("settings_active_end_time_hour", i16).commit();
            sharedPreferencesS.edit().putInt("settings_active_end_time_min", i17).commit();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveActiveEnd: %d:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            settingsActiveTimeUI.f150904h = i16;
            settingsActiveTimeUI.f150905i = i17;
            SharedPreferences sharedPreferencesS2 = ho.b.s();
            sharedPreferencesS2.edit().putInt("settings_active_begin_time_hour", i16).commit();
            sharedPreferencesS2.edit().putInt("settings_active_begin_time_min", i17).commit();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveActiveBegine: %d:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        }
        settingsActiveTimeUI.initView();
    }
}
