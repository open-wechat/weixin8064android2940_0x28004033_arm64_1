package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.UserPrivacySettingClientReportStruct;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import wq4.fy5;
import wq4.m26;
import wq4.pw2;

/* loaded from: classes7.dex */
public class SettingsPrivacyUI extends MMReportPreference {

    /* renamed from: x */
    public static final /* synthetic */ int f151203x = 0;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f151204f;

    /* renamed from: g */
    public int f151205g;

    /* renamed from: h */
    public long f151206h;

    /* renamed from: i */
    public long f151207i;

    /* renamed from: m */
    public final HashMap f151208m = new HashMap();

    /* renamed from: n */
    public String f151209n = "";

    /* renamed from: o */
    public boolean f151210o = true;

    /* renamed from: p */
    public boolean f151211p = false;

    /* renamed from: q */
    public boolean f151212q = false;

    /* renamed from: r */
    public boolean f151213r = false;

    /* renamed from: s */
    public boolean f151214s = false;

    /* renamed from: t */
    public boolean f151215t = true;

    /* renamed from: u */
    public m26 f151216u = null;

    /* renamed from: v */
    public boolean f151217v = false;

    /* renamed from: w */
    public int f151218w = 0;

    public final void M6(LinearLayout linearLayout, int i16, int i17, boolean z16, View.OnClickListener onClickListener) {
        TextView textView = (TextView) View.inflate(getContext(), R.layout.cbx, null);
        textView.setText(i16);
        textView.setTag(Integer.valueOf(i17));
        linearLayout.addView(textView);
        textView.setOnClickListener(onClickListener);
        if (z16) {
            textView.setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_on, 0, 0, 0);
        }
    }

    public final boolean N6(boolean z16, int i16, int i17) {
        if (z16) {
            this.f151205g = i16 | this.f151205g;
        } else {
            this.f151205g = (~i16) & this.f151205g;
        }
        this.f151208m.put(Integer.valueOf(i17), Integer.valueOf(z16 ? 1 : 2));
        return true;
    }

    public final void O6() {
        CheckBoxPreference checkBoxPreference;
        fy5 fy5Var = new fy5();
        m26 m26VarDa = ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).da();
        if (cw3.q0.c() != null) {
            fy5Var = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).g1(this.f151209n);
        }
        if (fy5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingPrivacy", "userinfo is null", null);
            return;
        }
        this.f151210o = (nt0.w1.o() & 32768) == 0;
        StringBuilder sb6 = new StringBuilder("isSnsOpenEntrance ");
        sb6.append(this.f151210o);
        sb6.append(", install true, flag ");
        sb6.append((32768 & nt0.w1.o()) == 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingPrivacy", sb6.toString(), null);
        if (this.f151210o) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151204f).m("settings_story_notify", false);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f151204f).m("settings_story_notify", true);
        }
        if (this.f151210o && (checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151204f).h("settings_story_notify")) != null) {
            checkBoxPreference.f186195v = false;
            boolean z16 = m26VarDa.f404617d == 0;
            this.f151215t = z16;
            if (z16) {
                checkBoxPreference.W(true);
            } else {
                checkBoxPreference.W(false);
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151204f).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public com.tencent.mm.ui.base.preference.h0 createAdapter(SharedPreferences sharedPreferences) {
        return new com.tencent.mm.ui.base.preference.b(this, getListView(), sharedPreferences);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.bs;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.ioy);
        setBackBtn(new ik(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingPrivacy", "init function status: " + Integer.toBinaryString(this.f151205g) + "extStatus: " + Long.toBinaryString(this.f151206h) + " FinderSetting: " + Long.toBinaryString(this.f151207i), null);
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151204f).h("settings_need_verify");
        checkBoxPreference.f186195v = false;
        checkBoxPreference.W((this.f151205g & 32) != 0);
        String str = (String) rg0.j1.u().d().l(6, null);
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151204f).h("settings_recommend_mobilefriends_to_me");
        checkBoxPreference2.f186195v = false;
        if (str == null || str.length() <= 0) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151204f).v(checkBoxPreference2);
        } else {
            checkBoxPreference2.W(!((this.f151205g & 256) != 0));
        }
        CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f151204f).h("settings_find_google_contact");
        checkBoxPreference3.f186195v = false;
        checkBoxPreference3.W(!((this.f151205g & 1048576) != 0));
        String str2 = (String) rg0.j1.u().d().l(208903, null);
        if (!com.tencent.mm.sdk.platformtools.x8.P0(this) || TextUtils.isEmpty(str2)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151204f).v(checkBoxPreference3);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151204f).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151204f = getPreferenceScreen();
        this.f151205g = nt0.w1.q();
        this.f151206h = nt0.w1.k();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        this.f151207i = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L);
        this.f151209n = nt0.w1.s();
        m26 m26VarDa = ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).da();
        this.f151216u = m26VarDa;
        this.f151215t = m26VarDa.f404617d == 0;
        this.f151218w = getIntent().getIntExtra("enter_scene", 0);
        initView();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14098, 9);
        int i16 = this.f151218w;
        if (i16 == 1 || i16 == 2) {
            fy5 fy5Var = new fy5();
            if (cw3.q0.c() != null) {
                fy5Var = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).g1(this.f151209n);
            }
            if (fy5Var != null) {
                int i17 = fy5Var.f399503g;
                int i18 = fy5Var.f399504h;
                this.f151211p = i18 == 4320 && (i17 & 4096) > 0;
                this.f151212q = i18 == 72 && (i17 & 4096) > 0;
                this.f151214s = i18 == 720 && (i17 & 4096) > 0;
                this.f151213r = (i17 & 2048) > 0;
            }
            fy5 fy5Var2 = new fy5();
            if (cw3.q0.c() != null) {
                fy5Var2 = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).g1(this.f151209n);
            }
            if (fy5Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingPrivacy", "userinfo is null", null);
            } else {
                int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_RECENT_RED_DOT_WILL_SHOW_ID_INT, 0)).intValue();
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_RECENT_RED_DOT_DID_SHOW_ID_INT;
                if (iIntValue > ((Integer) r2VarD.m(y2Var, 0)).intValue()) {
                    rg0.j1.u().d().x(y2Var, Integer.valueOf(iIntValue));
                    O6();
                }
                AppCompatActivity context = getContext();
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.f198339w = c05.b.a(context).getString(R.string.sg);
                aVar.f198315a = c05.b.a(context).getString(R.string.bdn);
                View viewInflate = View.inflate(getContext(), R.layout.bxx, null);
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.nua);
                View.OnClickListener hkVar = new hk(this, linearLayout);
                M6(linearLayout, R.string.bdp, 1, this.f151211p, hkVar);
                M6(linearLayout, R.string.bdq, 3, this.f151214s, hkVar);
                M6(linearLayout, R.string.bdr, 0, this.f151212q, hkVar);
                M6(linearLayout, R.string.bdo, 2, (this.f151211p || this.f151212q || this.f151214s) ? false : true, hkVar);
                aVar.L = viewInflate;
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
                g0Var.e(aVar);
                com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                linearLayout.setTag(g0Var);
                g0Var.show();
                addDialog(g0Var);
            }
        }
        boolean zXg = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        boolean z16 = !((nt0.w1.k() & 34359738368L) != 0);
        boolean z17 = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) bv4.n0.c(l44.a0.class)).X7() == 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingPrivacy", "[isShowFinderEntrance] show:%s open:%s, isTeenModeAndNothing:%s", Boolean.valueOf(zXg), Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (zXg && z16 && !z17) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151204f).m("setting_privacy_video_item", false);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f151204f).m("setting_privacy_video_item", true);
        }
        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct = new UserPrivacySettingClientReportStruct();
        userPrivacySettingClientReportStruct.f58602d = 1L;
        userPrivacySettingClientReportStruct.k();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.u().d().w(7, Integer.valueOf(this.f151205g));
        rg0.j1.u().d().w(147457, Long.valueOf(this.f151206h));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, Long.valueOf(this.f151207i));
        HashMap map = this.f151208m;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = iIntValue;
            pw2Var.f407715e = iIntValue2;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        }
        map.clear();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingPrivacy", str + " item has been clicked!", null);
        getDefaultSharedPreferences();
        if (str.equals("settings_need_verify")) {
            N6(((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_need_verify")).V(), 32, 4);
            return true;
        }
        if (str.equals("settings_recommend_mobilefriends_to_me")) {
            N6(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_recommend_mobilefriends_to_me")).V(), 256, 7);
            return true;
        }
        if (str.equals("settings_about_blacklist")) {
            nt0.e7 e7VarA = nt0.f7.a(getString(R.string.fsb));
            Intent intent = new Intent();
            intent.putExtra("filter_type", e7VarA.a());
            intent.putExtra("titile", getString(R.string.ix6));
            intent.putExtra("list_attr", 32768);
            ((com.tencent.mm.app.p7) hp3.g.b()).getClass();
            intent.setClassName(this, "com.tencent.mm.ui.contact.SelectSpecialContactUI");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/app/WorkerUICallbackImpl", "startSelectSpecialContactUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/app/WorkerUICallbackImpl", "startSelectSpecialContactUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("setting_privacy_chatting_item")) {
            Intent intent2 = new Intent();
            intent2.addFlags(268435456);
            intent2.putExtra("intent_status_show_bottom_tips", getString(R.string.bk5));
            intent2.setClassName(this, "com.tencent.mm.ui.contact.privacy.ContactMgrOnlyChatUI");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("setting_privacy_sns_item")) {
            Intent intent3 = new Intent(this, (Class<?>) SettingsSnsPrivacyUI.class);
            intent3.putExtra("need_matte_high_light_item", getIntent().getStringExtra("need_matte_high_light_item"));
            intent3.putExtra("enter_scene", getIntent().getIntExtra("enter_scene", 0));
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent3);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("setting_privacy_video_item")) {
            Intent intent4 = new Intent();
            intent4.addFlags(268435456);
            intent4.putExtra("intent_status_from_privacy_to_video_setting", true);
            oq4.l.j(this, "finder", ".ui.FinderManagementUI", intent4, null);
            return true;
        }
        if (str.equals("setting_privacy_watch_item")) {
            Intent intent5 = new Intent();
            intent5.putExtra("intent_status_from_privacy_to_tophistory_setting", true);
            com.tencent.mm.plugin.websearch.o1.h(this, ".ui.home.TopStorySettingUI", intent5);
            return true;
        }
        if (str.equals("setting_privacy_wx_sport_item")) {
            Intent intent6 = new Intent();
            intent6.setClassName(this, "com.tencent.mm.ui.contact.privacy.SportBlackListUI");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent6);
            Collections.reverse(arrayList4);
            ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList4.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_find_google_contact")) {
            N6(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_find_google_contact")).V(), 1048576, 29);
            return true;
        }
        if (str.equals("settings_add_me_way")) {
            Intent intent7 = new Intent(this, (Class<?>) SettingsAddMeUI.class);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(intent7);
            Collections.reverse(arrayList5);
            ie0.a.d(this, arrayList5.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList5.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_auth_manage")) {
            if (com.tencent.mm.sdk.platformtools.i9.MeSetPrivacyPermissions.k(this, null)) {
                Intent intent8 = new Intent(this, (Class<?>) SettingsManageAuthUI.class);
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(intent8);
                Collections.reverse(arrayList6);
                ie0.a.d(this, arrayList6.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList6.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPrivacyUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } else {
            if (str.equals("settings_story_notify")) {
                boolean z16 = !this.f151215t;
                this.f151215t = z16;
                if (z16) {
                    this.f151216u.f404617d = 0;
                } else {
                    this.f151216u.f404617d = 1;
                }
                q14.f fVar = (q14.f) bv4.n0.c(q14.f.class);
                String str2 = this.f151209n;
                m26 m26Var = this.f151216u;
                ((p14.e) fVar).getClass();
                e24.g gVarG = v14.w.f377876t.g();
                if (str2 != null && m26Var != null) {
                    e24.f fVarX0 = gVarG.x0(str2);
                    fVarX0.field_userInfo = m26Var.toByteArray();
                    gVarG.g1(fVarX0);
                }
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(71, this.f151216u));
                O6();
                return true;
            }
            if (str.equals("settings_ad_manage")) {
                String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_oversea_admanage_url_android, "", true);
                Intent intent9 = new Intent();
                intent9.putExtra("rawUrl", String.format(strFa, com.tencent.mm.sdk.platformtools.k2.f(this), com.tencent.mm.sdk.platformtools.k2.e()));
                intent9.putExtra("showShare", false);
                intent9.putExtra("show_bottom", false);
                oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent9, null);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f151205g = nt0.w1.q();
        this.f151206h = nt0.w1.k();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        this.f151207i = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L);
        O6();
        if (this.f151217v) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("need_matte_high_light_item");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            int iO = ((com.tencent.mm.ui.base.preference.h0) this.f151204f).o(stringExtra);
            setSelection(iO - 3);
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new fk(this, iO), 10L);
        }
        this.f151217v = true;
    }
}
