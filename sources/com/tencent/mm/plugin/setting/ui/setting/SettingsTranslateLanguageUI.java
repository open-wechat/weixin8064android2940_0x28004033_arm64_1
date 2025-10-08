package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.plugin.account.ui.LanguagePreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceCategory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class SettingsTranslateLanguageUI extends MMPreference {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f151303o = 0;

    /* renamed from: e, reason: collision with root package name */
    public SettingsTranslateLanguageRequest f151304e = null;

    /* renamed from: f, reason: collision with root package name */
    public List f151305f;

    /* renamed from: g, reason: collision with root package name */
    public String f151306g;

    /* renamed from: h, reason: collision with root package name */
    public String f151307h;

    /* renamed from: i, reason: collision with root package name */
    public String f151308i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f151309m;

    /* renamed from: n, reason: collision with root package name */
    public lp3.g0 f151310n;

    public final void M6() {
        if (this.f151310n != null) {
            rg0.j1.d().d(this.f151310n);
            this.f151310n.f299105h = null;
        }
        this.f151310n = null;
    }

    public final void N6() {
        this.f151304e = null;
        try {
            Parcelable parcelableExtra = getIntent().getParcelableExtra("BundleKey_SettingsTranslateLanguageParams");
            if (parcelableExtra != null) {
                this.f151304e = (SettingsTranslateLanguageRequest) parcelableExtra;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsTranslateLanguageUI", e16, "initSettingsRequest", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String[] strArr;
        String[] stringArray;
        String strB;
        super.onCreate(bundle);
        N6();
        setMMTitle(R.string.lxy);
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageUI$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = SettingsTranslateLanguageUI.f151303o;
                SettingsTranslateLanguageUI settingsTranslateLanguageUI = this.f151311d;
                settingsTranslateLanguageUI.hideVKB();
                settingsTranslateLanguageUI.finish();
                return true;
            }
        });
        addTextOptionMenu(0, getString(R.string.lxx), new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageUI$$b
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                final com.tencent.mm.plugin.account.ui.t2 t2Var;
                int i16 = SettingsTranslateLanguageUI.f151303o;
                final SettingsTranslateLanguageUI settingsTranslateLanguageUI = this.f151312d;
                com.tencent.mm.ui.base.preference.r preferenceScreen = settingsTranslateLanguageUI.getPreferenceScreen();
                if (preferenceScreen == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsTranslateLanguageUI", "save translate language failed, preferenceScreen is null.", null);
                } else {
                    ArrayList arrayList = (ArrayList) ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).j();
                    if (arrayList.isEmpty()) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsTranslateLanguageUI", "save translate language failed, preferences is empty.", null);
                    } else {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Preference preference = (Preference) it.next();
                            if ((preference instanceof LanguagePreference) && (t2Var = ((LanguagePreference) preference).K) != null && t2Var.f69830d) {
                                break;
                            }
                        }
                    }
                }
                t2Var = null;
                if (t2Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsTranslateLanguageUI", "on save clicked, but selectedLanguageInfo is null.", null);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageUI$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i17 = SettingsTranslateLanguageUI.f151303o;
                        final SettingsTranslateLanguageUI settingsTranslateLanguageUI2 = settingsTranslateLanguageUI;
                        settingsTranslateLanguageUI2.getClass();
                        com.tencent.mm.modelbase.u0 u0Var = new com.tencent.mm.modelbase.u0() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageUI$$d
                            @Override // com.tencent.mm.modelbase.u0
                            public final void onSceneEnd(final int i18, final int i19, final String str, final com.tencent.mm.modelbase.n1 n1Var) {
                                int i26 = SettingsTranslateLanguageUI.f151303o;
                                final SettingsTranslateLanguageUI settingsTranslateLanguageUI3 = settingsTranslateLanguageUI2;
                                settingsTranslateLanguageUI3.getClass();
                                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsTranslateLanguageUI$$e
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i27 = SettingsTranslateLanguageUI.f151303o;
                                        SettingsTranslateLanguageUI settingsTranslateLanguageUI4 = settingsTranslateLanguageUI3;
                                        settingsTranslateLanguageUI4.getClass();
                                        com.tencent.mm.modelbase.n1 n1Var2 = n1Var;
                                        if (n1Var2 instanceof lp3.g0) {
                                            ((lp3.g0) n1Var2).f299105h = null;
                                            int i28 = i18;
                                            int i29 = i19;
                                            if (i28 == 0 && i29 == 0) {
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsTranslateLanguageUI", "onTranslateLanguageSynced, sync successful.", null);
                                            } else if (!com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsTranslateLanguageUI", "onTranslateLanguageSynced, sync failed, network not connected.", null);
                                            } else if (i28 == 1 || i28 == 2 || i28 == 7 || i28 == 8) {
                                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsTranslateLanguageUI", "onTranslateLanguageSynced, sync failed: network error, errType: " + i28 + ", errCode: " + i29 + ", errMsg: " + str, null);
                                            }
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsTranslateLanguageUI", "onTranslateLanguageSynced, lastTranslateLanguageCode: " + settingsTranslateLanguageUI4.f151307h + ", newTranslateLanguageCode: " + settingsTranslateLanguageUI4.f151308i, null);
                                            lp3.g0 g0Var = settingsTranslateLanguageUI4.f151310n;
                                            if (g0Var != null) {
                                                g0Var.f299105h = null;
                                                settingsTranslateLanguageUI4.f151310n = null;
                                            }
                                            com.tencent.mm.ui.widget.dialog.r3 r3Var = settingsTranslateLanguageUI4.f151309m;
                                            if (r3Var != null && r3Var.isShowing()) {
                                                settingsTranslateLanguageUI4.f151309m.dismiss();
                                            }
                                            com.tencent.mm.sdk.platformtools.k2.q(settingsTranslateLanguageUI4, settingsTranslateLanguageUI4.f151308i);
                                            ((h90.h1) ((i90.x0) bv4.n0.c(i90.x0.class))).Ca(settingsTranslateLanguageUI4.f151304e, new i90.d1(settingsTranslateLanguageUI4.f151307h, settingsTranslateLanguageUI4.f151308i));
                                        }
                                        settingsTranslateLanguageUI4.finish();
                                    }
                                });
                            }
                        };
                        if (settingsTranslateLanguageUI2.f151309m == null) {
                            settingsTranslateLanguageUI2.f151309m = tw4.e1.P(settingsTranslateLanguageUI2, null, settingsTranslateLanguageUI2.getString(R.string.ggc), true, false, null);
                        }
                        if (!settingsTranslateLanguageUI2.f151309m.isShowing()) {
                            settingsTranslateLanguageUI2.f151309m.show();
                        }
                        settingsTranslateLanguageUI2.f151307h = com.tencent.mm.sdk.platformtools.k2.p(settingsTranslateLanguageUI2);
                        String strD = t2Var.f69829c;
                        settingsTranslateLanguageUI2.f151308i = strD;
                        boolean zK = com.tencent.mm.sdk.platformtools.k2.k(strD);
                        if (com.tencent.mm.sdk.platformtools.k2.k(strD)) {
                            strD = com.tencent.mm.sdk.platformtools.k2.d();
                        }
                        if (settingsTranslateLanguageUI2.f151310n != null) {
                            settingsTranslateLanguageUI2.M6();
                        }
                        lp3.g0 g0Var = new lp3.g0(zK, strD);
                        settingsTranslateLanguageUI2.f151310n = g0Var;
                        g0Var.f299105h = u0Var;
                        if (rg0.j1.d().h(settingsTranslateLanguageUI2.f151310n, 0)) {
                            return;
                        }
                        settingsTranslateLanguageUI2.M6();
                    }
                });
                return true;
            }
        }, null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(0, false);
        if (this.f151306g == null) {
            this.f151306g = com.tencent.mm.sdk.platformtools.k2.p(this);
        }
        this.f151307h = com.tencent.mm.sdk.platformtools.k2.p(this);
        List list = this.f151305f;
        if (list == null) {
            this.f151305f = new ArrayList();
        } else {
            ((ArrayList) list).clear();
        }
        String str = this.f151307h;
        if (com.tencent.mm.sdk.platformtools.aa.c()) {
            strArr = com.tencent.mm.sdk.platformtools.j2.f182294b;
            stringArray = getResources().getStringArray(R.array.f34854w);
        } else {
            strArr = com.tencent.mm.sdk.platformtools.j2.f182293a;
            stringArray = getResources().getStringArray(R.array.f34853v);
        }
        if (strArr.length != stringArray.length) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsTranslateLanguageUI", "languageCodes not paired with languageNames, languageCodes: " + Arrays.toString(strArr) + ", languageNames: " + Arrays.toString(stringArray), null);
        } else {
            for (int i16 = 0; i16 < strArr.length; i16++) {
                String str2 = strArr[i16];
                String string = stringArray[i16];
                boolean zEquals = TextUtils.equals(str, str2);
                if (com.tencent.mm.sdk.platformtools.k2.k(str2)) {
                    string = getString(R.string.f46551bs1);
                    strB = com.tencent.mm.sdk.platformtools.k2.b(this, com.tencent.mm.sdk.platformtools.k2.d(), R.array.f34853v, null);
                } else {
                    strB = null;
                }
                com.tencent.mm.plugin.account.ui.t2 t2Var = new com.tencent.mm.plugin.account.ui.t2(string, "", str2, zEquals);
                t2Var.f69828b = strB;
                ((ArrayList) this.f151305f).add(t2Var);
            }
        }
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        if (preferenceScreen == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsTranslateLanguageUI", "reload preferences failed, preferenceScreen is null.", null);
            return;
        }
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) preferenceScreen;
        h0Var.t();
        List list2 = this.f151305f;
        if (list2 == null || ((ArrayList) list2).isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsTranslateLanguageUI", "no available translate language to display.", null);
            return;
        }
        Iterator it = ((ArrayList) this.f151305f).iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.account.ui.t2 t2Var2 = (com.tencent.mm.plugin.account.ui.t2) it.next();
            if (t2Var2 != null) {
                LanguagePreference languagePreference = new LanguagePreference(this, null);
                languagePreference.T(t2Var2);
                h0Var.d(languagePreference, -1);
            }
        }
        h0Var.d(new PreferenceCategory(this), -1);
        h0Var.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        M6();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        N6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        com.tencent.mm.plugin.account.ui.t2 t2Var;
        if (!(preference instanceof LanguagePreference) || (t2Var = ((LanguagePreference) preference).K) == null) {
            return false;
        }
        Iterator it = ((ArrayList) this.f151305f).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.account.ui.t2) it.next()).f69830d = false;
        }
        t2Var.f69830d = true;
        enableOptionMenu(0, !TextUtils.equals(this.f151306g, t2Var.f69829c));
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        if (preferenceScreen != null) {
            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).notifyDataSetChanged();
        }
        return true;
    }
}
