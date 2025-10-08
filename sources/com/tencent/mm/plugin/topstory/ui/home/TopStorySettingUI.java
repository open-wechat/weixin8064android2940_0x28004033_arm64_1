package com.tencent.mm.plugin.topstory.ui.home;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import tq4.lf;

/* loaded from: classes9.dex */
public class TopStorySettingUI extends MMPreference {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f164909q = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f164910e;

    /* renamed from: f, reason: collision with root package name */
    public IconPreference f164911f;

    /* renamed from: g, reason: collision with root package name */
    public IconPreference f164912g;

    /* renamed from: h, reason: collision with root package name */
    public CheckBoxPreference f164913h;

    /* renamed from: i, reason: collision with root package name */
    public int f164914i = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f164915m = -1;

    /* renamed from: n, reason: collision with root package name */
    public boolean f164916n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f164917o = true;

    /* renamed from: p, reason: collision with root package name */
    public final xa0.g0 f164918p = (xa0.g0) bv4.n0.c(xa0.g0.class);

    public final boolean M6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "goDetailSettingUI, type:%s", Integer.valueOf(i16));
        if (i16 != 1 && i16 != 2) {
            return false;
        }
        Intent intent = new Intent();
        if (i16 == 1) {
            String strC1 = x8.c1(j94.c.b().f278691e, ",");
            intent.putExtra("k_topstory_type", 1);
            intent.putExtra("k_topstory_user_list", strC1);
            intent.setClassName(this, "com.tencent.mm.ui.contact.privacy.TopStorySettingVisibilityDetailUI");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStorySettingUI", "goDetailPrivacySettingUI", "(I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/topstory/ui/home/TopStorySettingUI", "goDetailPrivacySettingUI", "(I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            String strC12 = x8.c1(j94.c.b().f278690d, ",");
            intent.putExtra("k_topstory_type", 2);
            intent.putExtra("k_topstory_user_list", strC12);
            intent.setClassName(this, "com.tencent.mm.ui.contact.privacy.TopStorySettingVisibilityDetailUI");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStorySettingUI", "goDetailPrivacySettingUI", "(I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/topstory/ui/home/TopStorySettingUI", "goDetailPrivacySettingUI", "(I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return true;
    }

    public final boolean N6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "goDetailSettingUI, type:%s", Integer.valueOf(i16));
        if (i16 != 1 && i16 != 2) {
            return false;
        }
        Intent intent = new Intent();
        if (i16 == 1) {
            String strC1 = x8.c1(j94.c.b().f278691e, ",");
            intent.putExtra("k_topstory_type", 1);
            intent.putExtra("k_topstory_user_list", strC1);
            com.tencent.mm.plugin.websearch.o1.h(this, ".ui.home.TopStorySettingVisibilityDetailUI", intent);
        } else {
            String strC12 = x8.c1(j94.c.b().f278690d, ",");
            intent.putExtra("k_topstory_type", 2);
            intent.putExtra("k_topstory_user_list", strC12);
            com.tencent.mm.plugin.websearch.o1.h(this, ".ui.home.TopStorySettingVisibilityDetailUI", intent);
        }
        return true;
    }

    public final void O6() {
        this.f164915m = j94.c.b().f278690d.size();
        this.f164914i = j94.c.b().f278691e.size();
    }

    public final void P6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "updateSummary %s, %s", Integer.valueOf(this.f164914i), Integer.valueOf(this.f164915m));
        if (this.f164914i <= 0) {
            this.f164911f.P("");
        } else {
            this.f164911f.P("" + this.f164914i);
        }
        if (this.f164915m <= 0) {
            this.f164912g.P("");
        } else {
            this.f164912g.P("" + this.f164915m);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f164910e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return ((wa0.h0) this.f164918p).da() ? R.xml.f50483dj : R.xml.f50482ct;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("setting_mode");
        if (stringExtra == null) {
            stringExtra = "normal";
        }
        boolean zEquals = "heartLike".equals(stringExtra);
        xa0.f0 f0Var = xa0.f0.Medium;
        if (zEquals) {
            setMMTitle(((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).aa(this, getString(R.string.oal), "#", getResources().getDimensionPixelSize(R.dimen.f36376b), f0Var, getColor(R.color.a0c)));
        } else {
            setMMTitle(getString(R.string.k0w));
        }
        setBackBtn(new f1(this));
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f164910e = preferenceScreen;
        this.f164911f = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("unlike");
        this.f164912g = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f164910e).h("black");
        if (((wa0.h0) this.f164918p).da()) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36392r);
            int color = getColor(R.color.a0c);
            this.f164911f.S(((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).aa(this, this.f164911f.f186184h.toString(), "#", dimensionPixelSize, f0Var, color));
            this.f164912g.S(((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).aa(this, this.f164912g.f186184h.toString(), "#", dimensionPixelSize, f0Var, color));
        }
        this.f164916n = getIntent().getBooleanExtra("intent_status_from_privacy_to_tophistory_setting", false);
        j94.c cVarB = j94.c.b();
        cVarB.e(cVarB.f278692f, 0);
        j94.c cVarB2 = j94.c.b();
        cVarB2.f(cVarB2.f278693g, 0);
        O6();
        P6();
        j94.c.b().f278698o = new g1(this);
        j94.c.b().f278699p = new h1(this);
        if (this.f164916n) {
            ((com.tencent.mm.ui.base.preference.h0) this.f164910e).m("feedback", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f164910e).m("not_be_seen_desc", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f164910e).m("unlike_desc", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f164910e).m("unlike_empty", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f164910e).m("black_empty", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f164910e).m("settings_top_story_setting_recommend", true);
        }
        if ("heartLike".equals(stringExtra)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f164910e).m("feedback", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f164910e).m("settings_top_story_setting_recommend", true);
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f164910e).h("settings_top_story_setting_recommend");
        this.f164913h = checkBoxPreference;
        if (this.f164916n || checkBoxPreference == null) {
            return;
        }
        this.f164913h.Z(r4.H(a3.e()).getBoolean("TopStorySettingUI_settings_top_story_recommend", true));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "onCreate, KEY_TOP_STORY_RECOMMEND = " + this.f164913h.V(), null);
        this.f164917o = this.f164913h.V();
        g94.u uVar = new g94.u(this, new i1(this));
        synchronized (g94.w.class) {
            g94.e eVar = new g94.e(this, 0, uVar);
            eVar.f236872g = true;
            eVar.a();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j94.c.b().f278699p = null;
        j94.c.b().f278698o = null;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if ("unlike".equals(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17080, 1, 2, "" + this.f164914i);
            return this.f164916n ? M6(1) : N6(1);
        }
        if ("black".equals(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17080, 2, 2, "" + this.f164915m);
            return this.f164916n ? M6(2) : N6(2);
        }
        if ("settings_top_story_setting_recommend".equals(str)) {
            boolean z16 = !((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_top_story_setting_recommend")).V();
            this.f164917o = z16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "onPreferenceTreeClick, lastRecommendSwithIsChecked = %s, isCheck = %s", Boolean.valueOf(z16), Boolean.valueOf(!this.f164917o));
            CheckBoxPreference checkBoxPreference = this.f164913h;
            if (checkBoxPreference == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "doRecommandStateAction, checkBoxRcmPreference checkBoxRcmPreference, lastRecommendSwithIsChecked = " + this.f164917o, null);
            } else {
                int i16 = checkBoxPreference.V() ? 2 : 1;
                g94.u uVar = new g94.u(this, new e1(this));
                synchronized (g94.w.class) {
                    g94.e eVar = new g94.e(this, i16, uVar);
                    eVar.f236872g = true;
                    eVar.a();
                }
            }
        } else if ("feedback".equals(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17080, 18, 2, "0");
            StringBuilder sb6 = new StringBuilder("https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=feedback/index");
            try {
                sb6.append("&deviceName=");
                sb6.append(eo.r0.b(lf.f366623d, rv.f32703b));
            } catch (Exception unused) {
            }
            sb6.append("&imei=");
            try {
                sb6.append("&deviceBrand=");
                sb6.append(eo.r0.b(Build.BRAND, rv.f32703b));
            } catch (Exception unused2) {
            }
            try {
                sb6.append("&deviceModel=");
                sb6.append(eo.r0.b(vn.w0.m(), rv.f32703b));
            } catch (Exception unused3) {
            }
            sb6.append("&from=settingPage&uin=");
            sb6.append(rg0.j1.b().j());
            sb6.append("&version=");
            sb6.append(lf.f366626g);
            sb6.append("&rev=");
            sb6.append(String.valueOf(com.tencent.mm.sdk.platformtools.z.f182620e).trim());
            try {
                sb6.append("&lang=");
                sb6.append(eo.r0.b(com.tencent.mm.sdk.platformtools.k2.d(), rv.f32703b));
            } catch (Exception unused4) {
            }
            try {
                sb6.append("&ostype=");
                sb6.append(eo.r0.b(vn.q.f384896e, rv.f32703b));
            } catch (Exception unused5) {
            }
            sb6.append("&scene=32&timeZone=");
            sb6.append(x8.j0());
            sb6.append("&templateVersion=");
            sb6.append(com.tencent.mm.plugin.websearch.o1.a(1));
            sb6.append("#/list/4155");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "url is:" + sb6.toString(), null);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", sb6.toString());
            intent.putExtra("convertActivityFromTranslucent", false);
            intent.putExtra("customize_status_bar_color", 0);
            intent.putExtra("status_bar_style", (String) null);
            intent.putExtra("prePublishId", "wes##2##1");
            intent.putExtra("KPublisherId", "wes##2##1");
            intent.putExtra("preChatTYPE", 10);
            oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            return true;
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        O6();
        P6();
    }
}
