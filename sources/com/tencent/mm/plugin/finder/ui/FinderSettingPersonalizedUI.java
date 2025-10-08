package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;
import wq4.g95;
import wq4.iu2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderSettingPersonalizedUI extends MMPreference {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f121096m = 0;

    /* renamed from: e, reason: collision with root package name */
    public CheckBoxPreference f121097e;

    /* renamed from: f, reason: collision with root package name */
    public CheckBoxPreference f121098f;

    /* renamed from: g, reason: collision with root package name */
    public String f121099g;

    /* renamed from: h, reason: collision with root package name */
    public String f121100h;

    /* renamed from: i, reason: collision with root package name */
    public g95 f121101i;

    public final void M6(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", str);
        jSONObject.put("rec_type", str2);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
        fk2.f3.Ma(f3Var, 1, "individual_privacy", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
    }

    public final void N6(boolean z16, boolean z17) {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("view_id", z17 ? "live_personalized_setting" : "finder_newlife_personalized_setting");
        lVarArr[1] = new oh5.l("finder_context_id", this.f121100h);
        lVarArr[2] = new oh5.l("finder_tab_context_id", this.f121099g);
        lVarArr[3] = new oh5.l("purview_switch", Integer.valueOf(z16 ? 1 : 0));
        ((kq1.a) vVar).lc("view_clk", ph5.c1.j(lVarArr), 25496);
    }

    public final void O6(boolean z16) {
        MMSwitchBtn mMSwitchBtn;
        MMSwitchBtn mMSwitchBtn2;
        if (z16) {
            AppCompatActivity context = getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = getContext().getString(R.string.ikb);
            b4Var.b(R.raw.toast_ok);
            b4Var.c();
            CheckBoxPreference checkBoxPreference = this.f121098f;
            if (checkBoxPreference != null && (mMSwitchBtn2 = checkBoxPreference.L) != null) {
                mMSwitchBtn2.announceForAccessibility(getContext().getString(R.string.ikb));
            }
        } else {
            AppCompatActivity context2 = getContext();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var2.f198353c = getContext().getString(R.string.f48773ij5);
            b4Var2.b(R.raw.toast_ok);
            b4Var2.c();
            CheckBoxPreference checkBoxPreference2 = this.f121098f;
            if (checkBoxPreference2 != null && (mMSwitchBtn = checkBoxPreference2.L) != null) {
                mMSwitchBtn.announceForAccessibility(getContext().getString(R.string.f48773ij5));
            }
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.g8.b(b32.r.f11603a, z16, 2, null, 4, null);
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        if (((iu2) fVar.d().getCustom(17)) == null) {
            fVar.d().set(17, new iu2());
        }
        iu2 iu2Var = (iu2) fVar.d().getCustom(17);
        if (iu2Var != null) {
            iu2Var.set(1, Boolean.valueOf(z16));
        }
        bVar.B0(fVar, q12.j.f332242x);
    }

    public final void P6(boolean z16) {
        MMSwitchBtn mMSwitchBtn;
        MMSwitchBtn mMSwitchBtn2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSettingPersonalizedUI", "setVideoRec " + z16, null);
        if (z16) {
            AppCompatActivity context = getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = getContext().getString(R.string.ikb);
            b4Var.b(R.raw.toast_ok);
            b4Var.c();
            CheckBoxPreference checkBoxPreference = this.f121097e;
            if (checkBoxPreference != null && (mMSwitchBtn2 = checkBoxPreference.L) != null) {
                mMSwitchBtn2.announceForAccessibility(getContext().getString(R.string.ikb));
            }
        } else {
            AppCompatActivity context2 = getContext();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var2.f198353c = getContext().getString(R.string.f48773ij5);
            b4Var2.b(R.raw.toast_ok);
            b4Var2.c();
            CheckBoxPreference checkBoxPreference2 = this.f121097e;
            if (checkBoxPreference2 != null && (mMSwitchBtn = checkBoxPreference2.L) != null) {
                mMSwitchBtn.announceForAccessibility(getContext().getString(R.string.f48773ij5));
            }
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.g8.b(b32.r.f11603a, z16, 1, null, 4, null);
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        if (((iu2) fVar.d().getCustom(17)) == null) {
            fVar.d().set(17, new iu2());
        }
        iu2 iu2Var = (iu2) fVar.d().getCustom(17);
        if (iu2Var != null) {
            iu2Var.set(0, Boolean.valueOf(z16));
        }
        bVar.B0(fVar, q12.j.f332242x);
    }

    public final void Q6(Context context, String str, boolean z16, di5.a onConfirm, di5.a onCancel) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onConfirm, "onConfirm");
        kotlin.jvm.internal.o.g(onCancel, "onCancel");
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45116du3, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(R.id.o_w);
        bv4.m mVarC = bv4.n0.c(pp2.w5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        textView.setText(pp2.w5.u5((pp2.w5) mVarC, str == null ? "" : str, (int) textView.getTextSize(), false, null, 0, null, 56, null));
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        Button button = (Button) viewInflate.findViewById(R.id.c9x);
        Button button2 = (Button) viewInflate.findViewById(R.id.b5d);
        com.tencent.mm.ui.oj.o0(button.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(button2.getPaint(), 0.8f);
        button.setOnClickListener(new kg(onConfirm, v1Var));
        button2.setOnClickListener(new lg(onCancel, v1Var));
        v1Var.k(viewInflate);
        v1Var.f198629t = new mg(onCancel);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("finder_tab_context_id", this.f121099g);
        lVarArr[1] = new oh5.l("finder_context_id", this.f121100h);
        lVarArr[2] = new oh5.l("finder_username", np2.c.e(this));
        lVarArr[3] = new oh5.l("cp_describe_type", Integer.valueOf(z16 ? 2 : 1));
        Map mapJ = ph5.c1.j(lVarArr);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(button, "close_personalized_describe_close");
        ((kq1.a) aVar.ae(button, 8, 25496)).Xd(button, mapJ);
        kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar2.pe(button2, "close_personalized_describe_cancel");
        ((kq1.a) aVar2.ae(button2, 8, 25496)).Xd(button2, mapJ);
        kq1.a aVar3 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar3.pe(viewInflate, "close_personalized_describe");
        ((kq1.a) aVar3.ae(viewInflate, 32, 25496)).Xd(viewInflate, mapJ);
        v1Var.q();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getBottomView() {
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f45148e74, (ViewGroup) null);
        viewInflate.findViewById(R.id.tqb).setOnClickListener(new eg(this));
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50406ap;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.eth);
        setBackBtn(new jg(this));
        this.f121097e = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_allow_recommend_video");
        this.f121098f = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).h("settings_allow_recommend_live");
        g95 g95Var = (g95) k12.b.f285577e.u1().e().getCustom(19);
        this.f121101i = g95Var;
        if (g95Var == null || g95Var.getInteger(0) == 0) {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_allow_recommend_category", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).m("settings_allow_recommend_category", false);
        }
        if (g95Var == null || g95Var.getInteger(2) == 0) {
            View viewFindViewById = findViewById(R.id.t4n);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = findViewById(R.id.t4n);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f121100h = getIntent().getStringExtra("key_context_id");
        this.f121099g = getIntent().getStringExtra("key_click_tab_context_id");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(getContext(), qq1.c.FinderSettingPersonalizedUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(getContext(), "WCFinderPersonalizedSettingViewController");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(getContext(), 12, 27010);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(getContext(), ph5.c1.j(new oh5.l("finder_context_id", this.f121100h), new oh5.l("finder_tab_context_id", this.f121099g), new oh5.l("finder_username", np2.c.e(this))));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        g95 g95Var;
        FinderJumpInfo finderJumpInfo;
        String str = preference != null ? preference.f186190q : null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderSettingPersonalizedUI", "click " + str, null);
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 643074675) {
                if (iHashCode != 645219110) {
                    if (iHashCode == 990347489 && str.equals("settings_allow_recommend_live")) {
                        CheckBoxPreference checkBoxPreference = this.f121098f;
                        N6(checkBoxPreference != null ? checkBoxPreference.V() : true, true);
                        CheckBoxPreference checkBoxPreference2 = this.f121098f;
                        if (checkBoxPreference2 != null) {
                            if (checkBoxPreference2.V()) {
                                O6(true);
                                M6("1", "live");
                            } else {
                                Context context = checkBoxPreference2.f186180d;
                                kotlin.jvm.internal.o.f(context, "getContext(...)");
                                Q6(context, context.getString(R.string.cl6), true, new fg(this), new gg(checkBoxPreference2, this));
                            }
                        }
                    }
                } else if (str.equals("settings_allow_recommend_video")) {
                    CheckBoxPreference checkBoxPreference3 = this.f121097e;
                    N6(checkBoxPreference3 != null ? checkBoxPreference3.V() : true, false);
                    CheckBoxPreference checkBoxPreference4 = this.f121097e;
                    if (checkBoxPreference4 != null) {
                        if (checkBoxPreference4.V()) {
                            P6(true);
                            M6("1", "channel");
                        } else {
                            Context context2 = checkBoxPreference4.f186180d;
                            kotlin.jvm.internal.o.f(context2, "getContext(...)");
                            Q6(context2, context2.getString(((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() ? R.string.mgc : R.string.cl8, "<_wc_custom_img_ src=\"FinderObjectDynamicImageKey_FinderLikeOffIconPng\" color=\"#e5000000\" darkColor=\"#ccffffff\"/>"), false, new hg(this), new ig(checkBoxPreference4, this));
                        }
                    }
                }
            } else if (str.equals("settings_allow_recommend_category") && (g95Var = this.f121101i) != null && (finderJumpInfo = (FinderJumpInfo) g95Var.getCustom(1)) != null) {
                y42.t2 t2Var = y42.t2.f429717a;
                AppCompatActivity context3 = getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                y42.t2.g(t2Var, context3, new y42.l0(finderJumpInfo), 0, null, 12, null);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        boolean zA = j42.e.a();
        iu2 iu2Var = (iu2) k12.b.f285577e.u1().d().getCustom(17);
        boolean z16 = iu2Var != null ? iu2Var.getBoolean(1) : true;
        CheckBoxPreference checkBoxPreference = this.f121097e;
        if (checkBoxPreference != null) {
            checkBoxPreference.W(zA);
            checkBoxPreference.f186195v = false;
        }
        CheckBoxPreference checkBoxPreference2 = this.f121098f;
        if (checkBoxPreference2 != null) {
            checkBoxPreference2.W(z16);
            checkBoxPreference2.f186195v = false;
        }
        ((com.tencent.mm.ui.base.preference.h0) getPreferenceScreen()).notifyDataSetChanged();
    }
}
