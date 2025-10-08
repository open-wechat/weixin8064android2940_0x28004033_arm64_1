package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.LanguagePreference;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceCategory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class SettingsLanguageUI extends MMReportPreference {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f151091f;

    /* renamed from: g, reason: collision with root package name */
    public List f151092g;

    /* renamed from: h, reason: collision with root package name */
    public String f151093h;

    /* renamed from: i, reason: collision with root package name */
    public String f151094i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f151095m = false;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.irr);
        setBackBtn(new se(this));
        addTextOptionMenu(0, getString(R.string.irq), new te(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(0, false);
        this.f151095m = getIntent().getBooleanExtra("not_auth_setting", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f151091f).t();
        if (this.f151093h == null) {
            this.f151093h = com.tencent.mm.sdk.platformtools.k2.o(getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 4), this);
        }
        String str = this.f151093h;
        ft4.f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(new tp3.y("select_view_language", str));
        }
        String[] stringArray = com.tencent.mm.sdk.platformtools.aa.c() ? getResources().getStringArray(R.array.f34854w) : getResources().getStringArray(R.array.f34853v);
        this.f151094i = com.tencent.mm.sdk.platformtools.k2.o(getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 4), this);
        this.f151092g = new ArrayList();
        String[] strArr = com.tencent.mm.sdk.platformtools.j2.f182293a;
        if (com.tencent.mm.sdk.platformtools.aa.c()) {
            strArr = com.tencent.mm.sdk.platformtools.j2.f182294b;
        }
        for (int i16 = 0; i16 < strArr.length; i16++) {
            String str2 = strArr[i16];
            ((ArrayList) this.f151092g).add(new com.tencent.mm.plugin.account.ui.t2(stringArray[i16], "", str2, this.f151094i.equalsIgnoreCase(str2)));
        }
        Iterator it = ((ArrayList) this.f151092g).iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.account.ui.t2 t2Var = (com.tencent.mm.plugin.account.ui.t2) it.next();
            LanguagePreference languagePreference = new LanguagePreference(this, null);
            languagePreference.T(t2Var);
            ((com.tencent.mm.ui.base.preference.h0) this.f151091f).d(languagePreference, -1);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f151091f).d(new PreferenceCategory(this), -1);
        ((com.tencent.mm.ui.base.preference.h0) this.f151091f).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151091f = getPreferenceScreen();
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        com.tencent.mm.plugin.account.ui.t2 t2Var;
        if (!(preference instanceof LanguagePreference) || (t2Var = ((LanguagePreference) preference).K) == null) {
            return false;
        }
        String str = t2Var.f69827a;
        String str2 = t2Var.f69829c;
        com.tencent.mm.sdk.platformtools.m2.j(MMPreference.TAG, "LanguageName:%s IsoCode:%s", str, str2);
        this.f151094i = str2;
        Iterator it = ((ArrayList) this.f151092g).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.account.ui.t2) it.next()).f69830d = false;
        }
        t2Var.f69830d = true;
        enableOptionMenu(0, !TextUtils.equals(this.f151093h, this.f151094i));
        ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        return true;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(op3.n.class);
    }
}
