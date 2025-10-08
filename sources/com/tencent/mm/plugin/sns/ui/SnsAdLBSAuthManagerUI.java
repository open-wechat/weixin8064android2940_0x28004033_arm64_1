package com.tencent.mm.plugin.sns.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/SnsAdLBSAuthManagerUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SnsAdLBSAuthManagerUI extends MMPreference {

    /* renamed from: f, reason: collision with root package name */
    public int f156936f;

    /* renamed from: e, reason: collision with root package name */
    public final String f156935e = "SnsAdLBSAuthManagerUI";

    /* renamed from: g, reason: collision with root package name */
    public String f156937g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f156938h = "";

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        SnsMethodCalculate.markStartTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
        SnsMethodCalculate.markEndTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
        return R.xml.f50477co;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
        super.onCreate(bundle);
        setMMTitle(R.string.j7o);
        setBackBtn(new ra(this));
        this.f156936f = getIntent().getIntExtra("sns_landig_pages_from_source", 0);
        String stringExtra = getIntent().getStringExtra("sns_landing_pages_rawSnsId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f156937g = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("sns_landing_pages_ux_info");
        this.f156938h = stringExtra2 != null ? stringExtra2 : "";
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("snsid", this.f156937g);
        jSONObject.put("uxinfo", this.f156938h);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f156936f);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("action", "exposed");
        jSONObject.put("extInfo", jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        pw3.l0.a("location_ad_auth_ui_report", string);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
        String str = preference != null ? preference.f186190q : null;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
            return false;
        }
        if (rVar == null) {
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f156935e, "onPreferenceTreeClick() called with: screen = " + rVar + ", pref = " + preference, null);
        if (kotlin.jvm.internal.o.b(str, "sns_ad_can_request_lbs")) {
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) rVar).h("sns_ad_can_request_lbs");
            CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
            boolean zV = checkBoxPreference != null ? checkBoxPreference.V() : false;
            com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("sns_ad_landing_page_key");
            if (r4VarH == null) {
                SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
                return false;
            }
            r4VarH.putBoolean("canRequestLBS", zV);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", this.f156937g);
            jSONObject.put("uxinfo", this.f156938h);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f156936f);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action", zV ? "click_to_enable" : "click_to_disable");
            jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "lbs_auth");
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            pw3.l0.a("location_ad_auth_ui_report", string);
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
            return true;
        }
        if (!str.equals("sns_ad_can_auto_fill_data")) {
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
            return false;
        }
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) rVar).h("sns_ad_can_auto_fill_data");
        CheckBoxPreference checkBoxPreference2 = preferenceH2 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH2 : null;
        boolean zV2 = checkBoxPreference2 != null ? checkBoxPreference2.V() : false;
        com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("sns_ad_landing_page_key");
        if (r4VarH2 == null) {
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
            return false;
        }
        r4VarH2.putBoolean("canAutoFillData", zV2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("snsid", this.f156937g);
        jSONObject3.put("uxinfo", this.f156938h);
        jSONObject3.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f156936f);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("action", zV2 ? "click_to_enable" : "click_to_disable");
        jSONObject4.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "auto_fill");
        jSONObject3.put("extInfo", jSONObject4);
        String string2 = jSONObject3.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        pw3.l0.a("location_ad_auth_ui_report", string2);
        SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
        super.onResume();
        String str = this.f156935e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onResume() called", null);
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("sns_ad_landing_page_key");
        if (r4VarH == null) {
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
            return;
        }
        boolean z16 = r4VarH.getBoolean("canRequestLBS", false);
        boolean z17 = r4VarH.getBoolean("canAutoFillData", false);
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        Preference preferenceH = preferenceScreen != null ? ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("sns_ad_can_request_lbs") : null;
        CheckBoxPreference checkBoxPreference = preferenceH instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH : null;
        if (checkBoxPreference != null) {
            checkBoxPreference.W(z16);
        }
        Preference preferenceH2 = preferenceScreen != null ? ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("sns_ad_can_auto_fill_data") : null;
        CheckBoxPreference checkBoxPreference2 = preferenceH2 instanceof CheckBoxPreference ? (CheckBoxPreference) preferenceH2 : null;
        if (checkBoxPreference2 != null) {
            checkBoxPreference2.W(z17);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "init data canAutoFillData= " + z17 + " canRequestLBS= " + z16, null);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI");
    }
}
