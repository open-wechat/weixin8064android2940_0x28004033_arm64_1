package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.ChoicePreference;
import com.tencent.mm.ui.base.preference.KeyValuePreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import nt0.na;
import vr.v1;

/* loaded from: classes9.dex */
public class NearbyPersonalInfoUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f143281e;

    /* renamed from: f, reason: collision with root package name */
    public int f143282f = -1;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50423b6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.h77);
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f143281e = preferenceScreen;
        ((KeyValuePreference) ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("settings_signature")).N = false;
        setBackBtn(new s0(this));
        addTextOptionMenu(0, getString(R.string.f46473ww), new t0(this));
        ((ChoicePreference) ((com.tencent.mm.ui.base.preference.h0) this.f143281e).h("settings_sex")).R = new u0(this);
        int iJ1 = x8.j1((Integer) rg0.j1.u().d().l(12290, null), 0);
        ChoicePreference choicePreference = (ChoicePreference) ((com.tencent.mm.ui.base.preference.h0) this.f143281e).h("settings_sex");
        choicePreference.S(Html.fromHtml(getString(R.string.f48867iy4) + "<font color='red'>*</font>"));
        if (iJ1 == 1) {
            choicePreference.T("male");
        } else if (iJ1 != 2) {
            choicePreference.T(Platform.UNKNOWN);
        } else {
            choicePreference.T("female");
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if ("settings_district".equals(str)) {
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.t(null, this);
            return true;
        }
        if (!"settings_signature".equals(str)) {
            return false;
        }
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.getClass();
        oq4.l.j(this, "setting", ".ui.setting.EditSignatureUI", new Intent(), null);
        overridePendingTransition(R.anim.f34704df, R.anim.f34703de);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        na naVarA = na.a();
        String strD = naVarA.d();
        String strC = naVarA.c();
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f143281e).h("settings_district");
        preferenceH.P(((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).ma(strD) + " " + strC);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(getString(R.string.iqg));
        sb6.append("<font color='red'>*</font>");
        preferenceH.S(Html.fromHtml(sb6.toString()));
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) this.f143281e).h("settings_signature");
        String string = (String) rg0.j1.u().d().l(12291, null);
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        if (string.length() <= 0) {
            string = getString(R.string.iy8);
        }
        ((w90.e) xVar).getClass();
        preferenceH2.P(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
        super.onResume();
    }
}
