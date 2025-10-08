package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BizTimePersonalizedRecommendUpdateEvent;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import java.lang.ref.WeakReference;
import wq4.gq5;
import wq4.hq5;

/* loaded from: classes4.dex */
public final class k4 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f88767d;

    /* renamed from: e */
    public final /* synthetic */ BizTimeLineSettingUI f88768e;

    /* renamed from: f */
    public final /* synthetic */ WeakReference f88769f;

    /* renamed from: g */
    public final /* synthetic */ String f88770g;

    /* renamed from: h */
    public final /* synthetic */ gq5 f88771h;

    public k4(kotlin.jvm.internal.c0 c0Var, BizTimeLineSettingUI bizTimeLineSettingUI, WeakReference weakReference, String str, gq5 gq5Var) {
        this.f88767d = c0Var;
        this.f88768e = bizTimeLineSettingUI;
        this.f88769f = weakReference;
        this.f88770g = str;
        this.f88771h = gq5Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o rr5, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(n1Var, "<anonymous parameter 4>");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSettingUI", "setTimelineSetting callback " + i16 + ", " + i17 + ", " + str, null);
        kotlin.jvm.internal.c0 c0Var = this.f88767d;
        if (c0Var.f292771d) {
            return 0;
        }
        this.f88768e.f88672o = false;
        WeakReference weakReference = this.f88769f;
        BizTimeLineSettingUI bizTimeLineSettingUI = (BizTimeLineSettingUI) weakReference.get();
        if (bizTimeLineSettingUI != null && (r3Var = bizTimeLineSettingUI.f88673p) != null) {
            r3Var.dismiss();
            bizTimeLineSettingUI.f88673p = null;
        }
        c0Var.f292771d = true;
        if (!(rr5.f66621b.f66604a instanceof hq5)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizTimeLineSettingUI", "not my resp", null);
            return 0;
        }
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.pluginsdk.model.c.f178957a.f(this.f88771h.f400179g == 1);
            BizTimePersonalizedRecommendUpdateEvent bizTimePersonalizedRecommendUpdateEvent = new BizTimePersonalizedRecommendUpdateEvent();
            bizTimePersonalizedRecommendUpdateEvent.f51358g.getClass();
            bizTimePersonalizedRecommendUpdateEvent.b(Looper.getMainLooper());
            return 0;
        }
        BizTimeLineSettingUI bizTimeLineSettingUI2 = (BizTimeLineSettingUI) weakReference.get();
        if (bizTimeLineSettingUI2 != null) {
            String str2 = this.f88770g;
            boolean zL = wk5.i0.l("biz_msg_rec_pref", str2, false);
            gq5 gq5Var = bizTimeLineSettingUI2.f88669i;
            if (zL) {
                bizTimeLineSettingUI2.N6().Z(!gq5Var.f400176d);
            } else if (wk5.i0.l("biz_msg_pay_for_head_pref", str2, false)) {
                ((CheckBoxPreference) ((oh5.n) bizTimeLineSettingUI2.f88667g).getValue()).Z(!gq5Var.f400177e);
            } else if (wk5.i0.l("biz_msg_finder_rec_pref", str2, false)) {
                ((CheckBoxPreference) ((oh5.n) bizTimeLineSettingUI2.f88666f).getValue()).Z(gq5Var.f400180h != 1);
            }
            if (str != null && !wk5.n0.K(str)) {
                z = false;
            }
            String string = z ? bizTimeLineSettingUI2.getString(R.string.an5) : str;
            kotlin.jvm.internal.o.d(string);
            tw4.e1.z(bizTimeLineSettingUI2, "", string, bizTimeLineSettingUI2.getString(R.string.y3), bizTimeLineSettingUI2.getString(R.string.sg), new p4(bizTimeLineSettingUI2, str2), new q4(bizTimeLineSettingUI2));
        }
        return 0;
    }
}
