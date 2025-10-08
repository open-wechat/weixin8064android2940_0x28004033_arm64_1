package com.tencent.mm.plugin.appbrand.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.e27;
import wq4.f27;
import wq4.ra0;

/* loaded from: classes4.dex */
public class AppBrandVoIPDeviceListAuthorizeUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f84256e;

    /* renamed from: f, reason: collision with root package name */
    public String f84257f = "";

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f84258g;

    public final String M6(ra0 ra0Var) {
        String str = ra0Var.f408913e;
        if (str == null) {
            str = "";
        }
        String str2 = ra0Var.f408912d;
        return str + (str2 != null ? str2 : "");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50354d;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        this.f84257f = getIntent().getStringExtra("appid");
        ArrayList arrayList = rc1.b.f344143a;
        this.f84258g = rc1.b.f344143a;
        setBackBtn(new ub(this));
        if (getIntent() == null || com.tencent.mm.sdk.platformtools.x8.K0(getIntent().getStringExtra("key_title"))) {
            setMMTitle(R.string.f46033jr);
        } else {
            setMMTitle(getIntent().getStringExtra("key_title"));
        }
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f84256e = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).t();
        Iterator it = this.f84258g.iterator();
        while (it.hasNext()) {
            ra0 ra0Var = (ra0) it.next();
            CheckBoxPreference checkBoxPreference = new CheckBoxPreference(this);
            boolean z16 = false;
            checkBoxPreference.f186195v = false;
            checkBoxPreference.J(M6(ra0Var));
            checkBoxPreference.S(ra0Var.f408914f);
            if (ra0Var.f408915g == 1) {
                z16 = true;
            }
            checkBoxPreference.K = z16;
            ((com.tencent.mm.ui.base.preference.h0) this.f84256e).d(checkBoxPreference, -1);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f84256e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandVoIPDeviceListAuthorizeUI", "click key :%s", preference.f186190q);
        Iterator it = this.f84258g.iterator();
        while (it.hasNext()) {
            ra0 ra0Var = (ra0) it.next();
            if (M6(ra0Var).equals(preference.f186190q)) {
                ra0Var.f408915g = ((CheckBoxPreference) preference).V() ? 1 : 0;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = new e27();
                lVar.f66575b = new f27();
                lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp_modvoipdeviceauth";
                lVar.f66577d = 2522;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                e27 e27Var = new e27();
                e27Var.f397867d = this.f84257f;
                String str = ra0Var.f408912d;
                e27Var.f397868e = str;
                String str2 = ra0Var.f408913e;
                e27Var.f397869f = str2;
                int i16 = ra0Var.f408915g;
                e27Var.f397870g = i16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandVoIPDeviceListAuthorizeUI", "modifyAuthVoipDevice model_id:%s, name:%s, sn:%s, status:%d", str, ra0Var.f408914f, str2, Integer.valueOf(i16));
                lVar.f66574a = e27Var;
                com.tencent.mm.modelbase.c3.e(lVar.a(), new vb(this), true, this);
                return true;
            }
        }
        return false;
    }
}
