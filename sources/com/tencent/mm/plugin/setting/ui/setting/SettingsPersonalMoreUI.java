package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class SettingsPersonalMoreUI extends MMPreference implements ht4.x0 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f151198e;

    /* renamed from: f, reason: collision with root package name */
    public int f151199f = -1;

    public final void M6() {
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151198e).h("settings_signature");
        String string = (String) rg0.j1.u().d().l(12291, null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (string == null) {
            string = "";
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        if (string.length() <= 0) {
            string = getString(R.string.iy8);
        }
        ((w90.e) xVar).getClass();
        preferenceH.P(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != rg0.j1.u().d() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SettingsPersonalMoreUI", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
        } else if (12291 == iO1) {
            M6();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50466cf;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iwe);
        this.f151198e = getPreferenceScreen();
        setBackBtn(new ck(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if (str.equals("settings_district")) {
            ((com.tencent.mm.app.p7) hp3.g.b()).t(new Intent(), getContext());
            return true;
        }
        if (str.equals("settings_signature")) {
            Intent intent = new Intent(this, (Class<?>) EditSignatureUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalMoreUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalMoreUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (str.equals("settings_linkedin")) {
            Intent intent2 = new Intent(this, (Class<?>) BindLinkedInUI.class);
            intent2.putExtra("oversea_entry", true);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalMoreUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalMoreUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (!str.equals("settings_sex")) {
            return false;
        }
        Intent intent3 = new Intent(this, (Class<?>) SelectSexUI.class);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent3);
        Collections.reverse(arrayList3);
        ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalMoreUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList3.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalMoreUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f151199f = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(12290, null), 0);
        Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) this.f151198e).h("settings_sex");
        int i16 = this.f151199f;
        if (i16 == 1) {
            preferenceH.P(getString(R.string.j1n));
        } else if (i16 == 2) {
            preferenceH.P(getString(R.string.j1m));
        }
        nt0.na naVarA = nt0.na.a();
        String strD = naVarA.d();
        if (strD == null) {
            strD = "";
        }
        String strC = naVarA.c();
        String str = strC != null ? strC : "";
        ((com.tencent.mm.ui.base.preference.h0) this.f151198e).h("settings_district").P(((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).ma(strD) + " " + str);
        M6();
        boolean z16 = (nt0.w1.o() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0;
        String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("LinkedinPluginClose");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.K0(strD2) || com.tencent.mm.sdk.platformtools.x8.O(strD2, 0) == 0;
        boolean z18 = !com.tencent.mm.sdk.platformtools.x8.K0((String) rg0.j1.u().d().l(286721, null));
        if (!z16 || !z17 || !z18) {
            ((com.tencent.mm.ui.base.preference.h0) this.f151198e).m("settings_linkedin", true);
            return;
        }
        Preference preferenceH2 = ((com.tencent.mm.ui.base.preference.h0) this.f151198e).h("settings_linkedin");
        if ((nt0.w1.q() & 4194304) == 0) {
            preferenceH2.P(getString(R.string.iru));
        } else {
            preferenceH2.P(getString(R.string.irv));
        }
    }
}
