package com.tencent.mm.plugin.sns.ad.widget.adpag;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bv3.y0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.AdFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import mt3.a1;
import pw3.l0;
import pw3.x0;

/* loaded from: classes4.dex */
public abstract class y extends com.tencent.mm.plugin.sns.ui.widget.l {
    public FrameLayout A;
    public FrameLayout B;
    public SnsInfo C;
    public a D;
    public float E;
    public Context F;
    public final p G;
    public final r H;

    /* renamed from: o, reason: collision with root package name */
    public final View f153598o;

    /* renamed from: p, reason: collision with root package name */
    public final int f153599p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f153600q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f153601r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f153602s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f153603t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f153604u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f153605v;

    /* renamed from: w, reason: collision with root package name */
    public MMPAGView f153606w;

    /* renamed from: x, reason: collision with root package name */
    public final Handler f153607x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f153608y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f153609z;

    public y(String str, androidx.lifecycle.y yVar, View view, int i16, boolean z16, a1 a1Var, au3.n nVar) {
        super(str, yVar, view);
        this.f153598o = view;
        this.f153599p = i16;
        this.f153600q = z16;
        this.f153601r = oh5.h.a(new t(this));
        this.f153602s = oh5.h.a(new s(this));
        this.f153603t = oh5.h.a(new o(this));
        this.f153604u = oh5.h.a(new u(this));
        this.f153605v = oh5.h.a(new v(this));
        this.f153607x = new Handler(Looper.getMainLooper());
        this.G = new p(this);
        this.H = new r(this);
    }

    public static final /* synthetic */ FrameLayout A(y yVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMSnsAdGeneralPAGContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        FrameLayout frameLayout = yVar.A;
        SnsMethodCalculate.markEndTimeMs("access$getMSnsAdGeneralPAGContainer$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        return frameLayout;
    }

    public static final /* synthetic */ a x(y yVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMAdBarPAGContainerInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        a aVar = yVar.D;
        SnsMethodCalculate.markEndTimeMs("access$getMAdBarPAGContainerInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        return aVar;
    }

    public static final LinearLayout y(y yVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMImagesKeeperLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        yVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMImagesKeeperLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        LinearLayout linearLayout = (LinearLayout) ((oh5.n) yVar.f153603t).getValue();
        SnsMethodCalculate.markEndTimeMs("getMImagesKeeperLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMImagesKeeperLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        return linearLayout;
    }

    public static final /* synthetic */ ImageView z(y yVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMPagThumb", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        ImageView imageViewB = yVar.B();
        SnsMethodCalculate.markEndTimeMs("access$getMPagThumb", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        return imageViewB;
    }

    public final ImageView B() {
        SnsMethodCalculate.markStartTimeMs("getMPagThumb", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        ImageView imageView = (ImageView) ((oh5.n) this.f153602s).getValue();
        SnsMethodCalculate.markEndTimeMs("getMPagThumb", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        return imageView;
    }

    public final AdFrameLayout C() {
        SnsMethodCalculate.markStartTimeMs("getMSnsAdBreakContainer", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        AdFrameLayout adFrameLayout = (AdFrameLayout) ((oh5.n) this.f153601r).getValue();
        SnsMethodCalculate.markEndTimeMs("getMSnsAdBreakContainer", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        return adFrameLayout;
    }

    public final void D() {
        SnsMethodCalculate.markStartTimeMs("resetAndRemovePAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        String strJ = j();
        try {
            MMPAGView mMPAGView = this.f153606w;
            if (mMPAGView != null) {
                y0.h(mMPAGView);
                MMPAGView mMPAGView2 = this.f153606w;
                this.f153606w = null;
                if (mMPAGView2 != null) {
                    mMPAGView2.i(this.H);
                    mMPAGView2.j(this.G);
                    mMPAGView2.post(new x(this, mMPAGView2));
                }
                m2.j(j(), "resetAndRemovePAGView success", null);
            } else {
                m2.s(j(), "resetAndRemovePAGView, pagView is not created", null);
            }
        } catch (Throwable th6) {
            pw3.p.c(strJ, th6);
        }
        SnsMethodCalculate.markEndTimeMs("resetAndRemovePAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        Context context;
        z zVar;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        kotlin.jvm.internal.o.g(model, "model");
        View view = this.f153598o;
        if (view == null || (context = view.getContext()) == null) {
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        } else {
            this.F = context;
            if (!this.f153609z) {
                SnsMethodCalculate.markStartTimeMs("getMSnsAdGeneralPAGContainerStub", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                ViewStub viewStub = (ViewStub) ((oh5.n) this.f153604u).getValue();
                SnsMethodCalculate.markEndTimeMs("getMSnsAdGeneralPAGContainerStub", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                View viewG = y0.g(viewStub);
                this.A = viewG instanceof FrameLayout ? (FrameLayout) viewG : null;
                SnsMethodCalculate.markStartTimeMs("getMSnsAdGeneralPAGSpaceStub", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                ViewStub viewStub2 = (ViewStub) ((oh5.n) this.f153605v).getValue();
                SnsMethodCalculate.markEndTimeMs("getMSnsAdGeneralPAGSpaceStub", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                View viewG2 = y0.g(viewStub2);
                this.B = viewG2 instanceof FrameLayout ? (FrameLayout) viewG2 : null;
                this.f153609z = true;
            }
            m2.j(j(), "bindComponentModel, snsId is " + x0.t0(model.field_snsId) + ", isSame is " + z16, null);
            this.C = model;
            a aVar = model.getAdXml().adBarPAGContainerInfo;
            if (aVar == null) {
                SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
            } else {
                this.D = aVar;
                this.E = l0.u(j(), this.F, this.f153599p, this.f153600q);
                AdFrameLayout adFrameLayoutC = C();
                if (adFrameLayoutC != null) {
                    adFrameLayoutC.setVisibility(0);
                }
                FrameLayout frameLayout = this.A;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                FrameLayout frameLayout2 = this.B;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                ImageView imageViewB = B();
                if (imageViewB != null) {
                    imageViewB.setVisibility(0);
                }
                FrameLayout frameLayout3 = this.A;
                if (frameLayout3 != null) {
                    frameLayout3.setAlpha(1.0f);
                }
                a aVar2 = this.D;
                bv3.m.a((aVar2 == null || (zVar = aVar2.f153564d) == null) ? null : zVar.b(), B());
                SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                c(new i(this, view));
                SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                SnsMethodCalculate.markStartTimeMs("handleInteractType", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                kotlinx.coroutines.x0 x0VarH = h();
                if (x0VarH != null) {
                    o0 o0Var = p1.f293214a;
                    kotlinx.coroutines.l.d(x0VarH, ((yk5.a) b0.f293133a).f437514h, null, new n(model, this, null), 2, null);
                }
                SnsMethodCalculate.markEndTimeMs("handleInteractType", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
            }
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        super.u((SnsInfo) obj);
        m2.j(j(), "resetComponentState", null);
        FrameLayout frameLayout = this.A;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.B;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        this.f153607x.removeCallbacksAndMessages(null);
        this.f153608y = false;
        D();
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
    }
}
