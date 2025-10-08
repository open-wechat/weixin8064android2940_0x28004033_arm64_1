package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import wq4.gq5;
import wq4.hq5;
import wq4.qf3;
import wq4.rf3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineSettingUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class BizTimeLineSettingUI extends MMPreference {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f88664q = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f88665e = oh5.h.a(new j4(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f88666f = oh5.h.a(new b4(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f88667g = oh5.h.a(new i4(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f88668h;

    /* renamed from: i, reason: collision with root package name */
    public final gq5 f88669i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.wechat.mm.biz.o3 f88670m;

    /* renamed from: n, reason: collision with root package name */
    public final kotlinx.coroutines.q2 f88671n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f88672o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f88673p;

    public BizTimeLineSettingUI() {
        oh5.h.a(new y3(this));
        this.f88668h = oh5.h.a(new z3(this));
        oh5.h.a(new g4(this));
        this.f88669i = new gq5();
        this.f88670m = com.tencent.wechat.mm.biz.o3.kDefault;
        this.f88671n = kotlinx.coroutines.l.d(us4.m.b(this), null, null, new d4(this, null), 3, null);
    }

    public static final void M6(BizTimeLineSettingUI bizTimeLineSettingUI) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = bizTimeLineSettingUI.f88673p;
        if (r3Var != null) {
            r3Var.dismiss();
            bizTimeLineSettingUI.f88673p = null;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(bizTimeLineSettingUI, null, bizTimeLineSettingUI.getString(R.string.f46576zq), true, false, n4.f88788d);
        bizTimeLineSettingUI.f88673p = r3VarP;
        if (r3VarP != null) {
            r3VarP.setOnCancelListener(new o4(bizTimeLineSettingUI));
        }
    }

    public final CheckBoxPreference N6() {
        return (CheckBoxPreference) ((oh5.n) this.f88665e).getValue();
    }

    public final void O6() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qf3();
        lVar.f66575b = new rf3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/gettimelinesetting";
        lVar.f66577d = 4758;
        com.tencent.mm.modelbase.c3.d(lVar.a(), new e4(new kotlin.jvm.internal.c0(), new WeakReference(this)), false);
    }

    public final void P6(gq5 req, String key) {
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSettingUI", "setTimelineSetting personalized_recommend_setting = " + req.f400176d, "pay for head = " + req.f400177e);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = req;
        lVar.f66575b = new hq5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/settimelinesetting";
        lVar.f66577d = 1460;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        WeakReference weakReference = new WeakReference(this);
        this.f88672o = true;
        com.tencent.mm.modelbase.c3.d(oVarA, new k4(c0Var, this, weakReference, key, req), false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Intent intent = getIntent();
        intent.putExtra("personalizedOperation", this.f88670m.f203375d);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.layout.f44334nk;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f46527ye);
        setTitleDividerVis(false);
        hideActionbarLine();
        setBackBtn(new f4(this));
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen);
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).m("biz_msg_rec_pref", true);
        com.tencent.mm.ui.base.preference.r preferenceScreen2 = getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen2);
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen2).m("biz_msg_finder_rec_pref", true);
        com.tencent.mm.ui.base.preference.r preferenceScreen3 = getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen3);
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen3).m("biz_msg_pay_for_head_pref", true);
        com.tencent.mm.ui.base.preference.r preferenceScreen4 = getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen4);
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen4).m("biz_msg_rec_loading_pref", true);
        com.tencent.mm.ui.base.preference.r preferenceScreen5 = getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen5);
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen5).m("biz_msg_read_dot_switch", true);
        com.tencent.mm.ui.base.preference.r preferenceScreen6 = getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen6);
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen6).m("biz_msg_my_my_biz_setting_title", true);
        kotlinx.coroutines.l.d(us4.m.b(this), null, null, new h4(this, null), 3, null);
        O6();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if (rVar == null) {
            return false;
        }
        kotlin.jvm.internal.o.d(preference);
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSettingUI", str + " item has been clicked!", null);
        kotlin.jvm.internal.o.d(str);
        if (wk5.i0.l("biz_msg_rec_pref", str, false) || wk5.i0.l("biz_msg_pay_for_head_pref", str, false) || wk5.i0.l("biz_msg_read_dot_switch", str, false) || wk5.i0.l("biz_msg_finder_rec_pref", str, false)) {
            this.f88669i.f400176d = N6().V();
            this.f88669i.f400180h = ((CheckBoxPreference) ((oh5.n) this.f88666f).getValue()).V() ? 1 : 2;
            this.f88669i.f400177e = ((CheckBoxPreference) ((oh5.n) this.f88667g).getValue()).V();
            this.f88669i.f400179g = ((CheckBoxPreference) ((oh5.n) this.f88668h).getValue()).V() ? 1 : 2;
            if (wk5.i0.l("biz_msg_rec_pref", str, false)) {
                com.tencent.wechat.mm.biz.o3 o3Var = this.f88670m;
                com.tencent.wechat.mm.biz.o3 o3Var2 = com.tencent.wechat.mm.biz.o3.kDefault;
                if (o3Var != o3Var2) {
                    this.f88670m = o3Var2;
                } else if (N6().V()) {
                    this.f88670m = com.tencent.wechat.mm.biz.o3.kOpen;
                } else {
                    this.f88670m = com.tencent.wechat.mm.biz.o3.kClose;
                }
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            a4 a4Var = new a4(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(a4Var, 800L, false);
            P6(this.f88669i, str);
        }
        return false;
    }
}
