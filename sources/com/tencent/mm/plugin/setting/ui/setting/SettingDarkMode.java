package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.report.MMReportPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.SelectPreference;

/* loaded from: classes9.dex */
public class SettingDarkMode extends MMReportPreference {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150822f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f150823g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f150824h;

    /* renamed from: i, reason: collision with root package name */
    public SelectPreference f150825i;

    /* renamed from: m, reason: collision with root package name */
    public SelectPreference f150826m;

    /* renamed from: n, reason: collision with root package name */
    public int f150827n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f150828o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f150829p = 0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f150830q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f150831r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f150832s;

    public final void M6(boolean z16) {
        if (com.tencent.mm.ui.oj.F()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150822f).m("manual_title", z16);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f150822f).m("manual_title", true);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150822f).m("dark_mode", z16);
        ((com.tencent.mm.ui.base.preference.h0) this.f150822f).m("normal_mode", z16);
    }

    public final void N6() {
        if (this.f150830q) {
            if (com.tencent.mm.ui.oj.I()) {
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_follow_system_need_report", true);
                return;
            }
            if (this.f150832s != this.f150824h) {
                this.f150827n = 4;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18893, Integer.valueOf(this.f150827n), Integer.valueOf(this.f150828o), 2, Integer.valueOf(this.f150829p), Integer.valueOf(com.tencent.mm.ui.oj.F() ? 1 : 0));
            com.tencent.mm.sdk.platformtools.m2.j(MMPreference.TAG, "dark mode kvReport logID:%s, action:%s, dark:%s, mode:%s", 18893, Integer.valueOf(this.f150827n), Integer.valueOf(this.f150828o), Integer.valueOf(this.f150829p));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50444br;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(getString(R.string.iqf));
        this.f150822f = getPreferenceScreen();
        if (!com.tencent.mm.ui.oj.F()) {
            com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_follow_system", false);
            com.tencent.mm.ui.oj.u0();
        }
        boolean zC = com.tencent.mm.ui.oj.C();
        this.f150823g = zC;
        this.f150831r = zC;
        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("dark_mode_follow_system_need_report", false);
        boolean z16 = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode_follow_system", true);
        this.f150824h = z16;
        this.f150832s = z16;
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150822f).h("follow_system");
        this.f150825i = (SelectPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150822f).h("dark_mode");
        this.f150826m = (SelectPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150822f).h("normal_mode");
        if (!com.tencent.mm.ui.oj.F()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150822f).m("follow_system", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f150822f).m("manual_title", true);
        } else if (checkBoxPreference != null) {
            checkBoxPreference.W(this.f150824h);
            checkBoxPreference.Z(this.f150824h);
            checkBoxPreference.f186195v = false;
        }
        if (this.f150824h) {
            M6(true);
        } else {
            M6(false);
            if (this.f150823g) {
                this.f150825i.N = true;
                this.f150826m.N = false;
            } else {
                this.f150826m.N = true;
                this.f150825i.N = false;
            }
        }
        String str = this.f150831r ? "dark_mode" : "normal_mode";
        ft4.f stateCenter = getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(new tp3.y("select_view_dark_mode", str));
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150822f).notifyDataSetChanged();
        setBackBtn(new h4(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new i4(this), null, com.tencent.mm.ui.xa.GREEN);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getAction() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        finish();
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        ?? r16 = 1;
        this.f150830q = true;
        if (str.equals("follow_system")) {
            if (((CheckBoxPreference) preference).V()) {
                this.f150827n = 4;
                this.f150828o = com.tencent.mm.ui.oj.E(getResources()) ? 1 : 0;
                this.f150829p = 1;
                this.f150832s = true;
                M6(true);
            } else {
                this.f150827n = 4;
                this.f150828o = this.f150823g ? 1 : 0;
                this.f150829p = 2;
                this.f150832s = false;
                M6(false);
                if (this.f150823g) {
                    this.f150825i.N = true;
                    this.f150826m.N = false;
                } else {
                    this.f150826m.N = true;
                    this.f150825i.N = false;
                }
            }
            this.f150831r = this.f150823g;
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        } else {
            boolean z16 = this.f150823g;
            if (str.equals("dark_mode")) {
                this.f150825i.N = true;
                this.f150826m.N = false;
                ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
            } else if (str.equals("normal_mode")) {
                this.f150825i.N = false;
                this.f150826m.N = true;
                ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
                r16 = 0;
            } else {
                r16 = z16;
            }
            this.f150827n = 2;
            this.f150828o = r16;
            this.f150829p = 2;
            this.f150831r = r16;
        }
        return false;
    }
}
