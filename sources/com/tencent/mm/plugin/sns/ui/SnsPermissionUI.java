package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsFinishBlockUserEvent;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import com.tencent.mm.autogen.mmdata.rpt.SnsPermissionReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceFooterCategory;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class SnsPermissionUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f157573s = 0;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f157576g;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f157574e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f157575f = "";

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f157577h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f157578i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f157579m = false;

    /* renamed from: n, reason: collision with root package name */
    public long f157580n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f157581o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f157582p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f157583q = false;

    /* renamed from: r, reason: collision with root package name */
    public int f157584r = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final int M6() {
        ?? r26;
        SnsMethodCalculate.markStartTimeMs("checkActionCode", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        com.tencent.mm.storage.d3 d3Var = this.f157577h;
        if (d3Var != null) {
            boolean zA2 = d3Var.A2();
            r26 = zA2;
            if (N6(this.f157575f, 5L)) {
                r26 = (zA2 ? 1 : 0) | 2;
            }
        } else {
            r26 = 0;
        }
        SnsMethodCalculate.markEndTimeMs("checkActionCode", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        return r26;
    }

    public final boolean N6(String str, long j16) {
        SnsMethodCalculate.markStartTimeMs("isInTagList", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        com.tencent.mm.plugin.sns.storage.l2 l2VarO0 = com.tencent.mm.plugin.sns.model.l4.Mc().O0(j16);
        if (com.tencent.mm.sdk.platformtools.x8.K0(l2VarO0.field_memberList)) {
            SnsMethodCalculate.markEndTimeMs("isInTagList", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
            return false;
        }
        boolean zContains = com.tencent.mm.sdk.platformtools.x8.P1(l2VarO0.field_memberList.split(",")).contains(str);
        SnsMethodCalculate.markEndTimeMs("isInTagList", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        return zContains;
    }

    public final void O6() {
        SnsMethodCalculate.markStartTimeMs("updateState", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f157575f, true);
        this.f157577h = d3VarN;
        d3VarN.c2(this.f157575f);
        boolean zA2 = this.f157577h.A2();
        boolean zN6 = N6(this.f157575f, 5L);
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f157576g).h("sns_outside_permiss");
        checkBoxPreference.W(zA2);
        int i16 = this.f157577h.I;
        if (i16 == 1) {
            checkBoxPreference.R(R.string.jdc);
        } else if (i16 == 2) {
            checkBoxPreference.R(R.string.jdb);
        }
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f157576g).h("sns_black_permiss");
        if (i16 == 1) {
            checkBoxPreference2.R(R.string.j9h);
        } else if (i16 == 2) {
            checkBoxPreference2.R(R.string.j9g);
        }
        checkBoxPreference2.W(zN6);
        if (!this.f157577h.u2()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f157576g).w("sns_black_permiss");
        }
        PreferenceFooterCategory preferenceFooterCategory = (PreferenceFooterCategory) ((com.tencent.mm.ui.base.preference.h0) this.f157576g).h("sns_openim_desc_footer");
        boolean z16 = com.tencent.mm.storage.d3.d4(this.f157575f) && "3552365301".equals(this.f157577h.V0());
        this.f157583q = z16;
        if (z16) {
            ((com.tencent.mm.ui.base.preference.h0) this.f157576g).m("sns_outside_permiss", true);
            preferenceFooterCategory.O(R.string.jdd);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f157576g).m("sns_openim_desc_footer", true);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f157576g).notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("updateState", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
            return zDispatchKeyEvent;
        }
        setResult(-1, new Intent());
        finish();
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        SnsMethodCalculate.markStartTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        SnsMethodCalculate.markEndTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        return R.xml.f50479cq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        this.f157576g = getPreferenceScreen();
        if (this.f157577h != null && com.tencent.mm.storage.d3.d4(this.f157575f) && "3552365301".equals(this.f157577h.V0())) {
            setMMTitle(R.string.jdf);
        } else {
            setMMTitle(R.string.jde);
        }
        setBackBtn(new dm(this));
        this.f157582p = N6(this.f157575f, 5L);
        O6();
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        super.onCreate(bundle);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(291, this);
        this.f157575f = getIntent().getStringExtra("sns_permission_userName");
        getIntent().getBooleanExtra("sns_permission_anim", false);
        this.f157580n = getIntent().getLongExtra("sns_permission_snsinfo_svr_id", 0L);
        this.f157581o = getIntent().getIntExtra("sns_permission_block_scene", 0);
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f157575f, true);
        this.f157577h = d3VarN;
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsPermissionUI", "the error cause by get contact by %s", this.f157575f);
            finish();
        }
        this.f157577h.c2(this.f157575f);
        initView();
        this.f157584r = M6();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        super.onDestroy();
        SnsMethodCalculate.markStartTimeMs("doSync", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
        SnsMethodCalculate.markEndTimeMs("doSync", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        rg0.j1.i();
        rg0.j1.n().f345592b.s(291, this);
        long j16 = this.f157580n;
        if (j16 != 0 && j16 != -1) {
            SnsFinishBlockUserEvent snsFinishBlockUserEvent = new SnsFinishBlockUserEvent();
            boolean z16 = this.f157579m;
            dl.pv pvVar = snsFinishBlockUserEvent.f52149g;
            pvVar.f213876a = z16;
            pvVar.f213877b = this.f157580n;
            snsFinishBlockUserEvent.e();
        }
        SnsMethodCalculate.markStartTimeMs("reportPerMission", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        SystemClock.elapsedRealtime();
        int iM6 = M6();
        SnsPermissionReportStruct snsPermissionReportStruct = new SnsPermissionReportStruct();
        snsPermissionReportStruct.f57765d = snsPermissionReportStruct.b("Username", this.f157575f, true);
        snsPermissionReportStruct.f57766e = snsPermissionReportStruct.b("PublishId", pw3.x0.t0(this.f157580n), true);
        snsPermissionReportStruct.f57767f = this.f157584r;
        snsPermissionReportStruct.f57768g = iM6;
        snsPermissionReportStruct.f57769h = 5;
        snsPermissionReportStruct.k();
        SystemClock.elapsedRealtime();
        SnsMethodCalculate.markEndTimeMs("reportPerMission", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        if (this.f157583q) {
            boolean zN6 = N6(this.f157575f, 5L);
            boolean z18 = this.f157582p;
            if (z18 && !zN6) {
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.R(this.f157575f, 2, 2);
            } else if (z18 || !zN6) {
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.R(this.f157575f, 2, 1);
            } else {
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.R(this.f157575f, 2, 3);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        SnsMethodCalculate.markStartTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        String str = preference.f186190q;
        if (str.equals("sns_outside_permiss")) {
            SnsPermissionNotifyEvent snsPermissionNotifyEvent = new SnsPermissionNotifyEvent();
            dl.hw hwVar = snsPermissionNotifyEvent.f52167g;
            hwVar.getClass();
            hwVar.f213091a = false;
            hwVar.f213092b = this.f157575f;
            snsPermissionNotifyEvent.e();
            if (this.f157577h.A2()) {
                nt0.b2.w0(this.f157577h);
            } else {
                nt0.b2.o0(this.f157577h);
            }
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
            return true;
        }
        if (!str.equals("sns_black_permiss")) {
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
            return false;
        }
        SnsPermissionNotifyEvent snsPermissionNotifyEvent2 = new SnsPermissionNotifyEvent();
        dl.hw hwVar2 = snsPermissionNotifyEvent2.f52167g;
        hwVar2.getClass();
        hwVar2.f213091a = true;
        hwVar2.f213092b = this.f157575f;
        snsPermissionNotifyEvent2.e();
        boolean zN6 = N6(this.f157575f, 5L);
        String str2 = this.f157575f;
        int i16 = zN6 ? 2 : 1;
        SnsMethodCalculate.markStartTimeMs("updateTagIdList", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        if (i16 == 1) {
            this.f157578i = true;
            this.f157579m = false;
        } else {
            this.f157578i = false;
            this.f157579m = false;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(str2);
        com.tencent.mm.plugin.sns.model.e3 e3Var = new com.tencent.mm.plugin.sns.model.e3(i16, 5L, "", linkedList.size(), linkedList, this.f157581o);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(e3Var);
        this.f157574e = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.jfx), true, true, new em(this, e3Var));
        SnsMethodCalculate.markEndTimeMs("updateTagIdList", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPermissionUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " " + n1Var.getType(), null);
        if (n1Var.getType() == 291) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157574e;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f157574e = null;
            }
            O6();
            if (this.f157578i) {
                this.f157579m = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsPermissionUI");
    }
}
