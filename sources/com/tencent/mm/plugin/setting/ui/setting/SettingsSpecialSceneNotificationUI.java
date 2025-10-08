package com.tencent.mm.plugin.setting.ui.setting;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class SettingsSpecialSceneNotificationUI extends MMReportPreference {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f151273f;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50465ce;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f151273f = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).t();
        ((com.tencent.mm.ui.base.preference.h0) this.f151273f).g(R.xml.f50465ce);
        ((com.tencent.mm.ui.base.preference.h0) this.f151273f).m("settings_specail_scene_sound", false);
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151273f).h("settings_specail_scene_sound");
        SharedPreferences sharedPreferencesS = ho.b.s();
        checkBoxPreference.W(sharedPreferencesS.getBoolean("settings_special_scene_sound", sharedPreferencesS.getBoolean("settings_sound", true)));
        ((com.tencent.mm.ui.base.preference.h0) this.f151273f).m("settings_specail_scene_shake", false);
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151273f).h("settings_specail_scene_shake");
        SharedPreferences sharedPreferencesS2 = ho.b.s();
        checkBoxPreference2.W(sharedPreferencesS2.getBoolean("settings_special_scene_shake", sharedPreferencesS2.getBoolean("settings_shake", true)));
        setBackBtn(new hl(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.iys);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if (str.equals("settings_specail_scene_sound")) {
            boolean zV = ((CheckBoxPreference) preference).V();
            ho.b.s().edit().putBoolean("settings_special_scene_sound", zV).commit();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveIsSoundInSpecialScene: %B", Boolean.valueOf(zV));
            initView();
            return true;
        }
        if (!str.equals("settings_specail_scene_shake")) {
            return false;
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
        boolean zV2 = checkBoxPreference.V();
        ho.b.s().edit().putBoolean("settings_special_scene_shake", zV2).commit();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveIsShakeInSpecialScene: %B", Boolean.valueOf(zV2));
        initView();
        com.tencent.mm.sdk.platformtools.x8.L1(this, checkBoxPreference.V());
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
    }
}
