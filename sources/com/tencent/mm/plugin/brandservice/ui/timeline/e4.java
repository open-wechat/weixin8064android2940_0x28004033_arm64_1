package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import java.lang.ref.WeakReference;
import wq4.nl;
import wq4.rf3;
import wq4.z86;

/* loaded from: classes4.dex */
public final class e4 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f88705d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f88706e;

    public e4(kotlin.jvm.internal.c0 c0Var, WeakReference weakReference) {
        this.f88705d = c0Var;
        this.f88706e = weakReference;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5, com.tencent.mm.modelbase.n1 n1Var) throws IllegalAccessException, InstantiationException {
        boolean zE;
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(n1Var, "<anonymous parameter 4>");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSettingUI", "getTimelineSetting callback " + i16 + ", " + i17, null);
        kotlin.jvm.internal.c0 c0Var = this.f88705d;
        if (c0Var.f292771d) {
            return 0;
        }
        boolean z16 = true;
        c0Var.f292771d = true;
        WeakReference weakReference = this.f88706e;
        if (i16 != 0 || i17 != 0) {
            BizTimeLineSettingUI bizTimeLineSettingUI = (BizTimeLineSettingUI) weakReference.get();
            if (bizTimeLineSettingUI != null) {
                int i18 = BizTimeLineSettingUI.f88664q;
                if (str != null && !wk5.n0.K(str)) {
                    z16 = false;
                }
                String string = z16 ? bizTimeLineSettingUI.getString(R.string.amc) : str;
                kotlin.jvm.internal.o.d(string);
                tw4.e1.z(bizTimeLineSettingUI, "", string, bizTimeLineSettingUI.getString(R.string.y3), bizTimeLineSettingUI.getString(R.string.sg), new l4(bizTimeLineSettingUI), new m4(bizTimeLineSettingUI));
            }
            return 0;
        }
        com.tencent.mm.protobuf.f fVar = rr5.f66621b.f66604a;
        if (!(fVar instanceof rf3)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizTimeLineSettingUI", "not my resp", null);
            return 0;
        }
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetTimelineSettingResp");
        rf3 rf3Var = (rf3) fVar;
        BizTimeLineSettingUI bizTimeLineSettingUI2 = (BizTimeLineSettingUI) weakReference.get();
        if (bizTimeLineSettingUI2 != null) {
            int i19 = BizTimeLineSettingUI.f88664q;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSettingUI", "initData personalized_recommend_setting=" + rf3Var.f409018d, null);
            kotlinx.coroutines.o2.a(bizTimeLineSettingUI2.f88671n, null, 1, null);
            com.tencent.mm.ui.base.preference.r preferenceScreen = bizTimeLineSettingUI2.getPreferenceScreen();
            kotlin.jvm.internal.o.d(preferenceScreen);
            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).m("biz_msg_rec_loading_pref", true);
            bizTimeLineSettingUI2.N6().W(rf3Var.f409018d);
            ((CheckBoxPreference) ((oh5.n) bizTimeLineSettingUI2.f88666f).getValue()).W(rf3Var.f409023i == 1);
            ((CheckBoxPreference) ((oh5.n) bizTimeLineSettingUI2.f88667g).getValue()).W(rf3Var.f409020f);
            com.tencent.mm.pluginsdk.model.c cVar = com.tencent.mm.pluginsdk.model.c.f178957a;
            nl nlVarB = cVar.b();
            if ((nlVarB != null ? nlVarB.f405736n : 0) == 1) {
                com.tencent.mm.ui.base.preference.r preferenceScreen2 = bizTimeLineSettingUI2.getPreferenceScreen();
                kotlin.jvm.internal.o.d(preferenceScreen2);
                ((com.tencent.mm.ui.base.preference.h0) preferenceScreen2).m("biz_msg_read_dot_switch", false);
                com.tencent.mm.ui.base.preference.r preferenceScreen3 = bizTimeLineSettingUI2.getPreferenceScreen();
                kotlin.jvm.internal.o.d(preferenceScreen3);
                ((com.tencent.mm.ui.base.preference.h0) preferenceScreen3).m("biz_msg_my_my_biz_setting_title", false);
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((oh5.n) bizTimeLineSettingUI2.f88668h).getValue();
                boolean z17 = rf3Var.f409022h == 1;
                cVar.f(z17);
                checkBoxPreference.W(z17);
            }
            com.tencent.mm.ui.base.preference.r preferenceScreen4 = bizTimeLineSettingUI2.getPreferenceScreen();
            kotlin.jvm.internal.o.d(preferenceScreen4);
            z86 z86VarC = cVar.c();
            if (z86VarC == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSettingUI", "isOpenTimeLineSetting settingInfo is null", null);
                zE = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSettingUI", "isOpenTimeLineSetting timelineSettingControlBit=%d", Integer.valueOf(z86VarC.f415848d));
                zE = cVar.e(z86VarC.f415848d);
            }
            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen4).m("biz_msg_rec_pref", !zE);
            com.tencent.mm.ui.base.preference.r preferenceScreen5 = bizTimeLineSettingUI2.getPreferenceScreen();
            kotlin.jvm.internal.o.d(preferenceScreen5);
            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen5).m("biz_msg_pay_for_head_pref", false);
            com.tencent.mm.ui.base.preference.r preferenceScreen6 = bizTimeLineSettingUI2.getPreferenceScreen();
            kotlin.jvm.internal.o.d(preferenceScreen6);
            z86 z86VarC2 = cVar.c();
            ((com.tencent.mm.ui.base.preference.h0) preferenceScreen6).m("biz_msg_finder_rec_pref", !(((z86VarC2 != null ? z86VarC2.f415848d : 0) & 8) != 0));
        }
        return 0;
    }
}
