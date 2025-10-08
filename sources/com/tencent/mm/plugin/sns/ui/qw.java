package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdInteractionEvent;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionLabelView;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class qw implements au3.k {
    public SnsInfo A;
    public String B;
    public ViewStub D;
    public SnsAdConsultBarView E;
    public FrameLayout F;
    public FrameLayout G;
    public final boolean H;
    public boolean P;

    /* renamed from: a */
    public au3.n f160397a;

    /* renamed from: b */
    public com.tencent.mm.plugin.sns.ui.listener.i f160398b;

    /* renamed from: c */
    public String f160399c;

    /* renamed from: d */
    public LinearLayout f160400d;

    /* renamed from: e */
    public TextView f160401e;

    /* renamed from: f */
    public View f160402f;

    /* renamed from: g */
    public TextView f160403g;

    /* renamed from: h */
    public ImageView f160404h;

    /* renamed from: i */
    public ImageView f160405i;

    /* renamed from: j */
    public View f160406j;

    /* renamed from: k */
    public View f160407k;

    /* renamed from: l */
    public final View f160408l;

    /* renamed from: m */
    public ADXml f160409m;

    /* renamed from: n */
    public ADInfo f160410n;

    /* renamed from: o */
    public final String f160411o;

    /* renamed from: p */
    public ViewStub f160412p;

    /* renamed from: q */
    public RoundedCornerFrameLayout f160413q;

    /* renamed from: r */
    public qu3.e2 f160414r;

    /* renamed from: s */
    public ViewStub f160415s;

    /* renamed from: t */
    public SnsAdInteractionLabelView f160416t;

    /* renamed from: u */
    public ViewStub f160417u;

    /* renamed from: v */
    public SnsAdInteractionTagView f160418v;

    /* renamed from: w */
    public final au3.l f160419w;

    /* renamed from: x */
    public final int f160420x;

    /* renamed from: y */
    public final mt3.a1 f160421y;

    /* renamed from: z */
    public SnsInfo f160422z;
    public gv3.j C = null;
    public rv3.n I = null;

    /* renamed from: J */
    public rv3.o1 f160396J = null;
    public com.tencent.mm.plugin.sns.ad.widget.living.b0 K = null;
    public rv3.j0 L = null;
    public com.tencent.mm.plugin.sns.ad.widget.adpag.c M = null;
    public dv3.v N = null;
    public ev3.x O = null;

    public qw(View view, mt3.a1 a1Var, int i16, boolean z16, au3.l lVar) throws Resources.NotFoundException {
        boolean z17 = false;
        this.P = false;
        this.f160408l = view;
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.f160411o = strF;
        this.f160420x = i16;
        this.f160419w = lVar;
        this.f160421y = a1Var;
        this.H = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "adView init lan " + strF, null);
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        this.f160401e = (TextView) view.findViewById(R.id.jx);
        this.f160403g = (TextView) view.findViewById(R.id.k4);
        this.f160403g.setTextSize(0, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.a_i));
        this.f160404h = (ImageView) view.findViewById(R.id.k3);
        this.f160405i = (ImageView) view.findViewById(R.id.k1);
        this.f160402f = view.findViewById(R.id.k2);
        this.f160406j = view.findViewById(R.id.jy);
        this.f160407k = view.findViewById(R.id.k0);
        this.f160400d = (LinearLayout) view.findViewById(R.id.jw);
        this.f160412p = (ViewStub) view.findViewById(R.id.n5x);
        this.f160415s = (ViewStub) view.findViewById(R.id.n47);
        this.f160417u = (ViewStub) view.findViewById(R.id.s6j);
        this.D = (ViewStub) view.findViewById(R.id.s6a);
        this.F = (FrameLayout) view.findViewById(R.id.twc);
        this.G = (FrameLayout) view.findViewById(R.id.twd);
        SnsMethodCalculate.markStartTimeMs("initAdClickActionHandler", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        au3.n nVar = new au3.n(view.getContext(), i16, a1Var, null, null);
        this.f160397a = nVar;
        nVar.x(new nw(this));
        SnsMethodCalculate.markEndTimeMs("initAdClickActionHandler", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        SnsMethodCalculate.markStartTimeMs("initAdTag", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        this.f160401e.setText(" " + view.getResources().getString(R.string.j8o) + " ");
        SnsMethodCalculate.markEndTimeMs("initAdTag", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        SnsMethodCalculate.markStartTimeMs("initDebugFlag", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        try {
            if (pw3.l0.V() && rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_FEED_NEW_SHOW_DEBUG_INT_SYNC, 0) == 1) {
                z17 = true;
            }
            this.P = z17;
        } catch (Exception unused) {
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TimeLineAdView", "initDebugFlag, flag=" + this.P, null);
        SnsMethodCalculate.markEndTimeMs("initDebugFlag", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    @Override // au3.k
    public void a(AdClickActionInfo adClickActionInfo) {
        ADXml aDXml;
        AdClickActionInfo adClickActionInfo2;
        SnsMethodCalculate.markStartTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (adClickActionInfo == null || this.f160403g == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineAdView", "clickActionInfo or adInfoLinkTv is null, can not updateTextTitle", null);
            SnsMethodCalculate.markEndTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            return;
        }
        if (adClickActionInfo.f152821b == 2 && (aDXml = this.f160409m) != null && (adClickActionInfo2 = aDXml.adActionLinkClickInfo) != null && adClickActionInfo2.a()) {
            if (TextUtils.isEmpty(this.f160403g.getText().toString())) {
                this.f160403g.setText(this.B);
            }
            new pw(this.f160403g, this.f160404h, adClickActionInfo.B, adClickActionInfo.A, this.B).execute(new Void[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onUIStateChange", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:805:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:813:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:837:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:843:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:845:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x0977 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r13v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v38, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.tencent.mm.plugin.sns.storage.SnsInfo r46, com.tencent.mm.plugin.sns.storage.ADXml r47, com.tencent.mm.plugin.sns.storage.ADInfo r48, int r49) {
        /*
            Method dump skipped, instructions count: 2733
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.qw.b(com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.plugin.sns.storage.ADXml, com.tencent.mm.plugin.sns.storage.ADInfo, int):void");
    }

    public boolean c() {
        SnsMethodCalculate.markStartTimeMs("isAdInfoLinkTvVisible", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (this.f160402f.getVisibility() == 0) {
            SnsMethodCalculate.markEndTimeMs("isAdInfoLinkTvVisible", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isAdInfoLinkTvVisible", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        return false;
    }

    public final void d(SnsInfo snsInfo, Activity activity) {
        SnsMethodCalculate.markStartTimeMs("refreshAdBrandTopicLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (this.O == null && snsInfo.isValidAdBrandTopicInfo()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "create adBrandTopicLogic", null);
            this.O = new ev3.x(this.f160420x);
        }
        ev3.x xVar = this.O;
        if (xVar != null) {
            View view = this.f160408l;
            boolean z16 = this.H;
            au3.n nVar = this.f160397a;
            xVar.getClass();
            SnsMethodCalculate.markStartTimeMs("bindAdBrandTopicComponent", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicLogic");
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("bindAdBrandTopicComponent", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicLogic");
            } else {
                if (xVar.f224277b == null && snsInfo.isValidAdBrandTopicInfo()) {
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    if (activity instanceof androidx.lifecycle.y) {
                        h0Var.f292782d = activity;
                    }
                    xVar.f224277b = new ev3.w(h0Var, view, z16, nVar, xVar.f224276a);
                    com.tencent.mm.sdk.platformtools.m2.j("AdBrandTopicLogic", "create ad brand topic component", null);
                }
                StringBuilder sb6 = new StringBuilder("refresh ad brand topic component, oldSnsId is ");
                SnsInfo snsInfo2 = xVar.f224278c;
                sb6.append(pw3.x0.t0(snsInfo2 != null ? snsInfo2.field_snsId : 0L));
                sb6.append(", newSnsId is ");
                sb6.append(pw3.x0.t0(snsInfo.field_snsId));
                com.tencent.mm.sdk.platformtools.m2.j("AdBrandTopicLogic", sb6.toString(), null);
                xVar.f224278c = snsInfo;
                ev3.u uVar = xVar.f224277b;
                if (uVar != null) {
                    uVar.f(snsInfo);
                }
                SnsMethodCalculate.markEndTimeMs("bindAdBrandTopicComponent", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicLogic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshAdBrandTopicLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void e(SnsInfo snsInfo, Activity activity) {
        SnsMethodCalculate.markStartTimeMs("refreshAdHighlightBarLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (this.I == null && snsInfo.isValidAdHighLightInfo()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "create adHighlightTagLogic", null);
            this.I = new rv3.n(this.f160420x);
        }
        rv3.n nVar = this.I;
        if (nVar != null) {
            nVar.getClass();
            SnsMethodCalculate.markStartTimeMs("bindAdHighlightTagComponent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagLogic");
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("bindAdHighlightTagComponent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagLogic");
            } else {
                if (nVar.f350166b == null && snsInfo.isValidAdHighLightInfo()) {
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    if (activity instanceof androidx.lifecycle.y) {
                        h0Var.f292782d = activity;
                    }
                    nVar.f350166b = new rv3.m(h0Var, this.f160408l, this.H, nVar.f350165a);
                    com.tencent.mm.sdk.platformtools.m2.j("AdHighlightTagLogic", "create ad highlight tag component", null);
                }
                StringBuilder sb6 = new StringBuilder("refresh ad highlight tag component, oldSnsId is ");
                SnsInfo snsInfo2 = nVar.f350167c;
                sb6.append(pw3.x0.t0(snsInfo2 != null ? snsInfo2.field_snsId : 0L));
                sb6.append(", newSnsId is ");
                sb6.append(pw3.x0.t0(snsInfo.field_snsId));
                com.tencent.mm.sdk.platformtools.m2.j("AdHighlightTagLogic", sb6.toString(), null);
                nVar.f350167c = snsInfo;
                rv3.k kVar = nVar.f350166b;
                if (kVar != null) {
                    kVar.f(snsInfo);
                }
                SnsMethodCalculate.markEndTimeMs("bindAdHighlightTagComponent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagLogic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshAdHighlightBarLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void f(SnsInfo snsInfo, Activity activity) {
        String str;
        String str2;
        String str3;
        String str4;
        SnsMethodCalculate.markStartTimeMs("refreshAdHotDiscussedBarLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (this.L == null && snsInfo.isValidAdHotDiscussedBarInfo()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "create adHotDiscussedBarLogic", null);
            this.L = new rv3.j0(this.f160420x);
        }
        rv3.j0 j0Var = this.L;
        if (j0Var != null) {
            View view = this.f160408l;
            FrameLayout frameLayout = this.F;
            boolean z16 = this.H;
            mt3.a1 a1Var = this.f160421y;
            com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f160398b;
            j0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("bindAdHotDiscussedBarComponent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic");
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("bindAdHotDiscussedBarComponent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic");
                str2 = "refreshAdHotDiscussedBarLogic";
            } else {
                if (j0Var.f350106b == null && snsInfo.isValidAdHotDiscussedBarInfo()) {
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    if (activity instanceof androidx.lifecycle.y) {
                        h0Var.f292782d = activity;
                    }
                    str3 = "AdHotDiscussedBarLogic";
                    str2 = "refreshAdHotDiscussedBarLogic";
                    str4 = "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic";
                    j0Var.f350106b = new rv3.i0(h0Var, view, frameLayout, z16, a1Var, iVar, j0Var.f350105a);
                    com.tencent.mm.sdk.platformtools.m2.j(str3, "create ad hot discussed bar component", null);
                } else {
                    str2 = "refreshAdHotDiscussedBarLogic";
                    str3 = "AdHotDiscussedBarLogic";
                    str4 = "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarLogic";
                }
                StringBuilder sb6 = new StringBuilder("refresh ad hot discussed bar component, oldSnsId is ");
                SnsInfo snsInfo2 = j0Var.f350107c;
                sb6.append(pw3.x0.t0(snsInfo2 != null ? snsInfo2.field_snsId : 0L));
                sb6.append(", newSnsId is ");
                sb6.append(pw3.x0.t0(snsInfo.field_snsId));
                com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
                j0Var.f350107c = snsInfo;
                rv3.f0 f0Var = j0Var.f350106b;
                if (f0Var != null) {
                    f0Var.f(snsInfo);
                }
                SnsMethodCalculate.markEndTimeMs("bindAdHotDiscussedBarComponent", str4);
            }
            str = str2;
        } else {
            str = "refreshAdHotDiscussedBarLogic";
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void g(SnsInfo snsInfo, Activity activity) {
        String str;
        SnsMethodCalculate.markStartTimeMs("refreshAdPAGGeneralLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (this.M == null && snsInfo.isValidGeneralPAGInfo()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "create adGeneralPAGLogic", null);
            this.M = new com.tencent.mm.plugin.sns.ad.widget.adpag.c(this.f160420x);
        }
        com.tencent.mm.plugin.sns.ad.widget.adpag.c cVar = this.M;
        if (cVar != null) {
            View view = this.f160408l;
            boolean z16 = this.H;
            mt3.a1 a1Var = this.f160421y;
            au3.n nVar = this.f160397a;
            cVar.getClass();
            SnsMethodCalculate.markStartTimeMs("bindAdPAGGeneralComponent", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdGeneralPAGLogic");
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("bindAdPAGGeneralComponent", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdGeneralPAGLogic");
            } else {
                if (cVar.f153566b == null && snsInfo.isValidGeneralPAGInfo()) {
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    if (activity instanceof androidx.lifecycle.y) {
                        h0Var.f292782d = activity;
                    }
                    str = "AdGeneralPAGLogic";
                    cVar.f153566b = new com.tencent.mm.plugin.sns.ad.widget.adpag.b(h0Var, view, z16, a1Var, nVar, cVar.f153565a);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "create ad pag bar component", null);
                } else {
                    str = "AdGeneralPAGLogic";
                }
                StringBuilder sb6 = new StringBuilder("refresh ad pag bar component, oldSnsId is ");
                SnsInfo snsInfo2 = cVar.f153567c;
                sb6.append(pw3.x0.t0(snsInfo2 != null ? snsInfo2.field_snsId : 0L));
                sb6.append(", newSnsId is ");
                sb6.append(pw3.x0.t0(snsInfo.field_snsId));
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                cVar.f153567c = snsInfo;
                com.tencent.mm.plugin.sns.ad.widget.adpag.y yVar = cVar.f153566b;
                if (yVar != null) {
                    yVar.f(snsInfo);
                }
                SnsMethodCalculate.markEndTimeMs("bindAdPAGGeneralComponent", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdGeneralPAGLogic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshAdPAGGeneralLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void h(SnsInfo snsInfo, Activity activity) {
        String str;
        SnsMethodCalculate.markStartTimeMs("refreshAdSingleProductLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (this.N == null && snsInfo.isValidSingleProductInfo()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "create adSingleProductLogic", null);
            this.N = new dv3.v(this.f160420x);
        }
        dv3.v vVar = this.N;
        if (vVar != null) {
            View view = this.f160408l;
            boolean z16 = this.H;
            mt3.a1 a1Var = this.f160421y;
            au3.n nVar = this.f160397a;
            vVar.getClass();
            SnsMethodCalculate.markStartTimeMs("bindAdSingleProductComponent", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic");
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("bindAdSingleProductComponent", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic");
            } else {
                if (vVar.f216531b == null && snsInfo.isValidGeneralPAGInfo()) {
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    if (activity instanceof androidx.lifecycle.y) {
                        h0Var.f292782d = activity;
                    }
                    str = "AdSingleProductLogic";
                    vVar.f216531b = new dv3.u(h0Var, view, z16, a1Var, nVar, vVar.f216530a);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "create ad single product bar component", null);
                } else {
                    str = "AdSingleProductLogic";
                }
                StringBuilder sb6 = new StringBuilder("refresh ad single product bar component, oldSnsId is ");
                SnsInfo snsInfo2 = vVar.f216532c;
                sb6.append(pw3.x0.t0(snsInfo2 != null ? snsInfo2.field_snsId : 0L));
                sb6.append(", newSnsId is ");
                sb6.append(pw3.x0.t0(snsInfo.field_snsId));
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                vVar.f216532c = snsInfo;
                dv3.t tVar = vVar.f216531b;
                if (tVar != null) {
                    tVar.f(snsInfo);
                }
                SnsMethodCalculate.markEndTimeMs("bindAdSingleProductComponent", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductLogic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshAdSingleProductLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void i(SnsInfo snsInfo, Activity activity) {
        String str;
        SnsMethodCalculate.markStartTimeMs("refreshAdStateSettingBarLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (this.f160396J == null && snsInfo.isValidAdStateSettingBarInfo()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "create adStateSettingBarLogic", null);
            this.f160396J = new rv3.o1(this.f160420x);
        }
        rv3.o1 o1Var = this.f160396J;
        if (o1Var != null) {
            View view = this.f160408l;
            boolean z16 = this.H;
            mt3.a1 a1Var = this.f160421y;
            au3.n nVar = this.f160397a;
            o1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("bindAdStateSettingBarComponent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarLogic");
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("bindAdStateSettingBarComponent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarLogic");
            } else {
                if (o1Var.f350172b == null && snsInfo.isValidAdStateSettingBarInfo()) {
                    kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                    if (activity instanceof androidx.lifecycle.y) {
                        h0Var.f292782d = activity;
                    }
                    str = "AdStateSettingBarLogic";
                    o1Var.f350172b = new rv3.n1(h0Var, view, z16, a1Var, nVar, o1Var.f350171a);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "create ad state setting bar component", null);
                } else {
                    str = "AdStateSettingBarLogic";
                }
                StringBuilder sb6 = new StringBuilder("refresh ad ad state setting bar component, oldSnsId is ");
                SnsInfo snsInfo2 = o1Var.f350173c;
                sb6.append(pw3.x0.t0(snsInfo2 != null ? snsInfo2.field_snsId : 0L));
                sb6.append(", newSnsId is ");
                sb6.append(pw3.x0.t0(snsInfo.field_snsId));
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                o1Var.f350173c = snsInfo;
                rv3.k1 k1Var = o1Var.f350172b;
                if (k1Var != null) {
                    k1Var.f(snsInfo);
                }
                SnsMethodCalculate.markEndTimeMs("bindAdStateSettingBarComponent", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarLogic");
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshAdStateSettingBarLogic", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void j(ADXml aDXml, Context context) {
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("refreshSpaceView", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (aDXml == null || context == null || (frameLayout = this.G) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineAdView", "refreshSpaceView, params error", null);
            SnsMethodCalculate.markEndTimeMs("refreshSpaceView", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            return;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        com.tencent.mm.plugin.sns.storage.n nVar = aDXml.adFullCardInfo;
        if (nVar == null || nVar.f156334h <= 0.0f) {
            k();
        } else {
            layoutParams.height = (int) (pw3.l0.u("MicroMsg.TimeLineAdView", context, this.f160420x, this.H) * aDXml.adFullCardInfo.f156334h);
            this.G.setLayoutParams(layoutParams);
            this.G.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("refreshSpaceView", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void k() {
        SnsMethodCalculate.markStartTimeMs("resetAdSpaceViewUI", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        FrameLayout frameLayout = this.G;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = -2;
                this.G.setLayoutParams(layoutParams);
            }
            this.G.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("resetAdSpaceViewUI", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void l(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("resizeLBSLayout", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        View view = this.f160408l;
        if (view == null || this.f160401e == null) {
            SnsMethodCalculate.markEndTimeMs("resizeLBSLayout", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            return;
        }
        Context context = view.getContext();
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("resizeLBSLayout", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f160401e.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            if (z16) {
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = is4.a.b(context, 2);
            } else {
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = is4.a.b(context, 8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("resizeLBSLayout", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public void m(int i16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("sendLabelViewVisibilityEvent", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (snsInfo != null) {
            try {
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineAdView", "sendLabelViewVisibilityEvent exp is " + th6, null);
            }
            if (snsInfo.isShakeAd()) {
                if (!pw3.l0.O(this.f160422z, snsInfo)) {
                    SnsAdInteractionEvent snsAdInteractionEvent = new SnsAdInteractionEvent();
                    dl.zu zuVar = snsAdInteractionEvent.f52133g;
                    zuVar.f214781a = i16;
                    zuVar.f214782b = snsInfo.field_snsId;
                    snsAdInteractionEvent.e();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "sendVisibilityEvent, interactionLabelView visibility is " + i16 + ", interactionLabelView snsId is " + pw3.x0.t0(zuVar.f214782b), null);
                    this.f160422z = snsInfo;
                }
                SnsMethodCalculate.markEndTimeMs("sendLabelViewVisibilityEvent", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("sendLabelViewVisibilityEvent", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public void n(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("setAdTitleTag", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        this.f160402f.setTag(R.id.n4g, this);
        this.f160402f.setTag(obj);
        this.f160401e.setTag(obj2);
        View view = this.f160406j;
        if (view != null) {
            view.setTag(obj2);
        }
        LinearLayout linearLayout = this.f160400d;
        if (linearLayout != null) {
            linearLayout.setTag(obj2);
        }
        SnsMethodCalculate.markEndTimeMs("setAdTitleTag", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public void o(com.tencent.mm.plugin.sns.ui.listener.i iVar) {
        SnsMethodCalculate.markStartTimeMs("setOnClickListener", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        this.f160398b = iVar;
        this.f160402f.setOnClickListener(iVar.f159814v);
        LinearLayout linearLayout = this.f160400d;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(iVar.K);
        }
        SnsMethodCalculate.markStartTimeMs("isFeedbackAccessibilityProtectionEnable", "com.tencent.mm.plugin.sns.ad.utils.AdAccessibilityProtectionHelper");
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var == null) {
            SnsMethodCalculate.markEndTimeMs("isFeedbackAccessibilityProtectionEnable", "com.tencent.mm.plugin.sns.ad.utils.AdAccessibilityProtectionHelper");
        } else {
            int iSa = ((oy1.e) e0Var).sa(iw1.c0.clicfg_sns_ad_feedback_accessibility_protection_enable_switch, 0);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.FeedbackProtection", "feed back accessibility protection switch: the switch value is " + iSa, null);
            z = iSa > 0;
            SnsMethodCalculate.markEndTimeMs("isFeedbackAccessibilityProtectionEnable", "com.tencent.mm.plugin.sns.ad.utils.AdAccessibilityProtectionHelper");
        }
        if (z) {
            bv3.a.a(this.f160401e);
            bv3.a.a(this.f160406j);
            bv3.a.a(this.f160400d);
        }
        SnsMethodCalculate.markEndTimeMs("setOnClickListener", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public void p(int i16) {
        com.tencent.mm.plugin.sns.ad.widget.living.b0 b0Var;
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        ADXml aDXml = this.f160409m;
        if (aDXml == null || !(aDXml.adActionLinkHidden == 1 || aDXml.isDynamicAD())) {
            View view = this.f160402f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f160402f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f160401e.setVisibility(i16);
        View view3 = this.f160406j;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(i16));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LinearLayout linearLayout = this.f160400d;
        if (linearLayout != null) {
            linearLayout.setVisibility(i16);
        }
        ADInfo aDInfo = this.f160410n;
        if (aDInfo == null || com.tencent.mm.sdk.platformtools.x8.K0(aDInfo.adActionPOIName)) {
            View view4 = this.f160407k;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l(false);
        } else {
            View view5 = this.f160407k;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(Integer.valueOf(i16));
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l(i16 == 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "timelineAdView setVisibility, visible is " + i16, null);
        if (i16 == 8) {
            SnsMethodCalculate.markStartTimeMs("resetOtherComponent", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
            try {
                boolean z16 = true;
                boolean z17 = pw3.l0.l0(iw1.c0.clicfg_sns_ad_disable_reset_ui_bidding_ad, 0) == 1;
                boolean z18 = pw3.l0.l0(iw1.c0.clicfg_sns_ad_disable_reset_ui_living_icon_ad, 0) == 1;
                if (pw3.l0.l0(iw1.c0.clicfg_sns_ad_disable_reset_ui_contract_ad, 0) != 1) {
                    z16 = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "resetOtherComponent, disableBiddingAdResetUI is " + z17 + ", disableLivingAdResetUI is " + z18 + ", disableContractAdResetUI is " + z16, null);
                if (!z17) {
                    gv3.j jVar = this.C;
                    if (jVar != null) {
                        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic");
                        com.tencent.mm.sdk.platformtools.m2.j("AdWxaGameGiftTagLogic", "adWxaGameGiftTagLogic, from not ad to resetUI", null);
                        gv3.h hVar = jVar.f256415b;
                        if (hVar != null) {
                            SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
                            FrameLayout frameLayout = hVar.f256409s;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagComponent");
                        }
                        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic");
                    }
                    SnsAdConsultBarView snsAdConsultBarView = this.E;
                    if (snsAdConsultBarView != null) {
                        snsAdConsultBarView.setVisibility(8);
                    }
                }
                if (!z18 && (b0Var = this.K) != null) {
                    SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic");
                    com.tencent.mm.sdk.platformtools.m2.j("AdNickNameLivingLogic", "adNickNameLivingLogic, from not ad to resetUI", null);
                    com.tencent.mm.plugin.sns.ad.widget.living.z zVar = b0Var.f153909b;
                    if (zVar != null) {
                        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
                        LinearLayout linearLayoutX = zVar.x();
                        if (linearLayoutX != null) {
                            linearLayoutX.setVisibility(8);
                        }
                        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
                    }
                    SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic");
                }
                if (!z16) {
                    FrameLayout frameLayout2 = this.F;
                    if (frameLayout2 != null) {
                        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdBarContainerHelper");
                        bv3.y0.c(frameLayout2);
                        bv3.y0.o(frameLayout2, false);
                        com.tencent.mm.sdk.platformtools.m2.j("AdBarContainerHelper", "resetUI", null);
                        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdBarContainerHelper");
                    }
                    RoundedCornerFrameLayout roundedCornerFrameLayout = this.f160413q;
                    if (roundedCornerFrameLayout != null) {
                        roundedCornerFrameLayout.setVisibility(8);
                    }
                    SnsAdInteractionLabelView snsAdInteractionLabelView = this.f160416t;
                    if (snsAdInteractionLabelView != null) {
                        snsAdInteractionLabelView.setVisibility(8);
                    }
                    SnsAdInteractionTagView snsAdInteractionTagView = this.f160418v;
                    if (snsAdInteractionTagView != null) {
                        snsAdInteractionTagView.setVisibility(8);
                    }
                    rv3.n nVar = this.I;
                    if (nVar != null) {
                        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagLogic");
                        com.tencent.mm.sdk.platformtools.m2.j("AdHighlightTagLogic", "adHighlightTagLogic, from not ad to resetUI", null);
                        rv3.k kVar = nVar.f350166b;
                        if (kVar != null) {
                            SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
                            FrameLayout frameLayout3 = kVar.f350113s;
                            if (frameLayout3 != null) {
                                frameLayout3.setVisibility(8);
                            }
                            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
                        }
                        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagLogic");
                    }
                    rv3.o1 o1Var = this.f160396J;
                    if (o1Var != null) {
                        o1Var.a();
                    }
                    com.tencent.mm.plugin.sns.ad.widget.adpag.c cVar = this.M;
                    if (cVar != null) {
                        cVar.a();
                    }
                    dv3.v vVar = this.N;
                    if (vVar != null) {
                        vVar.a();
                    }
                    ev3.x xVar = this.O;
                    if (xVar != null) {
                        xVar.a();
                    }
                    k();
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineAdView", "resetOtherComponent, exp is " + th6, null);
            }
            SnsMethodCalculate.markEndTimeMs("resetOtherComponent", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        }
        q();
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }

    public final void q() {
        View view;
        SnsMethodCalculate.markStartTimeMs("showDebugView", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        if (this.P && (view = this.f160402f) != null && this.f160404h != null && this.f160405i != null && this.f160403g != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "showDebugView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/TimeLineAdView", "showDebugView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f160404h.setVisibility(8);
            this.f160405i.setVisibility(8);
            this.f160403g.setBackgroundColor(Color.parseColor("#eeeeee"));
        }
        SnsMethodCalculate.markEndTimeMs("showDebugView", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
    }
}
