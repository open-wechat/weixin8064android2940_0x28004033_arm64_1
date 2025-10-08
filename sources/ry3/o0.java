package ry3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.List;
import mt3.a1;
import nr3.z2;
import su3.b1;

/* loaded from: classes4.dex */
public class o0 extends v implements vv3.i, vv3.h, mt3.i0 {
    public ViewGroup A;
    public ViewGroup B;
    public su3.z C;
    public vv3.k D;
    public au3.n E;
    public ViewStub F;
    public Point G;
    public zv3.g H;
    public FrameLayout I;
    public View L;
    public su3.d0 M;

    /* renamed from: p, reason: collision with root package name */
    public Context f350746p;

    /* renamed from: q, reason: collision with root package name */
    public View f350747q;

    /* renamed from: r, reason: collision with root package name */
    public int f350748r;

    /* renamed from: s, reason: collision with root package name */
    public RoundedCornerFrameLayout f350749s;

    /* renamed from: t, reason: collision with root package name */
    public AdSlideRecyclerView f350750t;

    /* renamed from: u, reason: collision with root package name */
    public CardLayoutManager f350751u;

    /* renamed from: v, reason: collision with root package name */
    public final a1 f350752v;

    /* renamed from: x, reason: collision with root package name */
    public b1 f350754x;

    /* renamed from: y, reason: collision with root package name */
    public final su3.b0 f350755y;

    /* renamed from: z, reason: collision with root package name */
    public au3.n f350756z;

    /* renamed from: w, reason: collision with root package name */
    public final av3.i f350753w = new av3.i();

    /* renamed from: J, reason: collision with root package name */
    public final Rect f350745J = new Rect();
    public final Point K = new Point();
    public final int[] N = new int[2];
    public final int[] P = new int[2];
    public final int[] Q = new int[2];
    public final int[] R = new int[2];
    public final zv3.a S = new m0(this);

    public o0(TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, a1 a1Var) {
        this.f350791d = timeLineObject;
        this.f350792e = snsInfo;
        this.f350798n = iVar;
        this.f350752v = a1Var;
        this.f350755y = new su3.b0(2);
    }

    public static /* synthetic */ int[] l(o0 o0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        int[] iArr = o0Var.N;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        return iArr;
    }

    public static /* synthetic */ Rect m(o0 o0Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        Rect rect = o0Var.f350745J;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        return rect;
    }

    public static /* synthetic */ int[] n(o0 o0Var) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        int[] iArr = o0Var.P;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        return iArr;
    }

    public static /* synthetic */ int[] o(o0 o0Var) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        int[] iArr = o0Var.Q;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        return iArr;
    }

    public static /* synthetic */ int[] p(o0 o0Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        int[] iArr = o0Var.R;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        return iArr;
    }

    @Override // vv3.h
    public void a(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemActionBtnClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        try {
            su3.b0 b0Var = this.f350755y;
            if (b0Var != null) {
                SnsMethodCalculate.markStartTimeMs("updateItemDataBtnClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                su3.a0 a0VarD = b0Var.d(i16);
                if (a0VarD != null) {
                    a0VarD.f359035f++;
                }
                SnsMethodCalculate.markEndTimeMs("updateItemDataBtnClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onItemActionBtnClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }

    @Override // vv3.i
    public void b(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        try {
            q(view, this.f350792e, i16);
            su3.b0 b0Var = this.f350755y;
            if (b0Var != null) {
                SnsMethodCalculate.markStartTimeMs("updateItemDataClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                su3.a0 a0VarD = b0Var.d(i16);
                if (a0VarD != null) {
                    a0VarD.f359034e++;
                }
                SnsMethodCalculate.markEndTimeMs("updateItemDataClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }

    @Override // mt3.i0
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        try {
            SnsInfo snsInfo = this.f350792e;
            if (snsInfo != null) {
                String strV = pw3.x0.V(snsInfo);
                if (!TextUtils.isEmpty(strV) && strV.equals(str)) {
                    bv3.t0.a(this.f350755y);
                }
            }
            su3.d0 d0Var = this.M;
            if (d0Var != null) {
                d0Var.c();
            }
            b1 b1Var = this.f350754x;
            if (b1Var != null) {
                SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                b1Var.f359069k.removeCallbacksAndMessages(null);
                SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markStartTimeMs("reportTouchDuration", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        try {
            ADXml adXml = this.f350792e.getAdXml();
            boolean z16 = (adXml == null || adXml.touchParticleAnimConfig == null || this.I == null) ? false : true;
            int totalTouchDuration = (int) this.f350750t.getTotalTouchDuration();
            int totalTouchCount = this.f350750t.getTotalTouchCount();
            AdSlideRecyclerView adSlideRecyclerView = this.f350750t;
            adSlideRecyclerView.getClass();
            SnsMethodCalculate.markStartTimeMs("resetTouchReportData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
            m2.j("AdSlideRecyclerView", "reset", null);
            adSlideRecyclerView.V1 = 0L;
            adSlideRecyclerView.X1 = 0L;
            adSlideRecyclerView.W1 = 0;
            SnsMethodCalculate.markEndTimeMs("resetTouchReportData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
            bv3.t0.a(new su3.v(this.f350792e, 2, totalTouchDuration, totalTouchCount, z16));
        } catch (Throwable th6) {
            m2.e("SnsAd.SlideFullCardDetailItem", "reportTouchDuration, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportTouchDuration", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }

    @Override // ry3.v
    public void d(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        try {
            s(view, view2);
        } catch (Throwable unused) {
            m2.e("SnsAd.SlideFullCardDetailItem", "the init view failed", null);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }

    @Override // vv3.h
    public void f(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemProductClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        su3.b0 b0Var = this.f350755y;
        if (b0Var != null) {
            SnsMethodCalculate.markStartTimeMs("updateItemDataProductClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            su3.a0 a0VarD = b0Var.d(i16);
            if (a0VarD != null) {
                a0VarD.f359043n++;
            }
            SnsMethodCalculate.markEndTimeMs("updateItemDataProductClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        }
        SnsMethodCalculate.markEndTimeMs("onItemProductClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }

    @Override // ry3.v
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        try {
            super.g();
            b1 b1Var = this.f350754x;
            if (b1Var != null) {
                SnsMethodCalculate.markStartTimeMs("pausePlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                b1Var.f359060b = false;
                av3.i iVar = b1Var.f359061c;
                if (iVar != null) {
                    try {
                        iVar.d();
                    } catch (Throwable unused) {
                    }
                }
                SnsMethodCalculate.markEndTimeMs("pausePlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            }
            CardLayoutManager cardLayoutManager = this.f350751u;
            if (cardLayoutManager != null) {
                cardLayoutManager.o();
            }
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }

    @Override // ry3.v
    public void j() {
        b1 b1Var;
        SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        try {
            uq3.x0 x0Var = this.f350792e.getAdXml().adSliderFullCardInfo;
            if (uq3.w0.d(this.f350792e) && this.M == null) {
                this.M = new su3.d0(this.f350746p, r(), this.f350749s, this.f350796i, this.f350752v, this.f350756z, this.f350750t, this);
            }
            su3.d0 d0Var = this.M;
            if (d0Var != null && (b1Var = this.f350754x) != null) {
                SnsMethodCalculate.markStartTimeMs("setSlideFullCardBreakFrameLogic", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                b1Var.f359065g = d0Var;
                SnsMethodCalculate.markEndTimeMs("setSlideFullCardBreakFrameLogic", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                this.M.a(this.f350792e);
            }
            if (x0Var != null && x0Var.overSlideJumpInfo != null) {
                if (this.E == null) {
                    this.E = new au3.n(this.f350746p, r(), this.f350752v, null, null);
                }
                if (this.C == null) {
                    su3.c0 c0Var = new su3.c0();
                    c0Var.f359072a = this.f350750t;
                    c0Var.f359073b = this.F;
                    c0Var.f359074c = this.f350754x;
                    c0Var.f359075d = this.f350751u;
                    c0Var.f359076e = this.D;
                    c0Var.f359077f = this.E;
                    c0Var.f359078g = this.f350755y;
                    c0Var.f359079h = this.G;
                    c0Var.f359080i = this.f350748r;
                    this.C = new su3.z(this.f350746p, c0Var);
                }
            }
            su3.z zVar = this.C;
            if (zVar != null) {
                zVar.d(this.f350792e, x0Var);
            }
            su3.t0.a(this.f350747q, this.A, this.B, null, this.f350748r, r());
            if (this.f350754x != null) {
                z2.f313937a.h(this.f350792e);
                this.f350754x.l(this.f350751u);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }

    public void q(View view, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        if (snsInfo == null || snsInfo.getAdXml() == null || snsInfo.getAdXml().adSliderFullCardInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            return;
        }
        uq3.x0 x0Var = snsInfo.getAdXml().adSliderFullCardInfo;
        List<uq3.u0> list = x0Var.resInfoList;
        if (list == null || list.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            return;
        }
        uq3.u0 u0Var = x0Var.resInfoList.get(i16);
        if (u0Var == null || u0Var.clickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            return;
        }
        int iA = x0Var.a(i16);
        AdClickActionInfo adClickActionInfo = u0Var.clickActionInfo;
        adClickActionInfo.f152819a = 3;
        this.f350756z.p(adClickActionInfo, snsInfo, iA);
        this.f350756z.k(view);
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }

    public final int r() {
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        a1 a1Var = this.f350752v;
        if (a1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            return 1;
        }
        int i16 = a1Var.f306594j;
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        return i16;
    }

    public void s(View view, View view2) {
        SnsInfo snsInfo;
        zv3.f fVar;
        FrameLayout frameLayout;
        View view3;
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("initViewInternal", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        if (view == null || (snsInfo = this.f350792e) == null || snsInfo.getAdXml() == null) {
            m2.s("SnsAd.SlideFullCardDetailItem", "the content view is null??? the init view can't complete!!!!", null);
            SnsMethodCalculate.markEndTimeMs("initViewInternal", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            return;
        }
        uq3.x0 x0Var = this.f350792e.getAdXml().adSliderFullCardInfo;
        if (x0Var == null) {
            m2.s("SnsAd.SlideFullCardDetailItem", "the adSliderFullCardInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("initViewInternal", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            return;
        }
        su3.b0 b0Var = this.f350755y;
        if (b0Var != null) {
            b0Var.e(this.f350792e, r(), x0Var);
        }
        this.f350747q = view;
        this.f350746p = view.getContext();
        this.f350749s = (RoundedCornerFrameLayout) view.findViewById(R.id.n5p);
        this.f350750t = (AdSlideRecyclerView) view.findViewById(R.id.n5o);
        this.F = (ViewStub) view.findViewById(R.id.qpg);
        this.A = (ViewGroup) this.f350796i.findViewById(R.id.n_6);
        this.B = (ViewGroup) this.f350796i.findViewById(R.id.afc);
        this.L = this.f350796i.findViewById(R.id.f39407kq);
        if (this.f350750t != null) {
            this.f350748r = su3.t0.c(this.f350746p, r(), this.f350799o);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin += is4.a.b(this.f350746p, 8);
                view.setLayoutParams(layoutParams2);
            }
            this.f350750t.setHasFixedSize(true);
            this.f350751u = new CardLayoutManager(this.f350750t);
            b1 b1Var = new b1(this.f350753w, b0Var, r());
            this.f350754x = b1Var;
            SnsInfo snsInfo2 = this.f350792e;
            SnsMethodCalculate.markStartTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            b1Var.f359062d = snsInfo2;
            SnsMethodCalculate.markEndTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            vv3.k kVar = new vv3.k(is4.a.b(this.f350746p, 12), is4.a.b(this.f350746p, 8));
            this.D = kVar;
            this.f350751u.A(kVar);
            this.f350751u.B(this.f350754x);
            CardLayoutManager cardLayoutManager = this.f350751u;
            int iR = r();
            cardLayoutManager.getClass();
            SnsMethodCalculate.markStartTimeMs("setSource", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            cardLayoutManager.f154012y = iR;
            SnsMethodCalculate.markEndTimeMs("setSource", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            this.f350750t.setLayoutManager(this.f350751u);
            this.f350756z = new au3.n(this.f350746p, r(), this.f350752v, null, new n0(this));
            su3.x0 x0Var2 = new su3.x0(this.f350750t, this.f350792e, new au3.n(this.f350746p, r(), this.f350752v, null, new n0(this)));
            x0Var2.w(this.f350748r);
            SnsMethodCalculate.markStartTimeMs("getItemMaterialSize", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            Point point = new Point(x0Var2.f359206n, x0Var2.f359207o);
            SnsMethodCalculate.markEndTimeMs("getItemMaterialSize", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            this.G = point;
            x0Var2.setHasStableIds(true);
            SnsMethodCalculate.markStartTimeMs("setItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            x0Var2.f359203h = this;
            SnsMethodCalculate.markEndTimeMs("setItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            SnsMethodCalculate.markStartTimeMs("setItemActionBtnClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            x0Var2.f359204i = this;
            SnsMethodCalculate.markEndTimeMs("setItemActionBtnClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter");
            this.f350750t.setAdapter(x0Var2);
        }
        SnsMethodCalculate.markStartTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        a1 a1Var = this.f350752v;
        if (a1Var != null) {
            String strV = pw3.x0.V(this.f350792e);
            if (!TextUtils.isEmpty(strV) && !"0".equals(strV)) {
                a1Var.a(strV, this);
            }
        }
        SnsMethodCalculate.markEndTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        try {
            ADXml adXml = this.f350792e.getAdXml();
            if (adXml == null || adXml.touchParticleAnimConfig == null) {
                this.f350750t.setTouchEventProxy(null);
                fVar = null;
            } else {
                if (this.I == null && (view3 = this.f350797m) != null && (viewStub = (ViewStub) view3.findViewById(R.id.f39376jv)) != null) {
                    this.I = (FrameLayout) viewStub.inflate();
                }
                if (this.H == null && (frameLayout = this.I) != null) {
                    this.H = new zv3.g(this.f350746p, frameLayout, this.S, 2);
                }
                fVar = adXml.touchParticleAnimConfig;
                this.f350750t.setTouchEventProxy(this.H);
            }
            zv3.g gVar = this.H;
            if (gVar != null) {
                gVar.b(fVar);
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.SlideFullCardDetailItem", "touch anim exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initViewInternal", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
    }
}
