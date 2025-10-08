package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class SettingsChattingUI extends MMReportPreference {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150972f;

    /* renamed from: g, reason: collision with root package name */
    public b f150973g;

    public SettingsChattingUI() {
        new CancellationSignal();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50456c5;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Preference preferenceH;
        setMMTitle(R.string.iq6);
        this.f150972f = getPreferenceScreen();
        if (rg0.j1.u().d().q(89, 0) != 2) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150972f).w("settings_recovery");
        }
        if (((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).da() && (preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f150972f).h("settings_bak_chat")) != null) {
            preferenceH.R(R.string.f48819o71);
        }
        setBackBtn(new ga(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (rg0.j1.b().m()) {
            initView();
        } else {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        g gVar = g.f151584a;
        if (this.f150973g == null) {
            this.f150973g = new e(this.f150972f, "settings_bak_chat");
        }
        gVar.d(this.f150973g);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        str.getClass();
        switch (str) {
            case "settings_chatting_bg":
                Intent intent = new Intent();
                intent.setClass(this, SettingsChattingBackgroundUI.class);
                AppCompatActivity context = getContext();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsChattingUI", "goTosetChattingBackground", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/setting/ui/setting/SettingsChattingUI", "goTosetChattingBackground", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return true;
            case "settings_bak_chat":
                ((com.tencent.mm.ui.base.preference.h0) this.f150972f).notifyDataSetChanged();
                Intent className = new Intent().setClassName(getContext(), "com.tencent.mm.plugin.backup.backupui.BackupChooseBackupModeUI");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(className);
                Collections.reverse(arrayList2);
                ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsChattingUI", "goToBackup", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList2.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsChattingUI", "goToBackup", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return true;
            case "settings_reset":
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsChattingUI", "Clean all messages do confirm.", null);
                AppCompatActivity context2 = getContext();
                Intent className2 = new Intent().setClassName(this, "com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(className2);
                Collections.reverse(arrayList3);
                ie0.a.d(context2, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsChattingUI", "goTosetReset", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList3.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/setting/ui/setting/SettingsChattingUI", "goTosetReset", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return true;
            case "settings_voice_play_mode":
                rg0.j1.u().d().w(26, Boolean.valueOf(!((Boolean) rg0.j1.u().d().l(26, Boolean.FALSE)).booleanValue()));
                return true;
            case "settings_recovery":
                Intent className3 = new Intent().setClassName(getContext(), "com.tencent.mm.plugin.dbbackup.DBRecoveryUI");
                className3.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
                AppCompatActivity context3 = getContext();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(className3);
                Collections.reverse(arrayList4);
                ie0.a.d(context3, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsChattingUI", "goToRecovery", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context3.startActivity((Intent) arrayList4.get(0));
                ie0.a.f(context3, "com/tencent/mm/plugin/setting/ui/setting/SettingsChattingUI", "goToRecovery", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return true;
            case "settings_enter_button_send":
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150972f).h("settings_enter_button_send");
                if (checkBoxPreference != null) {
                    rg0.j1.u().d().w(66832, Boolean.valueOf(!checkBoxPreference.V()));
                    HashMap map = new HashMap();
                    map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Boolean.valueOf(checkBoxPreference.V()));
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("independent_send_msg_setting_btn", "view_clk", map, 30529);
                }
                return true;
            case "settings_emoji_manager":
                Intent intent2 = new Intent();
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_emoticon_new_personal_center_andr, false)) {
                    intent2.putExtra(String.valueOf(10931), 3);
                    oq4.l.j(getContext(), "emoji", ".ui.EmoticonNewPersonCenterManagerActivity", intent2, null);
                } else {
                    intent2.putExtra(String.valueOf(10931), 2);
                    oq4.l.j(getContext(), "emoji", ".ui.EmojiMineUI", intent2, null);
                }
                return true;
            default:
                return false;
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150972f).h("settings_voice_play_mode");
        if (checkBoxPreference != null) {
            checkBoxPreference.W(((Boolean) rg0.j1.u().d().l(26, Boolean.FALSE)).booleanValue());
            checkBoxPreference.f186195v = false;
        }
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150972f).h("settings_enter_button_send");
        if (checkBoxPreference2 != null) {
            boolean z16 = !((Boolean) rg0.j1.u().d().l(66832, Boolean.FALSE)).booleanValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsChattingUI", "onResume enterButtonSend:%s", Boolean.valueOf(z16));
            checkBoxPreference2.W(z16);
            checkBoxPreference2.f186195v = false;
        }
        g gVar = g.f151584a;
        if (this.f150973g == null) {
            this.f150973g = new e(this.f150972f, "settings_bak_chat");
        }
        gVar.c(this.f150973g);
    }
}
