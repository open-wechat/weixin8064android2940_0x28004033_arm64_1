package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.backgroundrunning.preference.AppBrandAuthPreference;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes10.dex */
public class AppBrandAuthorizeDetailUI extends MMPreference {

    /* renamed from: s */
    public static final int[] f84063s = {0, 1, 2};

    /* renamed from: e */
    public int f84064e;

    /* renamed from: g */
    public com.tencent.mm.ui.base.preference.r f84066g;

    /* renamed from: h */
    public Preference f84067h;

    /* renamed from: i */
    public AppBrandAuthPreference f84068i;

    /* renamed from: m */
    public AppBrandAuthPreference f84069m;

    /* renamed from: n */
    public AppBrandAuthPreference f84070n;

    /* renamed from: o */
    public boolean f84071o;

    /* renamed from: p */
    public ru0.e f84072p;

    /* renamed from: f */
    public boolean f84065f = false;

    /* renamed from: q */
    public String f84073q = "";

    /* renamed from: r */
    public final ru0.c f84074r = new j(this);

    public final void M6() {
        if (!this.f84071o || this.f84067h == null) {
            return;
        }
        this.f84067h.S(((this.f84064e == 0) || com.tencent.mm.sdk.platformtools.x8.K0(this.f84073q)) ? getIntent().getStringExtra("key_desc") : String.format(getIntent().getStringExtra("key_desc_oversea"), this.f84073q));
        ((com.tencent.mm.ui.base.preference.h0) this.f84066g).notifyDataSetChanged();
    }

    public final void N6() {
        if (!this.f84065f) {
            setResult(0, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeDetailUI", "setResData, has changed, state:%s", Integer.valueOf(this.f84064e));
        Intent intent = new Intent();
        intent.putExtra("key_result_state", this.f84064e);
        setResult(-1, intent);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.d;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        N6();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int[] intArrayExtra;
        fixStatusbar(true);
        super.onCreate(bundle);
        boolean booleanExtra = getIntent().getBooleanExtra("key_desc_oversea_for_location", false);
        this.f84071o = booleanExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeDetailUI", "initLocationForOverseaUser isOverseaUserForLocation:%b", Boolean.valueOf(booleanExtra));
        if (this.f84071o) {
            this.f84073q = com.tencent.mm.sdk.platformtools.r4.H("MicroMsg.AppBrandAuthorizeDetailUI").getString("KEY_ADDRESS", "");
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            ru0.p pVarD = ru0.p.d();
            this.f84072p = pVarD;
            pVarD.j(this.f84074r, true, false, false);
        }
        setBackBtn(new h(this));
        if (getIntent() == null || com.tencent.mm.sdk.platformtools.x8.K0(getIntent().getStringExtra("key_title"))) {
            setMMTitle(R.string.jr);
        } else {
            setMMTitle(getIntent().getStringExtra("key_title"));
        }
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f84066g = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).t();
        String str = null;
        String stringExtra = getIntent() != null ? getIntent().getStringExtra("key_override_authorize_usage_desc") : null;
        if (!TextUtils.isEmpty(stringExtra)) {
            str = stringExtra;
        } else if (getIntent() != null && !com.tencent.mm.sdk.platformtools.x8.K0(getIntent().getStringExtra("key_desc"))) {
            stringExtra = getIntent().getStringExtra("key_desc");
            if (getIntent().getBooleanExtra("key_has_prefix", true)) {
                stringExtra = String.format(getString(R.string.jv), stringExtra);
            }
            str = stringExtra;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            Preference preference = new Preference(this);
            this.f84067h = preference;
            preference.S(str);
            Preference preference2 = this.f84067h;
            preference2.G = R.layout.g0;
            ((com.tencent.mm.ui.base.preference.h0) this.f84066g).d(preference2, -1);
        }
        com.tencent.mm.plugin.appbrand.utils.i4 i4Var = new com.tencent.mm.plugin.appbrand.utils.i4(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeDetailUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = AppBrandAuthorizeDetailUI.f84063s;
                AppBrandAuthorizeDetailUI appBrandAuthorizeDetailUI = this.f84075d;
                appBrandAuthorizeDetailUI.getClass();
                AppBrandAuthPreference appBrandAuthPreference = new AppBrandAuthPreference(appBrandAuthorizeDetailUI, null);
                appBrandAuthorizeDetailUI.f84068i = appBrandAuthPreference;
                appBrandAuthPreference.J(LiteAppCenter.FRAMEWORK_TYPE_NONE);
                AppBrandAuthPreference appBrandAuthPreference2 = appBrandAuthorizeDetailUI.f84068i;
                appBrandAuthPreference2.L = appBrandAuthPreference2.f186180d.getString(R.string.jo);
                ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeDetailUI.f84066g).d(appBrandAuthorizeDetailUI.f84068i, -1);
            }
        });
        com.tencent.mm.plugin.appbrand.utils.i4 i4Var2 = new com.tencent.mm.plugin.appbrand.utils.i4(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeDetailUI$$b
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = AppBrandAuthorizeDetailUI.f84063s;
                AppBrandAuthorizeDetailUI appBrandAuthorizeDetailUI = this.f84076d;
                appBrandAuthorizeDetailUI.getClass();
                AppBrandAuthPreference appBrandAuthPreference = new AppBrandAuthPreference(appBrandAuthorizeDetailUI, null);
                appBrandAuthorizeDetailUI.f84069m = appBrandAuthPreference;
                appBrandAuthPreference.J("foreground");
                AppBrandAuthPreference appBrandAuthPreference2 = appBrandAuthorizeDetailUI.f84069m;
                appBrandAuthPreference2.L = appBrandAuthPreference2.f186180d.getString(R.string.jn);
                ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeDetailUI.f84066g).d(appBrandAuthorizeDetailUI.f84069m, -1);
            }
        });
        com.tencent.mm.plugin.appbrand.utils.i4 i4Var3 = new com.tencent.mm.plugin.appbrand.utils.i4(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeDetailUI$$c
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = AppBrandAuthorizeDetailUI.f84063s;
                AppBrandAuthorizeDetailUI appBrandAuthorizeDetailUI = this.f84077d;
                if (appBrandAuthorizeDetailUI.getIntent() != null ? appBrandAuthorizeDetailUI.getIntent().getBooleanExtra("key_three_state", false) : false) {
                    AppBrandAuthPreference appBrandAuthPreference = new AppBrandAuthPreference(appBrandAuthorizeDetailUI, null);
                    appBrandAuthorizeDetailUI.f84070n = appBrandAuthPreference;
                    appBrandAuthPreference.J("both");
                    String stringExtra2 = appBrandAuthorizeDetailUI.getIntent() != null ? appBrandAuthorizeDetailUI.getIntent().getStringExtra("key_override_authorize_both_desc") : null;
                    if (TextUtils.isEmpty(stringExtra2)) {
                        AppBrandAuthPreference appBrandAuthPreference2 = appBrandAuthorizeDetailUI.f84070n;
                        appBrandAuthPreference2.L = appBrandAuthPreference2.f186180d.getString(R.string.jm);
                    } else {
                        appBrandAuthorizeDetailUI.f84070n.L = stringExtra2;
                    }
                    ((com.tencent.mm.ui.base.preference.h0) appBrandAuthorizeDetailUI.f84066g).d(appBrandAuthorizeDetailUI.f84070n, -1);
                }
            }
        });
        com.tencent.mm.plugin.appbrand.utils.i4[] i4VarArr = {i4Var, i4Var2, i4Var3};
        Intent intent = getIntent();
        int[] iArr = f84063s;
        if (intent != null && (intArrayExtra = getIntent().getIntArrayExtra("key_override_authorize_option_order")) != null) {
            iArr = intArrayExtra;
        }
        for (int i16 : iArr) {
            if (i16 == 0) {
                i4Var.run();
            } else if (i16 == 1) {
                i4Var2.run();
            } else if (i16 == 2) {
                i4Var3.run();
            }
        }
        for (int i17 = 0; i17 < 3; i17++) {
            com.tencent.mm.plugin.appbrand.utils.i4 i4Var4 = i4VarArr[i17];
            if (!i4Var4.f85234e) {
                i4Var4.run();
            }
        }
        if (getIntent() != null && getIntent().hasExtra("key_state")) {
            this.f84064e = getIntent().getIntExtra("key_state", 0);
        }
        int i18 = this.f84064e;
        if (i18 == 1) {
            this.f84069m.T(true);
        } else if (i18 != 2) {
            this.f84068i.T(true);
        } else {
            AppBrandAuthPreference appBrandAuthPreference = this.f84070n;
            if (appBrandAuthPreference != null) {
                appBrandAuthPreference.T(true);
            }
        }
        M6();
        ((com.tencent.mm.ui.base.preference.h0) this.f84066g).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeDetailUI", "onPreferenceTreeClick, key:%s", preference.f186190q);
        if (preference instanceof AppBrandAuthPreference) {
            this.f84065f = true;
            if (preference.f186190q.equalsIgnoreCase("both")) {
                this.f84064e = 2;
                this.f84068i.T(false);
                this.f84069m.T(false);
                AppBrandAuthPreference appBrandAuthPreference = this.f84070n;
                if (appBrandAuthPreference != null) {
                    appBrandAuthPreference.T(true);
                }
            } else if (preference.f186190q.equalsIgnoreCase("foreground")) {
                this.f84064e = 1;
                this.f84069m.T(true);
                this.f84068i.T(false);
                AppBrandAuthPreference appBrandAuthPreference2 = this.f84070n;
                if (appBrandAuthPreference2 != null) {
                    appBrandAuthPreference2.T(false);
                }
            } else {
                this.f84064e = 0;
                this.f84068i.T(true);
                this.f84069m.T(false);
                AppBrandAuthPreference appBrandAuthPreference3 = this.f84070n;
                if (appBrandAuthPreference3 != null) {
                    appBrandAuthPreference3.T(false);
                }
            }
            M6();
            ((com.tencent.mm.ui.base.preference.h0) this.f84066g).notifyDataSetChanged();
        }
        return false;
    }
}
