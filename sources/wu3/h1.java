package wu3;

import android.animation.Animator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import wq4.q84;

/* loaded from: classes4.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final t f417387a;

    /* renamed from: b, reason: collision with root package name */
    public final z0 f417388b;

    /* renamed from: c, reason: collision with root package name */
    public final v0 f417389c;

    /* renamed from: d, reason: collision with root package name */
    public final RoundedCornerFrameLayout f417390d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f417391e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f417392f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f417393g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f417394h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f417395i;

    /* renamed from: j, reason: collision with root package name */
    public di5.a f417396j;

    /* renamed from: k, reason: collision with root package name */
    public final int f417397k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f417398l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f417399m;

    /* renamed from: n, reason: collision with root package name */
    public SnsInfo f417400n;

    /* renamed from: o, reason: collision with root package name */
    public l f417401o;

    /* renamed from: p, reason: collision with root package name */
    public s f417402p;

    /* renamed from: q, reason: collision with root package name */
    public int f417403q;

    /* renamed from: r, reason: collision with root package name */
    public final e4 f417404r;

    /* renamed from: s, reason: collision with root package name */
    public final di5.p f417405s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f417406t;

    public h1(t mLookbookContext, z0 mVideoPlayManager, v0 mAdLookbookStatistic) {
        kotlin.jvm.internal.o.g(mLookbookContext, "mLookbookContext");
        kotlin.jvm.internal.o.g(mVideoPlayManager, "mVideoPlayManager");
        kotlin.jvm.internal.o.g(mAdLookbookStatistic, "mAdLookbookStatistic");
        this.f417387a = mLookbookContext;
        this.f417388b = mVideoPlayManager;
        this.f417389c = mAdLookbookStatistic;
        this.f417397k = is4.a.b(a3.f181960a, 12);
        SnsMethodCalculate.markStartTimeMs("getSplashCardStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        SnsMethodCalculate.markEndTimeMs("getSplashCardStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        ViewStub viewStub = mLookbookContext.f417505h;
        if (viewStub != null && this.f417390d == null) {
            SnsMethodCalculate.markStartTimeMs("getSplashCardStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            SnsMethodCalculate.markEndTimeMs("getSplashCardStub", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            this.f417390d = viewInflate instanceof RoundedCornerFrameLayout ? (RoundedCornerFrameLayout) viewInflate : null;
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout = this.f417390d;
        if (roundedCornerFrameLayout != null) {
            this.f417391e = (ViewGroup) roundedCornerFrameLayout.findViewById(R.id.oy7);
            this.f417392f = (ImageView) roundedCornerFrameLayout.findViewById(R.id.cl6);
            ImageView imageView = (ImageView) roundedCornerFrameLayout.findViewById(R.id.p0h);
            this.f417393g = imageView;
            if (imageView != null) {
                imageView.setImageDrawable(is4.a.i(roundedCornerFrameLayout.getContext(), R.raw.shortvideo_play_btn));
            }
            roundedCornerFrameLayout.setOnClickListener(new c1(this));
            roundedCornerFrameLayout.setRadius(is4.a.b(roundedCornerFrameLayout.getContext(), 8));
        }
        this.f417404r = new e4(new e1(this), true);
        this.f417405s = new d1(this);
    }

    public static final View a(h1 h1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getFirstItemView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        h1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getFirstItemView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        OverScrollRecyclerView overScrollRecyclerViewB = h1Var.f417387a.b();
        h3 h3VarO0 = overScrollRecyclerViewB != null ? overScrollRecyclerViewB.o0(0) : null;
        b bVar = h3VarO0 instanceof b ? (b) h3VarO0 : null;
        View view = bVar != null ? bVar.itemView : null;
        SnsMethodCalculate.markEndTimeMs("getFirstItemView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        SnsMethodCalculate.markEndTimeMs("access$getFirstItemView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        return view;
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("isSplashCardVisible", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        boolean z16 = false;
        RoundedCornerFrameLayout roundedCornerFrameLayout = this.f417390d;
        if (roundedCornerFrameLayout != null && roundedCornerFrameLayout.getVisibility() == 0) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isSplashCardVisible", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r8 = this;
            java.lang.String r0 = "pauseVideo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            wu3.l r2 = r8.f417401o
            if (r2 != 0) goto L10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L10:
            java.lang.String r2 = "SplashCardLogic"
            java.lang.String r3 = "pausePlay"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r4)
            java.lang.String r2 = "getVideoViewInContainer"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            android.view.ViewGroup r5 = r8.f417391e
            boolean r6 = bv3.y0.e(r5)
            r7 = 0
            if (r6 == 0) goto L3c
            if (r5 == 0) goto L30
            android.view.View r5 = r5.getChildAt(r7)
            goto L31
        L30:
            r5 = r4
        L31:
            boolean r6 = r5 instanceof com.tencent.mm.plugin.sns.ui.OnlineVideoView
            if (r6 == 0) goto L3c
            r4 = r5
            com.tencent.mm.plugin.sns.ui.OnlineVideoView r4 = (com.tencent.mm.plugin.sns.ui.OnlineVideoView) r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto L3f
        L3c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
        L3f:
            if (r4 == 0) goto L44
            r4.C()
        L44:
            r8.g()
            android.widget.ImageView r2 = r8.f417393g
            if (r2 != 0) goto L4c
            goto L4f
        L4c:
            r2.setVisibility(r7)
        L4f:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.h1.c():void");
    }

    public final void d(l lVar, SnsInfo snsInfo, int i16, s itemSize, boolean z16) {
        ImageView imageView;
        Activity activity;
        SnsMethodCalculate.markStartTimeMs("refresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        kotlin.jvm.internal.o.g(itemSize, "itemSize");
        m2.j("SplashCardLogic", "refresh, isRefresh=" + z16 + ", snsId=" + pw3.x0.y0(snsInfo) + ", hash=" + hashCode() + ", Info=" + lVar + ", itemSize=" + itemSize, null);
        if (lVar != null) {
            q84 q84VarA = lVar.a();
            float f16 = q84VarA != null ? q84VarA.R : 0.0f;
            v0 v0Var = this.f417389c;
            v0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("onSplashCardExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
            if (v0Var.f417524h == null) {
                m2.j("AdLookbookStatistic.splashCard", "onSplashCardExposure, duration=" + f16, null);
                u0 u0Var = new u0();
                SnsMethodCalculate.markStartTimeMs("setDurationMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                u0Var.f417508a = (int) (1000 * f16);
                SnsMethodCalculate.markEndTimeMs("setDurationMs", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                SnsMethodCalculate.markStartTimeMs("setExposureCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                u0Var.f417514g = 1;
                SnsMethodCalculate.markEndTimeMs("setExposureCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                v0Var.f417524h = u0Var;
                m2.j("AdLookbookStatistic.splashCard", "onSplashCardExposure, duration=" + f16, null);
            }
            SnsMethodCalculate.markEndTimeMs("onSplashCardExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
        }
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
            return;
        }
        this.f417402p = itemSize;
        this.f417400n = snsInfo;
        this.f417403q = i16;
        this.f417401o = lVar;
        this.f417399m = false;
        t tVar = this.f417387a;
        tVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        SnsMethodCalculate.markEndTimeMs("getActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$LookbookContext");
        if (lVar == null || snsInfo == null || (imageView = this.f417392f) == null || (activity = tVar.f417498a) == null) {
            e(false);
            g();
        } else {
            e(true);
            nr3.e0.b(snsInfo, lVar.a());
            i1 i1VarNa = l4.Na();
            q84 q84VarA2 = lVar.a();
            int iHashCode = activity.hashCode();
            w6 w6Var = w6.f183866l;
            w6Var.f183871b = snsInfo.getTimeLine().CreateTime;
            i1VarNa.n0(q84VarA2, imageView, -1, iHashCode, w6Var);
        }
        SnsMethodCalculate.markEndTimeMs("refresh", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(boolean r12) {
        /*
            r11 = this;
            java.lang.String r0 = "resetUI"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "resetUI, isShow="
            r2.<init>(r3)
            r2.append(r12)
            java.lang.String r2 = r2.toString()
            r3 = 0
            java.lang.String r4 = "SplashCardLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            wu3.s r2 = r11.f417402p
            if (r2 != 0) goto L25
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L25:
            wu3.t r3 = r11.f417387a
            r4 = 1065353216(0x3f800000, float:1.0)
            com.tencent.mm.ui.widget.RoundedCornerFrameLayout r5 = r11.f417390d
            r6 = 0
            if (r12 == 0) goto L9a
            r12 = 0
            if (r5 == 0) goto L77
            r5.setAlpha(r4)
            r5.setVisibility(r12)
            android.view.ViewGroup$LayoutParams r4 = r5.getLayoutParams()
            int r4 = r4.width
            int r7 = r2.b()
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize"
            java.lang.String r9 = "getSplashCardHeight"
            int r10 = r2.f417473b
            if (r4 != r7) goto L57
            android.view.ViewGroup$LayoutParams r4 = r5.getLayoutParams()
            int r4 = r4.height
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
            if (r4 == r10) goto L70
        L57:
            android.view.ViewGroup$LayoutParams r4 = r5.getLayoutParams()
            int r7 = r2.b()
            r4.width = r7
            android.view.ViewGroup$LayoutParams r4 = r5.getLayoutParams()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r8)
            r4.height = r10
            r5.requestLayout()
        L70:
            di5.a r4 = r11.f417394h
            if (r4 == 0) goto L77
            r4.invoke()
        L77:
            com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView r3 = r3.b()
            if (r3 == 0) goto L96
            r3.setAlpha(r6)
            java.lang.String r4 = "getInitTranslationX"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r1)
            int r5 = r11.f417403q
            int r2 = r2.a()
            int r5 = r5 - r2
            int r2 = r11.f417397k
            int r5 = r5 - r2
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r1)
            float r2 = (float) r5
            r3.setTranslationX(r2)
        L96:
            r11.f(r12)
            goto Lb4
        L9a:
            if (r5 == 0) goto La4
            r5.setAlpha(r6)
            r12 = 8
            r5.setVisibility(r12)
        La4:
            com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView r12 = r3.b()
            if (r12 == 0) goto Lb0
            r12.setAlpha(r4)
            r12.setTranslationX(r6)
        Lb0:
            r12 = 1
            r11.f(r12)
        Lb4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.h1.e(boolean):void");
    }

    public final void f(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setRecyclerViewActive", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        m2.j("SplashCardLogic", "setRecyclerViewActive, isActive=" + z16, null);
        OverScrollRecyclerView overScrollRecyclerViewB = this.f417387a.b();
        if (overScrollRecyclerViewB != null) {
            overScrollRecyclerViewB.setActive(z16);
        }
        SnsMethodCalculate.markEndTimeMs("setRecyclerViewActive", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("stopVideoUpdateTimer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
        m2.j("SplashCardLogic", "stopVideoUpdateTimer", null);
        this.f417404r.d();
        SnsMethodCalculate.markEndTimeMs("stopVideoUpdateTimer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.SplashCardLogic");
    }
}
