package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.model.UserAuthItemParcelable;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SettingsModifyUserAuthUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.h0 f151165e;

    /* renamed from: f, reason: collision with root package name */
    public String f151166f;

    /* renamed from: g, reason: collision with root package name */
    public int f151167g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f151168h;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151165e = (com.tencent.mm.ui.base.preference.h0) getPreferenceScreen();
        ArrayList<UserAuthItemParcelable> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("app_auth_items");
        this.f151166f = getIntent().getStringExtra(ConstantsKinda.INTENT_LITEAPP_APPID);
        this.f151167g = getIntent().getIntExtra("modify_scene", 1);
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            for (UserAuthItemParcelable userAuthItemParcelable : parcelableArrayListExtra) {
                CheckBoxPreference checkBoxPreference = new CheckBoxPreference(this);
                checkBoxPreference.S(userAuthItemParcelable.f150687e);
                if (userAuthItemParcelable.f150686d.equals("snsapi_friend")) {
                    checkBoxPreference.O(R.string.ipc);
                }
                checkBoxPreference.J(userAuthItemParcelable.f150686d);
                checkBoxPreference.K = userAuthItemParcelable.f150688f == 1;
                checkBoxPreference.f186195v = false;
                this.f151165e.d(checkBoxPreference, -1);
            }
        }
        setMMTitle(getIntent().getStringExtra("app_name"));
        setBackBtn(new bi(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.d().s(1144, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        lp3.d0 d0Var = new lp3.d0(this.f151166f, preference.f186190q, ((CheckBoxPreference) preference).V() ? 1 : 2, this.f151167g);
        rg0.j1.d().g(d0Var);
        this.f151168h = tw4.e1.P(this, "", getString(R.string.f46524yb), false, true, new ci(this, d0Var));
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.d().a(1144, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyUserAuthUI", "errCode %d, errMsg %s", Integer.valueOf(i17), str);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f151168h;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.S(this, str);
            return;
        }
        lp3.d0 d0Var = (lp3.d0) n1Var;
        String str2 = d0Var.f299087f;
        int i18 = d0Var.f299088g;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        ((CheckBoxPreference) this.f151165e.h(str2)).W(i18 == 1);
    }
}
