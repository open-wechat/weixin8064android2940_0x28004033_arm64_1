package com.tencent.mm.plugin.setting.ui.setting;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.HashMap;
import java.util.Map;
import wq4.pw2;

/* loaded from: classes7.dex */
public class SettingsAddMeUI extends MMReportPreference {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150911f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f150912g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public int f150913h;

    /* renamed from: i, reason: collision with root package name */
    public int f150914i;

    /* renamed from: m, reason: collision with root package name */
    public long f150915m;

    public final void M6(boolean z16, int i16, int i17) {
        if (z16) {
            this.f150913h = i16 | this.f150913h;
        } else {
            this.f150913h = (~i16) & this.f150913h;
        }
        this.f150912g.put(Integer.valueOf(i17), Integer.valueOf(z16 ? 1 : 2));
    }

    public final void N6(boolean z16, int i16, int i17) {
        if (z16) {
            this.f150915m |= i16;
        } else {
            this.f150915m &= ~i16;
        }
        this.f150912g.put(Integer.valueOf(i17), Integer.valueOf(z16 ? 1 : 2));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public com.tencent.mm.ui.base.preference.h0 createAdapter(SharedPreferences sharedPreferences) {
        return new com.tencent.mm.ui.base.preference.b(this, getListView(), sharedPreferences);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50448bv;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsAddMeUI.initView():void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f150911f = getPreferenceScreen();
        this.f150914i = nt0.w1.p();
        this.f150913h = nt0.w1.q();
        this.f150915m = nt0.w1.k();
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.u().d().w(7, Integer.valueOf(this.f150913h));
        rg0.j1.u().d().w(40, Integer.valueOf(this.f150914i));
        rg0.j1.u().d().w(147457, Long.valueOf(this.f150915m));
        HashMap map = this.f150912g;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = iIntValue;
            pw2Var.f407715e = iIntValue2;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        }
        map.clear();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAddMeUI", str + " item has been clicked!", null);
        if (str.equals("settings_find_me_by_QQ")) {
            boolean z16 = !((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_find_me_by_QQ")).V();
            M6(z16, 8, 2);
            M6(z16, 16, 3);
            return true;
        }
        if (str.equals("settings_find_me_by_weixin")) {
            boolean z17 = !((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_find_me_by_weixin")).V();
            if (z17) {
                this.f150914i |= 512;
            } else {
                this.f150914i &= -513;
            }
            this.f150912g.put(25, Integer.valueOf(z17 ? 1 : 2));
            return true;
        }
        if (str.equals("settings_find_me_by_mobile")) {
            M6(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_find_me_by_mobile")).V(), 512, 8);
            return true;
        }
        if (str.equals("settings_find_me_by_google")) {
            M6(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_find_me_by_google")).V(), 524288, 30);
            return true;
        }
        if (str.equals("settings_add_me_by_chatroom")) {
            N6(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_add_me_by_chatroom")).V(), 1, 38);
            return true;
        }
        if (str.equals("settings_add_me_by_qrcode")) {
            N6(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_add_me_by_qrcode")).V(), 2, 39);
            return true;
        }
        if (!str.equals("settings_add_me_by_namecard")) {
            return false;
        }
        N6(!((CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("settings_add_me_by_namecard")).V(), 4, 40);
        return true;
    }
}
