package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class j4 {

    /* renamed from: a */
    public static int f154559a = 30;

    /* renamed from: b */
    public static boolean f154560b = false;

    /* renamed from: c */
    public static boolean f154561c = false;

    /* renamed from: d */
    public static int f154562d = 50;

    /* renamed from: e */
    public static boolean f154563e = true;

    /* renamed from: f */
    public static volatile boolean f154564f;

    public static boolean a() {
        SnsMethodCalculate.markStartTimeMs("enableTogether", "com.tencent.mm.plugin.sns.model.SnsConfig");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_WITH_TA_INT, 0);
        if (iR == 1) {
            SnsMethodCalculate.markEndTimeMs("enableTogether", "com.tencent.mm.plugin.sns.model.SnsConfig");
            return false;
        }
        if (iR == 2) {
            SnsMethodCalculate.markEndTimeMs("enableTogether", "com.tencent.mm.plugin.sns.model.SnsConfig");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("enableTogether", "com.tencent.mm.plugin.sns.model.SnsConfig");
        return false;
    }

    public static boolean b() {
        SnsMethodCalculate.markStartTimeMs("enableTogetherRedDot", "com.tencent.mm.plugin.sns.model.SnsConfig");
        boolean z16 = false;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_together_reddot_enabled, false) && com.tencent.mm.sdk.platformtools.r4.G().getInt("sns_with_together_at_contact_red", 0) == 0) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("enableTogetherRedDot", "com.tencent.mm.plugin.sns.model.SnsConfig");
        return z16;
    }

    public static boolean c() {
        SnsMethodCalculate.markStartTimeMs("enableTogetherRedDotAgain", "com.tencent.mm.plugin.sns.model.SnsConfig");
        boolean z16 = false;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_together_reddot_enabled, false) && com.tencent.mm.sdk.platformtools.r4.G().getInt("sns_with_together_at_contact_red_second_version", 0) == 0) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("enableTogetherRedDotAgain", "com.tencent.mm.plugin.sns.model.SnsConfig");
        return z16;
    }

    public static boolean d() {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoScaleConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_video_scale, true);
        SnsMethodCalculate.markEndTimeMs("getSnsVideoScaleConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
        return zNa;
    }

    public static boolean e() {
        SnsMethodCalculate.markStartTimeMs("isToShowSnsSendError", "com.tencent.mm.plugin.sns.model.SnsConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_show_video_send_error, true);
        SnsMethodCalculate.markEndTimeMs("isToShowSnsSendError", "com.tencent.mm.plugin.sns.model.SnsConfig");
        return zNa;
    }

    public static int f() {
        SnsMethodCalculate.markStartTimeMs("linkCollapseCount", "com.tencent.mm.plugin.sns.model.SnsConfig");
        g();
        int i16 = f154559a;
        SnsMethodCalculate.markEndTimeMs("linkCollapseCount", "com.tencent.mm.plugin.sns.model.SnsConfig");
        return i16;
    }

    public static void g() {
        SnsMethodCalculate.markStartTimeMs("updateConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
        if (f154564f) {
            SnsMethodCalculate.markEndTimeMs("updateConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
            return;
        }
        if (!rg0.j1.a() || !rg0.j1.i().f345513a.f345603d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsConfig", "Account not ready or startup not done", null);
            SnsMethodCalculate.markEndTimeMs("updateConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
            return;
        }
        f154559a = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_link_collapse_enable, 30);
        ((q14.f) bv4.n0.c(q14.f.class)).getClass();
        s14.b bVar = s14.b.f351444b;
        f154560b = bVar.f(q14.g.TimeLine_Comment);
        ((q14.f) bv4.n0.c(q14.f.class)).getClass();
        f154561c = bVar.f(q14.g.TimeLine_Like);
        f154562d = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_ws_fold_range_size, 50);
        f154563e = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_sync_settext, 1) > 0;
        f154564f = true;
        SnsMethodCalculate.markEndTimeMs("updateConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
    }

    public static void h() {
        SnsMethodCalculate.markStartTimeMs("updateConfigWhenIntoTimeline", "com.tencent.mm.plugin.sns.model.SnsConfig");
        f154559a = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_link_collapse_enable, 30);
        ((q14.f) bv4.n0.c(q14.f.class)).getClass();
        s14.b bVar = s14.b.f351444b;
        f154560b = bVar.f(q14.g.TimeLine_Comment);
        ((q14.f) bv4.n0.c(q14.f.class)).getClass();
        f154561c = bVar.f(q14.g.TimeLine_Like);
        f154563e = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_sync_settext, 1) > 0;
        SnsMethodCalculate.markEndTimeMs("updateConfigWhenIntoTimeline", "com.tencent.mm.plugin.sns.model.SnsConfig");
    }

    public static int i() {
        SnsMethodCalculate.markStartTimeMs("wsFoldGroupSize", "com.tencent.mm.plugin.sns.model.SnsConfig");
        g();
        int i16 = f154562d;
        SnsMethodCalculate.markEndTimeMs("wsFoldGroupSize", "com.tencent.mm.plugin.sns.model.SnsConfig");
        return i16;
    }
}
