package com.tencent.mm.app;

import com.tencent.mm.repairer.config.global.RepairerConfigGlobalVasSwitch;
import com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifeSyncBarrierSwitch;
import com.tencent.mm.ui.te;
import java.util.Set;

/* loaded from: classes9.dex */
public final class r7 implements l45.c {

    /* renamed from: c */
    public static Boolean f51159c;

    /* renamed from: b */
    public static final r7 f51158b = new r7();

    /* renamed from: d */
    public static final s45.f f51160d = new q7();

    /* renamed from: e */
    public static final Set f51161e = ph5.z.y0(new String[]{"com.tencent.mm.plugin.setting.ui.setting.SettingsUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAccountInfoUI", "com.tencent.mm.plugin.voiceprint.ui.SettingsVoicePrintUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsMoreSafeUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsNotificationUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsSpecialSceneNotificationUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsActiveTimeUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsChattingUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsChattingBackgroundUI", "com.tencent.mm.plugin.backup.backupui.BackupChooseBackupModeUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsPrivacyUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAddMeUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsSnsPrivacyUI", "com.tencent.mm.plugin.topstory.ui.home.TopStorySettingUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsPermissionIndexUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutSystemUI", "com.tencent.mm.plugin.setting.ui.setting.SettingDarkMode", "com.tencent.mm.plugin.setting.ui.setting.SettingsFontUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutCamera", "com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsPluginsUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsNetStatUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutMicroMsgUI"});

    /* renamed from: f */
    public static final Set f51162f = ph5.p1.c("com.tencent.mm.plugin.setting.ui.setting.SettingsPersonalInfoUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsModifyNameUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsPersonalMoreUI", "com.tencent.mm.plugin.subapp.ui.pluginapp.AddMoreFriendsUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAccountInfoUI", "com.tencent.mm.plugin.voiceprint.ui.SettingsVoicePrintUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsMoreSafeUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsNotificationUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsSpecialSceneNotificationUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsActiveTimeUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsChattingUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsChattingBackgroundUI", "com.tencent.mm.plugin.backup.backupui.BackupChooseBackupModeUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsPrivacyUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAddMeUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsSnsPrivacyUI", "com.tencent.mm.plugin.topstory.ui.home.TopStorySettingUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsPermissionIndexUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutSystemUI", "com.tencent.mm.plugin.setting.ui.setting.SettingDarkMode", "com.tencent.mm.plugin.setting.ui.setting.SettingsFontUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutCamera", "com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsPluginsUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsNetStatUI", "com.tencent.mm.plugin.setting.ui.setting.SettingsAboutMicroMsgUI", "com.tencent.mm.plugin.appbrand.ui.privacy.manage.LuggagePrivacyManageUI", "com.tencent.mm.plugin.repairer.ui.demo.RepairerNewLifeDebugUI");

    /* renamed from: g */
    public static final Set f51163g = ph5.o1.a("com.tencent.mm.plugin.profile.ui.ContactInfoUI");

    @Override // l45.c
    public boolean a(String str) {
        return ph5.n0.M(f51163g, str);
    }

    @Override // l45.c
    public void b() {
        if (qy1.d.g().c(new RepairerConfigNewLifeSyncBarrierSwitch()) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VAS.WxVAS", "sendSyncBarrier", null);
            te.f196678d.c();
        }
    }

    @Override // l45.c
    public void c(boolean z16) {
        f51159c = Boolean.valueOf(z16);
    }

    @Override // l45.c
    public boolean d(String str) {
        return ph5.n0.M(f51162f, str);
    }

    @Override // l45.c
    public boolean e() {
        Boolean bool = f51159c;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigGlobalVasSwitch()) == 1;
        f51159c = Boolean.valueOf(z16);
        return z16;
    }

    @Override // l45.c
    public void f() {
        if (qy1.d.g().c(new RepairerConfigNewLifeSyncBarrierSwitch()) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VAS.WxVAS", "removeSyncBarrier", null);
            te.f196678d.b();
        }
    }
}
