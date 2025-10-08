package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CheckIsSupportSoterFingerprintEvent;
import com.tencent.mm.autogen.events.RequestStartFaceManageEvent;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.PluginTextPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.TextPreference;

/* loaded from: classes9.dex */
public class SettingsAccountInfoUI extends MMReportPreference implements ht4.x0 {

    /* renamed from: h, reason: collision with root package name */
    public static final String f150898h = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fyt) + "/cgi-bin/readtemplate?check=false&t=weixin_faq_verifyaccount&platform=android&lang=%s";

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150899f;

    /* renamed from: g, reason: collision with root package name */
    public View f150900g;

    public SettingsAccountInfoUI() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(0, R.string.iqc);
        sparseIntArray.put(-82, R.string.inx);
        sparseIntArray.put(-83, R.string.inu);
        sparseIntArray.put(-84, R.string.inv);
        sparseIntArray.put(-85, R.string.inq);
        sparseIntArray.put(-86, R.string.iny);
    }

    public final void M6() {
        CheckIsSupportSoterFingerprintEvent checkIsSupportSoterFingerprintEvent = new CheckIsSupportSoterFingerprintEvent();
        checkIsSupportSoterFingerprintEvent.e();
        dl.q2 q2Var = checkIsSupportSoterFingerprintEvent.f51398g;
        q2Var.getClass();
        q2Var.getClass();
        Boolean bool = Boolean.FALSE;
        q2Var.getClass();
        q2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAccountInfoUI", "check is support soter, isSupportSoter: %b, isSupportFP: %b, isSystemHasFPEnrolled: %b", bool, bool, bool);
        ((com.tencent.mm.ui.base.preference.h0) this.f150899f).m("settings_fingerprint_title", true);
    }

    public final void N6() {
        if (((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_manage_login_device") == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsAccountInfoUI", "safedevicesate preference is null", null);
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150899f).m("settings_manage_login_device", false);
        if (nt0.w1.f() != 1) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150899f).m("settings_manage_login_device", true);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean autoRefresh() {
        return true;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        N6();
        M6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50453c2;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.f48809ip1);
        this.f150899f = getPreferenceScreen();
        View viewInflate = View.inflate(this, R.layout.ckf, null);
        this.f150900g = viewInflate;
        ((TextView) viewInflate.findViewById(R.id.mmq)).setText(getString(R.string.irg));
        ((MMLimitedClearEditText) this.f150900g.findViewById(R.id.mmp)).getEditText().setInputType(129);
        if (com.tencent.mm.sdk.platformtools.i9.MeSetSecurityVoicePrint.h() || com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VoiceprintEntry"), 0) != 1) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150899f).m("settings_voiceprint_title", true);
        } else {
            if (!rg0.j1.a()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsAccountInfoUI", "update voiceprint dot, account not ready!", null);
                return;
            }
            IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_voiceprint_title");
            if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_VOICEPRINT_SETTING_ACCOUNT_INFO_NEW_SHOW_BOOLEAN, Boolean.FALSE)).booleanValue() && (rg0.j1.u().d().q(40, 0) & 131072) == 0) {
                iconPreference.U = getString(R.string.f46472wv);
                iconPreference.V = R.drawable.asx;
                iconPreference.g0(0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAccountInfoUI", "show voiceprint dot", null);
                ((com.tencent.mm.ui.base.preference.h0) this.f150899f).notifyDataSetChanged();
            }
        }
        if (nt0.w1.f() != 1) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150899f).m("settings_manage_login_device", true);
        }
        setBackBtn(new b7(this));
        jc3.i.ga().k((NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_more_safe"));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        rg0.j1.u().d().a(this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.u().d().e(this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAccountInfoUI", str + " item has been clicked!", null);
        nt0.w1.s();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (str.equals("settings_about_vuser_about")) {
            com.tencent.mm.sdk.platformtools.x8.b1(getContext(), String.format(f150898h, com.tencent.mm.sdk.platformtools.k2.d()));
        } else if (str.equals("settings_independent_password")) {
            Intent intent = new Intent();
            intent.putExtra("kintent_hint", getString(R.string.itc));
            startActivity(RegByMobileSetPwdUI.class, intent);
        } else if (str.equals("settings_manage_login_device")) {
            oq4.l.h(this, "account", ".security.ui.MySafeDeviceListUI");
        } else if (str.equals("settings_security_center")) {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("WeChatSafeCenterUrl");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAccountInfoUI", "safe center url %s", strD);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
                strD = getString(R.string.l8n) + com.tencent.mm.sdk.platformtools.k2.d();
            }
            AppCompatActivity context = getContext();
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", strD);
            intent2.putExtra("showShare", true);
            intent2.putExtra("show_bottom", false);
            intent2.putExtra("needRedirect", false);
            intent2.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
            intent2.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
            oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent2, null);
        } else if (str.equals("settings_voiceprint_title")) {
            if (com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VoiceprintEntry"), 0) == 1 && (rg0.j1.u().d().q(40, 0) & 131072) == 0) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_VOICEPRINT_SETTING_ACCOUNT_INFO_NEW_SHOW_BOOLEAN, Boolean.FALSE);
                ((IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_voiceprint_title")).g0(8);
                ((com.tencent.mm.ui.base.preference.h0) this.f150899f).notifyDataSetChanged();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAccountInfoUI", "unset setting account info new show", null);
            }
            oq4.l.h(getContext(), "voiceprint", "com.tencent.mm.plugin.voiceprint.ui.VoicePrintStateSettingUI");
        } else if (str.equals("settings_facedect_title")) {
            RequestStartFaceManageEvent requestStartFaceManageEvent = new RequestStartFaceManageEvent();
            requestStartFaceManageEvent.f52048g.f214013a = this;
            requestStartFaceManageEvent.e();
            boolean z16 = requestStartFaceManageEvent.f52049h.f214122a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAccountInfoUI", "hy: is start to face settings succ: %b", Boolean.valueOf(z16));
            if (!z16) {
                tw4.u7.makeText(getContext(), getString(R.string.c7s), 0).show();
            }
        } else if (str.equals("settings_trust_friend")) {
            startActivity(SettingsTrustFriendUI.class);
        } else if (str.equals("settings_more_safe")) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().j(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_SETTINGS_MORE_SAFE_STRING_SYNC);
            jc3.i.ga().a(52);
            startActivity(SettingsMoreSafeUI.class);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_more_safe");
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        if (ke0.a.g().d(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_SETTINGS_MORE_SAFE_STRING_SYNC)) {
            iconPreference.i0(0);
        } else {
            iconPreference.i0(8);
        }
        N6();
        M6();
        ((com.tencent.mm.ui.base.preference.h0) this.f150899f).m("settings_facedect_title", true);
        PluginTextPreference pluginTextPreference = (PluginTextPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_about_vusertitle");
        SelfVuserPreference selfVuserPreference = (SelfVuserPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_about_vuserinfo");
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_about_vuser_about");
        int iQ1 = com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(66049, null));
        if (iQ1 != 0) {
            pluginTextPreference.Q = 8;
            pluginTextPreference.N = pluginTextPreference.f186180d.getString(R.string.bjb);
            selfVuserPreference.K = new BitmapDrawable(getResources(), nt0.x7.b() != null ? com.tencent.mm.sdk.platformtools.j.a(((o24.d) nt0.x7.b()).b(iQ1, true), 2.0f) : null);
            selfVuserPreference.L = (String) rg0.j1.u().d().l(66050, null);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f150899f).v(pluginTextPreference);
            ((com.tencent.mm.ui.base.preference.h0) this.f150899f).v(selfVuserPreference);
            ((com.tencent.mm.ui.base.preference.h0) this.f150899f).v(preferenceH);
        }
        TextPreference textPreference = (TextPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150899f).h("settings_security_center_tip");
        if (textPreference != null) {
            CharSequence text = getText(R.string.ixy);
            textPreference.L = text;
            textPreference.K = 3;
            TextView textView = textPreference.M;
            if (textView != null) {
                textView.setText(text);
                textPreference.M.setGravity(textPreference.K);
            }
        }
        super.onResume();
    }
}
