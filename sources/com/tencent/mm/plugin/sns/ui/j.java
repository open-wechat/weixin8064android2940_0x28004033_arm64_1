package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigNewStyleFeedback;

/* loaded from: classes4.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final Context f159536a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.listener.i f159537b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f159538c;

    /* renamed from: d, reason: collision with root package name */
    public mt3.a1 f159539d;

    /* renamed from: f, reason: collision with root package name */
    public final Animation f159541f;

    /* renamed from: g, reason: collision with root package name */
    public final Animation f159542g;

    /* renamed from: i, reason: collision with root package name */
    public final ex3.b f159544i;

    /* renamed from: k, reason: collision with root package name */
    public final mu3.f f159546k;

    /* renamed from: l, reason: collision with root package name */
    public final ou3.i f159547l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f159548m;

    /* renamed from: n, reason: collision with root package name */
    public ListView f159549n;

    /* renamed from: o, reason: collision with root package name */
    public View f159550o;

    /* renamed from: e, reason: collision with root package name */
    public AbsoluteLayout f159540e = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f159543h = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f159545j = false;

    /* renamed from: p, reason: collision with root package name */
    public int f159551p = -1;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0092 A[PHI: r14
  0x0092: PHI (r14v3 ou3.i) = (r14v1 ou3.i), (r14v2 ou3.i) binds: [B:11:0x007a, B:14:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public j(android.content.Context r11, com.tencent.mm.plugin.sns.ui.listener.i r12, android.widget.FrameLayout r13, android.view.View r14, ex3.b r15) {
        /*
            r10 = this;
            r10.<init>()
            r14 = 0
            r10.f159540e = r14
            r0 = 0
            r10.f159543h = r0
            r10.f159545j = r0
            r0 = -1
            r10.f159551p = r0
            r10.f159536a = r11
            r10.f159544i = r15
            r10.f159537b = r12
            r10.f159538c = r13
            android.view.animation.ScaleAnimation r13 = new android.view.animation.ScaleAnimation
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 1
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 1
            r9 = 0
            r1 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f159541f = r13
            r13 = 2130772029(0x7f01003d, float:1.7147165E38)
            android.view.animation.Animation r13 = android.view.animation.AnimationUtils.loadAnimation(r11, r13)
            r10.f159541f = r13
            android.view.animation.ScaleAnimation r13 = new android.view.animation.ScaleAnimation
            r1 = 1065353216(0x3f800000, float:1.0)
            r5 = 1
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 1
            r8 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.f159542g = r13
            r13 = 2130772030(0x7f01003e, float:1.7147167E38)
            android.view.animation.Animation r13 = android.view.animation.AnimationUtils.loadAnimation(r11, r13)
            r10.f159542g = r13
            java.lang.String r13 = "newInstance"
            java.lang.String r15 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackPromptManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r15)
            java.lang.String r0 = "create new feedback panel failed!"
            java.lang.String r1 = "setTimelineClickListener"
            if (r11 == 0) goto L6f
            mu3.f r2 = new mu3.f     // Catch: java.lang.Throwable -> L68
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L68
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r15)     // Catch: java.lang.Throwable -> L69
            r2.f307155i = r12     // Catch: java.lang.Throwable -> L69
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r15)     // Catch: java.lang.Throwable -> L69
            goto L70
        L68:
            r2 = r14
        L69:
            java.lang.String r3 = "FeedbackPromptManager"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r0, r14)
            goto L70
        L6f:
            r2 = r14
        L70:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r15)
            r10.f159546k = r2
            java.lang.String r15 = "com.tencent.mm.plugin.sns.ad.timeline.feedback.improve.FeedbackNewStylePromptManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r15)
            if (r11 == 0) goto L92
            ou3.i r2 = new ou3.i     // Catch: java.lang.Throwable -> L8b
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L8b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r15)     // Catch: java.lang.Throwable -> L8c
            r2.f322537i = r12     // Catch: java.lang.Throwable -> L8c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r15)     // Catch: java.lang.Throwable -> L8c
            r14 = r2
            goto L92
        L8b:
            r2 = r14
        L8c:
            java.lang.String r11 = "FeedbackNewStylePromptManager"
            com.tencent.mm.sdk.platformtools.m2.s(r11, r0, r14)
            goto L93
        L92:
            r2 = r14
        L93:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r15)
            r10.f159547l = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.j.<init>(android.content.Context, com.tencent.mm.plugin.sns.ui.listener.i, android.widget.FrameLayout, android.view.View, ex3.b):void");
    }

    public static /* synthetic */ boolean a(j jVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        jVar.f159543h = z16;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        return z16;
    }

    public static boolean c() {
        SnsMethodCalculate.markStartTimeMs("isExpUseNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        try {
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_ad_enable_new_style_feedback, 1) > 0;
            SnsMethodCalculate.markEndTimeMs("isExpUseNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            return z16;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdNotLikeHelper", "isExpUseNewStyleFeedback, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isExpUseNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(android.view.View r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.j.b(android.view.View):boolean");
    }

    public boolean d(SnsInfo snsInfo) {
        boolean z16;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("isNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        boolean z18 = false;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            return false;
        }
        if (pw3.l0.W()) {
            int iG = v55.c1.f378898a.g(new RepairerConfigNewStyleFeedback());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdNotLikeHelper", "isNewStyleFeedback, debugEnv, cfgInt=" + iG, null);
            if (iG == 0) {
                if (!c()) {
                    SnsMethodCalculate.markEndTimeMs("isNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
                    return false;
                }
            } else {
                if (iG == 1) {
                    SnsMethodCalculate.markEndTimeMs("isNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
                    return true;
                }
                if (iG == 2) {
                    SnsMethodCalculate.markEndTimeMs("isNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
                    return false;
                }
            }
        } else if (!c()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdNotLikeHelper", "isNewStyleFeedback, exp=false", null);
            SnsMethodCalculate.markEndTimeMs("isNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            return false;
        }
        try {
            ADInfo adInfo = snsInfo.getAdInfo();
            boolean zIsNewStyleFeedback = ADInfo.isNewStyleFeedback(adInfo);
            SnsMethodCalculate.markStartTimeMs("isSpecialPrompt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            if (adInfo != null) {
                z16 = adInfo.forbidClick;
                SnsMethodCalculate.markEndTimeMs("isSpecialPrompt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            } else {
                SnsMethodCalculate.markEndTimeMs("isSpecialPrompt", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                z16 = false;
            }
            SnsMethodCalculate.markStartTimeMs("isShowOpenPersonalized", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            if (adInfo == null) {
                SnsMethodCalculate.markEndTimeMs("isShowOpenPersonalized", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                z17 = false;
            } else {
                String strA = mu3.e.a(adInfo);
                SnsMethodCalculate.markStartTimeMs("isPersonalizedAdClose", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                boolean z19 = adInfo.isPersonalizedAdClose;
                SnsMethodCalculate.markEndTimeMs("isPersonalizedAdClose", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
                z17 = z19 && mu3.a.a() && !com.tencent.mm.sdk.platformtools.x8.K0(strA);
                SnsMethodCalculate.markEndTimeMs("isShowOpenPersonalized", "com.tencent.mm.plugin.sns.ad.timeline.feedback.FeedbackDataSupplier");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdNotLikeHelper", "isNewStyleFeedback, isXmlNewStyle=" + zIsNewStyleFeedback + ", isSpecialAd=" + z16 + ", isShowOpenPersonalized=" + z17, null);
            if (zIsNewStyleFeedback && !z16 && !z17) {
                z18 = true;
            }
            SnsMethodCalculate.markEndTimeMs("isNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            return z18;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdNotLikeHelper", "isNewStyleFeedback, exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isNewStyleFeedback", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            return false;
        }
    }

    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("removeUnLikeView", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        if (this.f159544i != null) {
            com.tencent.mm.plugin.sns.model.l4.vb().getClass();
            SnsMethodCalculate.markStartTimeMs("isAbTestRunner", "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
            SnsMethodCalculate.markEndTimeMs("isAbTestRunner", "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
        }
        AbsoluteLayout absoluteLayout = this.f159540e;
        if (absoluteLayout != null) {
            this.f159538c.removeView(absoluteLayout);
            this.f159540e = null;
            SnsMethodCalculate.markEndTimeMs("removeUnLikeView", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            return true;
        }
        this.f159543h = false;
        this.f159549n = null;
        this.f159550o = null;
        SnsMethodCalculate.markEndTimeMs("removeUnLikeView", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        return false;
    }

    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("showUnLikeReasonList", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        int height = this.f159548m.getHeight();
        this.f159548m.setVisibility(8);
        int measuredHeight = 0;
        View view = null;
        for (int i16 = 0; i16 < this.f159549n.getAdapter().getCount(); i16++) {
            view = this.f159549n.getAdapter().getView(i16, view, null);
            view.measure(this.f159550o.getWidth(), -2);
            measuredHeight += view.getMeasuredHeight();
        }
        ((RelativeLayout.LayoutParams) this.f159549n.getLayoutParams()).bottomMargin = height - measuredHeight;
        this.f159549n.setVisibility(0);
        h hVar = new h(this, height, measuredHeight);
        hVar.setDuration(250L);
        this.f159549n.startAnimation(hVar);
        SnsMethodCalculate.markEndTimeMs("showUnLikeReasonList", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
        return true;
    }
}
