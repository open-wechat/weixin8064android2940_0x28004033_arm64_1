package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.fy5;

@Deprecated
/* loaded from: classes4.dex */
public class SettingsAboutTimelineUI extends MMPreference {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150894f;

    /* renamed from: e, reason: collision with root package name */
    public String f150893e = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f150895g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f150896h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f150897i = true;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50447bu;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f150894f = getPreferenceScreen();
        setMMTitle(R.string.iwh);
        setBackBtn(new a7(this));
        this.f150893e = nt0.w1.s();
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("ForbidSnsStranger", 0) == 0;
        this.f150897i = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutTimelineUI", "showStranger:%s", Boolean.valueOf(z16));
        if (this.f150897i) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150894f).m("timeline_stranger_show", false);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f150894f).m("timeline_stranger_show", true);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150894f).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.f150895g || cw3.q0.c() == null) {
            return;
        }
        fy5 fy5VarD1 = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).d1(this.f150893e, this.f150896h);
        if (fy5VarD1 == null) {
            return;
        }
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(51, fy5VarD1));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if (str.equals("timline_outside_permiss")) {
            Intent intent = new Intent();
            intent.putExtra("k_sns_tag_id", 4L);
            intent.putExtra("k_sns_from_settings_about_sns", 1);
            oq4.l.j(this, "sns", ".ui.SnsBlackDetailUI", intent, null);
        }
        if (str.equals("timeline_black_permiss")) {
            Intent intent2 = new Intent();
            intent2.putExtra("k_sns_tag_id", 5L);
            intent2.putExtra("k_sns_from_settings_about_sns", 2);
            oq4.l.j(this, "sns", ".ui.SnsTagDetailUI", intent2, null);
        }
        if (!str.equals("timeline_stranger_show")) {
            return false;
        }
        this.f150896h = !this.f150896h;
        if (cw3.q0.c() != null) {
            ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).o2(this.f150893e, this.f150896h);
        }
        this.f150895g = true;
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        CheckBoxPreference checkBoxPreference;
        super.onResume();
        fy5 fy5Var = new fy5();
        if (cw3.q0.c() != null) {
            fy5Var = ((com.tencent.mm.plugin.sns.storage.z1) cw3.q0.c()).g1(this.f150893e);
        }
        if (fy5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsAboutTimelineUI", "userinfo is null", null);
        } else {
            int i16 = fy5Var.f399503g;
            if (this.f150897i && (checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150894f).h("timeline_stranger_show")) != null) {
                this.f150896h = (i16 & 1) > 0;
                SharedPreferences sharedPreferences = getSharedPreferences(getPackageName() + "_preferences", 0);
                if (this.f150896h) {
                    checkBoxPreference.W(false);
                    sharedPreferences.edit().putBoolean("timeline_stranger_show", false).commit();
                } else {
                    checkBoxPreference.W(true);
                    sharedPreferences.edit().putBoolean("timeline_stranger_show", true).commit();
                }
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150894f).notifyDataSetChanged();
    }
}
