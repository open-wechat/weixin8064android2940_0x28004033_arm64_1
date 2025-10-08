package wz3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.flow.q2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class r implements z, com.tencent.mm.plugin.sns.ui.widget.p {

    /* renamed from: a */
    public final int f418501a;

    /* renamed from: b */
    public vu3.d f418502b;

    /* renamed from: c */
    public SnsInfo f418503c;

    /* renamed from: d */
    public Context f418504d;

    /* renamed from: e */
    public mt3.a1 f418505e;

    /* renamed from: g */
    public di5.a f418507g;

    /* renamed from: h */
    public com.tencent.mm.plugin.sns.ui.listener.i f418508h;

    /* renamed from: i */
    public di5.a f418509i;

    /* renamed from: j */
    public di5.s f418510j;

    /* renamed from: k */
    public kotlinx.coroutines.x0 f418511k;

    /* renamed from: o */
    public com.tencent.mm.plugin.sns.storage.w0 f418515o;

    /* renamed from: p */
    public q84 f418516p;

    /* renamed from: q */
    public b f418517q;

    /* renamed from: r */
    public Object f418518r;

    /* renamed from: s */
    public xz3.i f418519s;

    /* renamed from: f */
    public final i2 f418506f = h3.a(null);

    /* renamed from: l */
    public final i2 f418512l = h3.a(e.f418370f);

    /* renamed from: m */
    public final h2 f418513m = q2.a(1, 0, zk5.u.DROP_OLDEST);

    /* renamed from: n */
    public String f418514n = "";

    public r(int i16) {
        this.f418501a = i16;
    }

    public static final /* synthetic */ vu3.d a(r rVar) {
        SnsMethodCalculate.markStartTimeMs("access$getWrapHolder", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        vu3.d dVarE = rVar.e();
        SnsMethodCalculate.markEndTimeMs("access$getWrapHolder", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        return dVarE;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(wz3.r r15, com.tencent.mm.plugin.sns.storage.z r16, com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo r17, com.tencent.mm.plugin.sns.storage.SnsInfo r18) {
        /*
            r0 = r15
            java.lang.String r1 = "access$setClickArea"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            r15.getClass()
            java.lang.String r3 = "setClickArea"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r2)
            wz3.x0 r4 = r15.c()
            boolean r5 = r4 instanceof com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView
            r6 = 0
            if (r5 == 0) goto L1d
            com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView r4 = (com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView) r4
            goto L1e
        L1d:
            r4 = r6
        L1e:
            if (r4 == 0) goto L2b
            com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView r5 = r4.getMPlayerView()
            if (r5 == 0) goto L2b
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            goto L2c
        L2b:
            r5 = r6
        L2c:
            boolean r7 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r7 == 0) goto L33
            r6 = r5
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
        L33:
            r5 = 0
            if (r6 == 0) goto L39
            int r7 = r6.width
            goto L3a
        L39:
            r7 = r5
        L3a:
            double r7 = (double) r7
            r9 = 4654048002422341632(0x4096800000000000, double:1440.0)
            double r7 = r7 / r9
            di5.s r9 = r0.f418510j
            if (r9 == 0) goto Ld2
            java.lang.Double r10 = java.lang.Double.valueOf(r7)
            if (r4 == 0) goto L54
            android.view.ViewGroup$LayoutParams r7 = r4.getLayoutParams()
            if (r7 == 0) goto L54
            int r7 = r7.height
            goto L55
        L54:
            r7 = r5
        L55:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r7)
            di5.a r7 = r0.f418509i
            if (r7 == 0) goto L68
            java.lang.Object r7 = r7.invoke()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto L69
        L68:
            r7 = r5
        L69:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            if (r6 == 0) goto L71
            int r5 = r6.topMargin
        L71:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r5)
            r12 = r16
            java.lang.Object r5 = r9.v(r10, r11, r12, r13, r14)
            android.widget.FrameLayout$LayoutParams r5 = (android.widget.FrameLayout.LayoutParams) r5
            if (r5 != 0) goto L80
            goto Ld2
        L80:
            android.view.View r6 = new android.view.View
            android.content.Context r7 = r0.f418504d
            r6.<init>(r7)
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView"
            if (r4 == 0) goto L98
            java.lang.String r8 = "addViewRemovedOnStop"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r7)
            java.util.List r9 = r4.toRemoveViewList
            r9.add(r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r7)
        L98:
            if (r4 == 0) goto L9d
            r4.addView(r6, r5)
        L9d:
            android.graphics.Rect r8 = new android.graphics.Rect
            int r9 = r5.leftMargin
            int r10 = r5.topMargin
            int r11 = r5.width
            int r11 = r11 + r9
            int r5 = r5.height
            int r5 = r5 + r10
            r8.<init>(r9, r10, r11, r5)
            if (r4 == 0) goto Lc2
            wz3.p r5 = new wz3.p
            r9 = r16
            r5.<init>(r15, r9)
            java.lang.String r9 = "setCanClickRect"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r7)
            r4.canClickAction = r5
            r4.canClickArea = r8
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r7)
        Lc2:
            wz3.q r4 = new wz3.q
            r5 = r17
            r7 = r18
            r4.<init>(r15, r5, r7)
            r6.setOnClickListener(r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r2)
            goto Ld5
        Ld2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r2)
        Ld5:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wz3.r.b(wz3.r, com.tencent.mm.plugin.sns.storage.z, com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo, com.tencent.mm.plugin.sns.storage.SnsInfo):void");
    }

    public final x0 c() {
        SnsMethodCalculate.markStartTimeMs("getBreakVideoControl", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        vu3.d dVar = this.f418502b;
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView = dVar != null ? dVar.f386226q : null;
        SnsMethodCalculate.markEndTimeMs("getBreakVideoControl", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        return snsAdBreakFrameVideoView;
    }

    public final i2 d() {
        SnsMethodCalculate.markStartTimeMs("getUiReadyFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        i2 i2Var = this.f418506f;
        SnsMethodCalculate.markEndTimeMs("getUiReadyFlow", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        return i2Var;
    }

    public final vu3.d e() {
        SnsMethodCalculate.markStartTimeMs("getWrapHolder", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        vu3.d dVar = this.f418502b;
        SnsMethodCalculate.markEndTimeMs("getWrapHolder", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        return dVar;
    }

    public final boolean f() {
        SnsMethodCalculate.markStartTimeMs("isSolidBreakAd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        boolean z16 = this.f418501a == 2;
        SnsMethodCalculate.markEndTimeMs("isSolidBreakAd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        return z16;
    }

    public final boolean g() {
        SnsMethodCalculate.markStartTimeMs("isTimeLine", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        mt3.a1 a1Var = this.f418505e;
        boolean z16 = (a1Var != null ? a1Var.f306594j : 0) == 0;
        SnsMethodCalculate.markEndTimeMs("isTimeLine", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        return z16;
    }

    public final void h() {
        f9 f9Var;
        SnsAdTimelineVideoView snsAdTimelineVideoView;
        f9 f9Var2;
        SnsAdTimelineVideoView snsAdTimelineVideoView2;
        f9 f9Var3;
        SnsAdTimelineVideoView snsAdTimelineVideoView3;
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView;
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView2;
        b bVar;
        ADXml adXml;
        com.tencent.mm.plugin.sns.storage.b0 b0Var;
        SnsMethodCalculate.markStartTimeMs("onClear", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        Object obj = null;
        m2.j("BreakFrameCardAdController", "scope.cancel called", null);
        SnsInfo snsInfo = this.f418503c;
        com.tencent.mm.plugin.sns.storage.w0 w0VarA = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (b0Var = adXml.adBreakFrameInfo) == null) ? null : b0Var.a();
        if (w0VarA != null && (bVar = this.f418517q) != null) {
            bVar.a(w0VarA);
        }
        this.f418514n = "";
        kotlinx.coroutines.x0 x0Var = this.f418511k;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        this.f418511k = null;
        vu3.d dVar = this.f418502b;
        if (dVar != null && (snsAdBreakFrameVideoView2 = dVar.f386226q) != null) {
            snsAdBreakFrameVideoView2.stop();
        }
        if (f()) {
            m2.j("BreakFrameCardAdController", "it is setting the thumb view to visible, on Clear", null);
            vu3.d dVar2 = this.f418502b;
            if (dVar2 != null && (snsAdBreakFrameVideoView = dVar2.f386226q) != null) {
                snsAdBreakFrameVideoView.g(true);
            }
        }
        vu3.d dVarE = e();
        if (dVarE != null && (f9Var3 = dVarE.f386224o) != null && (snsAdTimelineVideoView3 = f9Var3.f158536g) != null) {
            snsAdTimelineVideoView3.u();
        }
        vu3.d dVarE2 = e();
        if (dVarE2 != null && (f9Var2 = dVarE2.f386224o) != null && (snsAdTimelineVideoView2 = f9Var2.f158536g) != null) {
            snsAdTimelineVideoView2.w(true);
        }
        vu3.d dVarE3 = e();
        if (dVarE3 != null && (f9Var = dVarE3.f386224o) != null && (snsAdTimelineVideoView = f9Var.f158536g) != null) {
            snsAdTimelineVideoView.setOnReplay(null);
        }
        ((g3) this.f418512l).i(e.f418370f);
        b bVar2 = this.f418517q;
        if (bVar2 != null) {
            bVar2.j();
        }
        b bVar3 = this.f418517q;
        if (bVar3 != null) {
            SnsMethodCalculate.markStartTimeMs("getStoredData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
            Object obj2 = bVar3.f418301l;
            SnsMethodCalculate.markEndTimeMs("getStoredData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
            obj = obj2;
        }
        this.f418518r = obj;
        SnsMethodCalculate.markEndTimeMs("onClear", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
    }
}
