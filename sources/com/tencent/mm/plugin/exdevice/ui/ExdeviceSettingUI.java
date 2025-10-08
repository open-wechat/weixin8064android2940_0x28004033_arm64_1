package com.tencent.mm.plugin.exdevice.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes4.dex */
public class ExdeviceSettingUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public int f93815e = -1;

    /* renamed from: f, reason: collision with root package name */
    public boolean f93816f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressDialog f93817g;

    /* renamed from: h, reason: collision with root package name */
    public CheckBoxPreference f93818h;

    /* renamed from: i, reason: collision with root package name */
    public CheckBoxPreference f93819i;

    /* renamed from: m, reason: collision with root package name */
    public CheckBoxPreference f93820m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f93821n;

    public final void M6() {
        this.f93818h.W((this.f93815e & 1) == 1);
        this.f93819i.W((this.f93815e & 2) == 2);
        this.f93820m.W((this.f93815e & 8) == 8);
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50389ac;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m14.g.a(38);
        rg0.j1.n().f345592b.a(1044, this);
        this.f93818h = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("notify_rank");
        this.f93819i = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("notify_like");
        this.f93820m = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("join_rank");
        Integer num = (Integer) rg0.j1.u().d().l(397310, 0);
        if (num == null || num.intValue() == 0) {
            this.f93816f = false;
            this.f93818h.W(true);
            this.f93819i.W(true);
            this.f93820m.W(true);
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
            this.f93817g = ProgressDialog.show(this, "", "", true, false);
        } else {
            this.f93816f = true;
            this.f93815e = num.intValue();
            M6();
        }
        rg0.j1.n().f345592b.g(new tv1.q(2, 0));
        setMMTitle(R.string.hw9);
        setBackBtn(new y6(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.n().f345592b.s(1044, this);
        ProgressDialog progressDialog = this.f93817g;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f93817g.dismiss();
        }
        if (this.f93816f) {
            if (this.f93818h.V()) {
                this.f93815e |= 1;
            } else {
                this.f93815e &= -2;
            }
            if (this.f93819i.V()) {
                this.f93815e |= 2;
            } else {
                this.f93815e &= -3;
            }
            if (this.f93820m.V()) {
                this.f93815e |= 8;
            } else {
                this.f93815e &= -9;
            }
            rg0.j1.u().d().w(397310, Integer.valueOf(this.f93815e));
            rg0.j1.n().f345592b.g(new tv1.q(1, this.f93815e));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if (preference.f186190q.equals("black_contact_list")) {
            oq4.l.h(this, "sport", ".ui.SportBlackListUI");
            return false;
        }
        this.f93821n = true;
        return false;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            ProgressDialog progressDialog = this.f93817g;
            if (progressDialog != null && progressDialog.isShowing()) {
                runOnUiThread(new a7(this));
            }
            co.a.makeText(this, "scene error", 0).show();
            finish();
            return;
        }
        tv1.q qVar = (tv1.q) n1Var;
        int i18 = qVar.f367211f;
        if (i18 != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceSettingUI", "It isn't a GET_FLAG opType(%d).", Integer.valueOf(i18));
            return;
        }
        ProgressDialog progressDialog2 = this.f93817g;
        if (progressDialog2 != null && progressDialog2.isShowing()) {
            runOnUiThread(new z6(this));
        }
        this.f93816f = true;
        int i19 = this.f93815e;
        int i26 = qVar.f367212g;
        if (i19 == i26) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceSettingUI", "flag has not changed.(%s)", Integer.valueOf(i19));
            return;
        }
        this.f93815e = i26;
        rg0.j1.u().d().w(397310, Integer.valueOf(this.f93815e));
        if (this.f93821n) {
            return;
        }
        M6();
    }
}
