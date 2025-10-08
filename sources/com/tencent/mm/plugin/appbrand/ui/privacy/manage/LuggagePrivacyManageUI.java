package com.tencent.mm.plugin.appbrand.ui.privacy.manage;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.ui.privacy.AppBrandPrivacyPageContainerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SummaryBelowPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import j11.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sc1.u;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/privacy/manage/LuggagePrivacyManageUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class LuggagePrivacyManageUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f84714e = 0;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        setMMTitle(R.string.f46618a43);
        setBackBtn(new u(this));
        r preferenceScreen = getPreferenceScreen();
        if (preferenceScreen != null) {
            Preference preference = new Preference(this);
            preference.J("AppBrandPrivacyManage");
            preference.f186195v = false;
            preference.R(R.string.f46620a45);
            h0 h0Var = (h0) preferenceScreen;
            h0Var.d(preference, -1);
            SummaryBelowPreference summaryBelowPreference = new SummaryBelowPreference(this, null);
            summaryBelowPreference.J("ThirdAppLuggageAuthManage");
            summaryBelowPreference.f186195v = false;
            summaryBelowPreference.R(R.string.jxq);
            summaryBelowPreference.O(R.string.jxp);
            h0Var.d(summaryBelowPreference, -1);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (preference == null) {
            return false;
        }
        String str = preference.f186190q;
        m2.j("MicroMsg.AppBrand.LuggagePrivacyManageUI", "onPreferenceTreeClick, key: " + str, null);
        if (o.b(str, "AppBrandPrivacyManage")) {
            AppBrandPrivacyManagePage.f84712e.a(this, AppBrandPrivacyPageContainerUI.class);
        } else {
            if (!o.b(str, "ThirdAppLuggageAuthManage")) {
                return false;
            }
            b5 b5Var = (b5) n0.c(b5.class);
            if (b5Var != null) {
                w0 w0Var = new w0();
                w0Var.f275952b = "wxb6d22f922f37b35a";
                w0Var.f275956d = 0;
                w0Var.f275960f = "/packages/settings/pages/third-app-auth/index.html";
                w0Var.f275967k = 1251;
                ((oc) b5Var).Ia(this, w0Var);
            }
        }
        return true;
    }
}
