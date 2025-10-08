package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class SettingsManageFindOtherServiceUI extends SettingsManageFindMoreUI {

    /* renamed from: w */
    public static final /* synthetic */ int f151120w = 0;

    /* renamed from: s */
    public final HashMap f151121s = new HashMap();

    /* renamed from: t */
    public View f151122t;

    /* renamed from: u */
    public Button f151123u;

    /* renamed from: v */
    public TextView f151124v;

    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M6() {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindOtherServiceUI.M6():void");
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI
    public void P6() {
        CheckBoxPreference checkBoxPreference;
        super.P6();
        HashMap map = this.f151106g;
        if (map.containsKey(8)) {
            this.f151121s.put(8, (Integer) map.get(8));
        }
        if (this.f151109m && ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).q("settings_miniprogram_switch") && (checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_miniprogram_switch")) != null) {
            if (this.f151112p) {
                checkBoxPreference.W(true);
                map.put(11, 1);
            } else {
                checkBoxPreference.W(false);
                map.put(11, 0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI
    public void Q6() {
        CheckBoxPreference checkBoxPreference;
        super.Q6();
        HashMap map = this.f151106g;
        if (map.containsKey(11)) {
            this.f151121s.put(11, (Integer) map.get(11));
        }
        if (this.f151109m && ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).q("settings_finder_switch") && (checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_finder_switch")) != null) {
            if (this.f151112p) {
                checkBoxPreference.W(true);
                map.put(11, 1);
            } else {
                checkBoxPreference.W(false);
                map.put(11, 0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI
    public void R6() {
        CheckBoxPreference checkBoxPreference;
        super.R6();
        HashMap map = this.f151106g;
        if (map.containsKey(10)) {
            this.f151121s.put(10, (Integer) map.get(10));
        }
        if (this.f151109m && ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).q("settings_look_switch") && (checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_look_switch")) != null) {
            if (this.f151112p) {
                checkBoxPreference.W(true);
                map.put(10, 1);
            } else {
                checkBoxPreference.W(false);
                map.put(10, 0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI
    public void S6() {
        CheckBoxPreference checkBoxPreference;
        super.S6();
        HashMap map = this.f151106g;
        if (map.containsKey(3)) {
            this.f151121s.put(3, (Integer) map.get(3));
        }
        if (this.f151109m && ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).q("settings_search_switch") && (checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_search_switch")) != null) {
            if (this.f151112p) {
                checkBoxPreference.W(true);
                map.put(3, 1);
            } else {
                checkBoxPreference.W(false);
                map.put(3, 0);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ckm;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI, com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.c6;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new uf(this), R.raw.actionbar_icon_close_black);
        View viewFindViewById = findViewById(R.id.jlw);
        this.f151122t = viewFindViewById;
        viewFindViewById.setBackgroundColor(getResources().getColor(R.color.aay));
        this.f151123u = (Button) findViewById(R.id.g68);
        this.f151124v = (TextView) findViewById(R.id.ktd);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        ArrayList arrayList = new ArrayList();
        if ("zh_CN".equals(com.tencent.mm.sdk.platformtools.k2.f(this))) {
            arrayList.add("https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fxz) + "/cgi-bin/micromsg-bin/oshelpcenter?opcode=2&lang=zh_CN&plat=android&pid=1002060&id=180514qe7zqb180514ea6rff&Channel=helpcenter");
        } else {
            arrayList.add("https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fxz) + "/cgi-bin/micromsg-bin/oshelpcenter?opcode=2&lang=en&plat=android&pid=1003432&id=180323j2ynmi180323afvrzj&Channel=helpcenter");
        }
        String string = this.f151124v.getText().toString();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(getString(R.string.io7));
        ((w90.e) xVar).vb(this, arrayList, string, arrayList2, this.f151124v);
        this.f151123u.setOnClickListener(new zf(this));
        Q6();
        R6();
        S6();
        P6();
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
        setActionbarColor(getContext().getResources().getColor(R.color.aay));
        hideActionbarLine();
        setMMTitle("");
        this.mController.H0(getResources().getColor(R.color.aay));
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.SettingsManageFindMoreUI, com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        int i16;
        if (!(preference instanceof CheckBoxPreference)) {
            return true;
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) preference;
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageFindMoreUI", "click pref key %s", str);
        if (str.equals("settings_search_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoverySearch.k(this, null)) {
                return true;
            }
            X6(checkBoxPreference, checkBoxPreference.V(), true);
            i16 = 3;
        } else if (str.equals("settings_look_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryLooks.k(this, null)) {
                return true;
            }
            i16 = 10;
        } else if (str.equals("settings_finder_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryChannels.k(this, null)) {
                return true;
            }
            i16 = 11;
        } else if (str.equals("settings_miniprogram_switch")) {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryAppbrand.k(this, null)) {
                return true;
            }
            i16 = 8;
        } else if (!str.equals("settings_game_switch")) {
            i16 = -1;
        } else {
            if (!com.tencent.mm.sdk.platformtools.i9.MeSetDiscoveryGame.k(this, null)) {
                return true;
            }
            i16 = 7;
        }
        boolean zV = checkBoxPreference.V();
        if (i16 >= 0) {
            this.f151107h.put(Integer.valueOf(i16), Integer.valueOf(zV ? 1 : 0));
        }
        return true;
    }
}
