package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SightAutoDownloadAndPlaySettingStruct;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.pw2;

/* loaded from: classes4.dex */
public class SettingsAboutCamera extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150862e;

    /* renamed from: f, reason: collision with root package name */
    public long f150863f;

    /* renamed from: g, reason: collision with root package name */
    public int f150864g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f150865h = 0;

    public final boolean M6(long j16) {
        return (j16 & nt0.w1.j()) != 0;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50455c4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f150862e = getPreferenceScreen();
        if (SettingsAboutSystemUI.N6()) {
            setMMTitle(R.string.iwg);
        } else {
            setMMTitle(R.string.iwf);
        }
        setBackBtn(new q5(this));
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WEIXIN_MUL_TERMINAL_AUTOSYNC_BOOLEAN;
        Boolean bool = Boolean.TRUE;
        boolean zBooleanValue = ((Boolean) r2VarD.m(y2Var, bool)).booleanValue();
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150862e).h("settings_auto_mul_terminal_sync");
        boolean z16 = false;
        checkBoxPreference.f186195v = false;
        checkBoxPreference.W(zBooleanValue);
        boolean zBooleanValue2 = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, bool)).booleanValue();
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150862e).h("settings_take_photo_auto_save_photo");
        checkBoxPreference2.f186195v = false;
        checkBoxPreference2.W(zBooleanValue2);
        boolean zBooleanValue3 = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, bool)).booleanValue();
        CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150862e).h("settings_take_photo_auto_save_video");
        checkBoxPreference3.W(zBooleanValue3);
        checkBoxPreference3.f186195v = false;
        boolean zBooleanValue4 = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, bool)).booleanValue();
        CheckBoxPreference checkBoxPreference4 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150862e).h("settings_sns_auto_play_switch");
        checkBoxPreference4.W(zBooleanValue4);
        checkBoxPreference4.f186195v = false;
        if (((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).ma()) {
            boolean zM6 = M6(1L);
            CheckBoxPreference checkBoxPreference5 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150862e).h("setting_c2c_gallery_query");
            checkBoxPreference5.W(zM6);
            checkBoxPreference5.f186195v = false;
        }
        if (SettingsAboutSystemUI.N6()) {
            boolean z17 = (this.f150863f & 137438953472L) != 0;
            CheckBoxPreference checkBoxPreference6 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150862e).h("settings_voip_audio_switch_mobile_net");
            checkBoxPreference6.W(!z17);
            checkBoxPreference6.f186195v = false;
        }
        boolean z18 = !M6(137438953472L);
        CheckBoxPreference checkBoxPreference7 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150862e).h("setting_c2c_media_clear");
        checkBoxPreference7.W(!z18);
        checkBoxPreference7.f186195v = false;
        ((com.tencent.mm.ui.base.preference.h0) this.f150862e).notifyDataSetChanged();
        if (this.f150864g == 1) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_sns_auto_play_switch", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_sns_auto_play_tip", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_take_photo_auto_save_photo", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_take_photo_auto_save_video", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_auto_mul_terminal_sync", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_auto_mul_terminal_sync_tip", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_take_photo_auto_save_tip", true);
        } else {
            boolean z19 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_video_autoplay, 0) == 1;
            String lowerCase = vn.w0.m().toLowerCase();
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_sns_video_autoplay_disable_device, "", true);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strFa) || !strFa.contains(lowerCase)) {
                z16 = z19;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("ui.settings.SettingsAboutCamera", "model %s is hit, expt:%s", lowerCase, strFa);
            }
            if (!z16) {
                ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_sns_auto_play_switch", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_sns_auto_play_tip", true);
            }
            if (!SettingsAboutSystemUI.N6()) {
                ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_voip_audio_switch_mobile_net", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("settings_voip_audio_switch_mobile_net_tip", true);
            }
        }
        if (((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).ma()) {
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("setting_c2c_gallery_query", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f150862e).m("setting_c2c_gallery_query_tips", true);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f150863f = nt0.w1.k();
        this.f150864g = getIntent().getIntExtra("activity_caller_params", 0);
        this.f150865h = getIntent().getIntExtra("enter_scene", 0);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SightAutoDownloadAndPlaySettingStruct sightAutoDownloadAndPlaySettingStruct = new SightAutoDownloadAndPlaySettingStruct();
        sightAutoDownloadAndPlaySettingStruct.f57462d = 2;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WEIXIN_MUL_TERMINAL_AUTOSYNC_BOOLEAN;
        Boolean bool = Boolean.TRUE;
        sightAutoDownloadAndPlaySettingStruct.f57463e = ((Boolean) r2VarD.m(y2Var, bool)).booleanValue() ? 1 : 2;
        sightAutoDownloadAndPlaySettingStruct.f57464f = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, bool)).booleanValue() ? 1 : 2;
        sightAutoDownloadAndPlaySettingStruct.f57465g = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, bool)).booleanValue() ? 1 : 2;
        sightAutoDownloadAndPlaySettingStruct.f57466h = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, bool)).booleanValue() ? 1 : 2;
        sightAutoDownloadAndPlaySettingStruct.f57467i = M6(1L) ? 1 : 2;
        sightAutoDownloadAndPlaySettingStruct.k();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        int i16;
        int i17;
        String str = preference.f186190q;
        if (str.equals("settings_auto_mul_terminal_sync")) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WEIXIN_MUL_TERMINAL_AUTOSYNC_BOOLEAN, Boolean.valueOf(!((Boolean) r2VarD.m(r6, Boolean.TRUE)).booleanValue()));
        }
        if (str.equals("settings_take_photo_auto_save_photo")) {
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, Boolean.valueOf(!((Boolean) r2VarD2.m(r7, Boolean.TRUE)).booleanValue()));
        }
        if (str.equals("settings_take_photo_auto_save_video")) {
            com.tencent.mm.storage.r2 r2VarD3 = rg0.j1.u().d();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, Boolean.valueOf(!((Boolean) r2VarD3.m(r8, Boolean.TRUE)).booleanValue()));
        }
        if (str.equals("settings_sns_auto_play_switch")) {
            com.tencent.mm.storage.r2 r2VarD4 = rg0.j1.u().d();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, Boolean.valueOf(!((Boolean) r2VarD4.m(r9, Boolean.TRUE)).booleanValue()));
        }
        if (str.equals("settings_voip_audio_switch_mobile_net")) {
            boolean zV = ((CheckBoxPreference) preference).V();
            com.tencent.mm.sdk.platformtools.m2.j("ui.settings.SettingsAboutCamera", "switch ext change : open = " + zV + " item value = 137438953472 functionId = 58", null);
            if (zV) {
                this.f150863f &= -137438953473L;
            } else {
                this.f150863f = 137438953472L | this.f150863f;
            }
            int i18 = zV ? 1 : 2;
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 58;
            pw2Var.f407715e = i18;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            rg0.j1.u().d().w(147457, Long.valueOf(this.f150863f));
        }
        if (str.equals("setting_c2c_gallery_query")) {
            ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).Ca(((CheckBoxPreference) preference).V());
            ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).ga(3);
        }
        if (str.equals("setting_c2c_media_clear")) {
            boolean zV2 = ((CheckBoxPreference) preference).V();
            boolean z16 = !zV2;
            com.tencent.mm.sdk.platformtools.m2.j("ui.settings.SettingsAboutCamera", "switch ext2 change : open = " + z16 + " item value = 137438953472 functionId = 97", null);
            long j16 = nt0.w1.j();
            long j17 = z16 ? (-137438953473L) & j16 : 137438953472L | j16;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j17));
            mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", j17);
            int i19 = z16 ? 2 : 1;
            pw2 pw2Var2 = new pw2();
            pw2Var2.f407714d = 97;
            pw2Var2.f407715e = i19;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var2));
            v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
            boolean z17 = !zV2;
            boolean z18 = this.f150865h == 1;
            ((u40.s) vVar).getClass();
            lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
            i17 = 2;
            oh5.l[] lVarArr = new oh5.l[2];
            lVarArr[0] = new oh5.l("original_clean_auto_btn_type", Integer.valueOf(z17 ? 1 : 2));
            i16 = 1;
            lVarArr[1] = new oh5.l("set_from_scene", Integer.valueOf(z18 ? 2 : 1));
            ((kq1.a) vVar2).yc("original_clean_auto_btn", "view_clk", ph5.c1.j(lVarArr), 32337);
        } else {
            i16 = 1;
            i17 = 2;
        }
        SightAutoDownloadAndPlaySettingStruct sightAutoDownloadAndPlaySettingStruct = new SightAutoDownloadAndPlaySettingStruct();
        sightAutoDownloadAndPlaySettingStruct.f57462d = 3;
        if (com.tencent.mm.sdk.platformtools.x8.D0(str, "settings_auto_mul_terminal_sync")) {
            if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_MUL_TERMINAL_AUTOSYNC_BOOLEAN, Boolean.TRUE)).booleanValue()) {
                i16 = i17;
            }
            sightAutoDownloadAndPlaySettingStruct.f57463e = i16;
        } else if (com.tencent.mm.sdk.platformtools.x8.D0(str, "settings_take_photo_auto_save_photo")) {
            if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, Boolean.TRUE)).booleanValue()) {
                i16 = i17;
            }
            sightAutoDownloadAndPlaySettingStruct.f57464f = i16;
        } else if (com.tencent.mm.sdk.platformtools.x8.D0(str, "settings_take_photo_auto_save_video")) {
            if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, Boolean.TRUE)).booleanValue()) {
                i16 = i17;
            }
            sightAutoDownloadAndPlaySettingStruct.f57465g = i16;
        } else if (com.tencent.mm.sdk.platformtools.x8.D0(str, "settings_sns_auto_play_switch")) {
            if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, Boolean.TRUE)).booleanValue()) {
                i16 = i17;
            }
            sightAutoDownloadAndPlaySettingStruct.f57466h = i16;
        } else if (com.tencent.mm.sdk.platformtools.x8.D0(str, "setting_c2c_gallery_query")) {
            if (!M6(1L)) {
                i16 = i17;
            }
            sightAutoDownloadAndPlaySettingStruct.f57467i = i16;
        }
        sightAutoDownloadAndPlaySettingStruct.k();
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f150864g == 1) {
            ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().T(true);
            ji1.h0.a(true, false, true);
        }
    }
}
