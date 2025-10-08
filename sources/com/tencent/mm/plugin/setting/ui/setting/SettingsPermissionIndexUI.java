package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.UserPrivacySettingClientReportStruct;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI;", "Lcom/tencent/mm/plugin/setting/ui/setting/report/MMReportPreference;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SettingsPermissionIndexUI extends MMReportPreference {

    /* renamed from: f, reason: collision with root package name */
    public String f151188f = "";

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f151189g = oh5.h.a(gj.f151614d);

    public static final void M6(SettingsPermissionIndexUI settingsPermissionIndexUI, String str) {
        settingsPermissionIndexUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(settingsPermissionIndexUI.getContext(), "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public final void N6(TextView textView, di5.l lVar) {
        SpannableString spannableString = new SpannableString(textView.getText());
        spannableString.setSpan(new fj(lVar), 0, spannableString.length(), 17);
        textView.setText(spannableString);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        com.tencent.mm.pluginsdk.ui.span.a0.g(textView, spannableString);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getBottomView() {
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.clw, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        String string = rg0.j1.u().d().l(274436, "").toString();
        h0Var.f292782d = string;
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            h0Var.f292782d = com.tencent.mm.sdk.platformtools.k2.e();
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) h0Var.f292782d) && !com.tencent.mm.sdk.platformtools.x8.w0((String) h0Var.f292782d)) {
            h0Var.f292782d = "";
        }
        if (wk5.i0.n((String) h0Var.f292782d, "cn", true)) {
            TextView textView = (TextView) linearLayout.findViewById(R.id.mq5);
            kotlin.jvm.internal.o.d(textView);
            N6(textView, new cj(this, h0Var));
            textView.setVisibility(0);
        }
        View viewFindViewById = linearLayout.findViewById(R.id.f43121mq4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        N6((TextView) viewFindViewById, new dj(this, h0Var));
        return linearLayout;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50450bz;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0090  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsPermissionIndexUI.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        kotlin.jvm.internal.o.d(preference);
        String str = preference.f186190q;
        if (str != null) {
            switch (str.hashCode()) {
                case -2127957195:
                    if (str.equals("setting_privacy_personal_ad_mgr")) {
                        String strA = this.f151188f;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                            strA = com.tencent.mm.ui.tools.ub.a(strA, "lang=" + com.tencent.mm.sdk.platformtools.k2.f(this));
                            kotlin.jvm.internal.o.f(strA, "safelyUrlConcatParam(...)");
                        }
                        Intent intent = new Intent();
                        intent.putExtra("showShare", false);
                        intent.putExtra("rawUrl", strA);
                        intent.putExtra("show_feedback", false);
                        intent.putExtra("show_bottom", false);
                        intent.putExtra("needRedirect", false);
                        intent.putExtra("neverGetA8Key", false);
                        oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
                        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct = new UserPrivacySettingClientReportStruct();
                        userPrivacySettingClientReportStruct.f58602d = 54L;
                        userPrivacySettingClientReportStruct.k();
                        return true;
                    }
                    break;
                case -1179310352:
                    if (str.equals("setting_wechat_personal_info_export")) {
                        Intent intent2 = new Intent();
                        intent2.putExtra("showShare", false);
                        intent2.putExtra("rawUrl", (String) ((oh5.n) this.f151189g).getValue());
                        intent2.putExtra("show_feedback", false);
                        intent2.putExtra("show_bottom", false);
                        intent2.putExtra("needRedirect", false);
                        intent2.putExtra("neverGetA8Key", false);
                        oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent2, null);
                        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct2 = new UserPrivacySettingClientReportStruct();
                        userPrivacySettingClientReportStruct2.f58602d = 51L;
                        userPrivacySettingClientReportStruct2.k();
                        return true;
                    }
                    break;
                case 264218592:
                    if (str.equals("settings_privacy_app_permission")) {
                        Intent intent3 = new Intent(this, (Class<?>) SettingsAuthUI.class);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent3);
                        Collections.reverse(arrayList);
                        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct3 = new UserPrivacySettingClientReportStruct();
                        userPrivacySettingClientReportStruct3.f58602d = 53L;
                        userPrivacySettingClientReportStruct3.k();
                        return true;
                    }
                    break;
                case 765127884:
                    if (str.equals("setting_privacy_personal_info_export")) {
                        Intent intent4 = new Intent(getContext(), (Class<?>) SettingsPersonalInfoPreviewUI.class);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent4);
                        Collections.reverse(arrayList2);
                        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct4 = new UserPrivacySettingClientReportStruct();
                        userPrivacySettingClientReportStruct4.f58602d = 51L;
                        userPrivacySettingClientReportStruct4.k();
                        return true;
                    }
                    break;
                case 1795686324:
                    if (str.equals("settings_privacy_sys_permission")) {
                        Intent intent5 = new Intent(getContext(), (Class<?>) SettingsSystemPermissionUI.class);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(intent5);
                        Collections.reverse(arrayList3);
                        ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList3.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPermissionIndexUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        UserPrivacySettingClientReportStruct userPrivacySettingClientReportStruct5 = new UserPrivacySettingClientReportStruct();
                        userPrivacySettingClientReportStruct5.f58602d = 52L;
                        userPrivacySettingClientReportStruct5.k();
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
