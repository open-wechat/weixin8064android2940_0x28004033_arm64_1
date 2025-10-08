package vz3;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import d05.z;
import mt3.a1;
import pw3.l0;
import wv3.x;

/* loaded from: classes4.dex */
public class r extends c implements wv3.l {
    public boolean A;

    /* renamed from: q */
    public ShakeCoverView f387579q;

    /* renamed from: r */
    public int f387580r;

    /* renamed from: s */
    public int f387581s;

    /* renamed from: t */
    public ViewGroup f387582t;

    /* renamed from: u */
    public View f387583u;

    /* renamed from: x */
    public int f387586x;

    /* renamed from: y */
    public AdPAGFrameContainer f387587y;

    /* renamed from: z */
    public SnsInfo f387588z;

    /* renamed from: v */
    public int[] f387584v = new int[2];

    /* renamed from: w */
    public int[] f387585w = new int[2];
    public int B = Integer.MAX_VALUE;
    public final x C = new p(this);

    @Override // vz3.c, vz3.l
    public void a(int i16, SnsInfo snsInfo, com.tencent.mm.plugin.sns.storage.n nVar, ViewGroup.LayoutParams layoutParams) {
        ShakeCoverView shakeCoverView;
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.a(i16, snsInfo, nVar, layoutParams);
        this.B = i16;
        SnsInfo snsInfo2 = this.f387546i;
        if (snsInfo2 != null && (shakeCoverView = this.f387579q) != null) {
            int i17 = this.f387548n == 0 ? 1 : 2;
            shakeCoverView.getClass();
            SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            if (snsInfo2 == null) {
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            } else {
                shakeCoverView.f154053r = i17;
                shakeCoverView.f154048m = snsInfo2;
                wv3.a aVar = snsInfo2.getAdXml().adShakeInfo;
                shakeCoverView.f154049n = aVar;
                shakeCoverView.f154054s = this;
                if (aVar != null) {
                    shakeCoverView.f154043e.setText(aVar.f417599h);
                    shakeCoverView.f154044f.setText(shakeCoverView.f154049n.f417600i);
                }
                if (layoutParams != null) {
                    ViewGroup.LayoutParams layoutParams2 = shakeCoverView.f154042d.getLayoutParams();
                    int i18 = (int) (layoutParams.height * 0.32d);
                    if (i18 > 0 && layoutParams2.height != i18) {
                        layoutParams2.height = i18;
                        layoutParams2.width = i18;
                        shakeCoverView.f154042d.setLayoutParams(layoutParams2);
                    }
                }
                shakeCoverView.f154051p = false;
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            }
            this.f387543f.f386224o.f158536g.setTimerInterval(300);
        }
        if (!l0.O(this.f387588z, snsInfo)) {
            if (this.f387587y != null) {
                SnsMethodCalculate.markStartTimeMs("resizeBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
                try {
                    if (this.f387548n == 0 && !this.A) {
                        this.f387543f.f386235z.getViewTreeObserver().addOnPreDrawListener(new q(this));
                        this.A = true;
                    }
                } catch (Throwable th6) {
                    m2.e("ShakeAdBusiness", "resizeBreakFrameContainer, exp is " + th6, null);
                }
                SnsMethodCalculate.markEndTimeMs("resizeBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
                this.f387587y.b();
                this.f387587y.setSnsId(snsInfo.field_snsId);
                this.f387587y.setEventListenerEnabled(true);
            }
            this.f387588z = snsInfo;
        }
        SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // wv3.l
    public void b() {
        SnsMethodCalculate.markStartTimeMs("stopDetectShake", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        m2.j("ShakeAdBusiness", "stopDetectShake", null);
        SnsMethodCalculate.markEndTimeMs("stopDetectShake", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.c();
        ShakeCoverView shakeCoverView = this.f387579q;
        if (shakeCoverView != null) {
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
            shakeCoverView.f154051p = true;
            shakeCoverView.f154055t.removeCallbacksAndMessages(null);
            shakeCoverView.c();
            shakeCoverView.h(true);
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        }
        this.f387588z = null;
        AdPAGFrameContainer adPAGFrameContainer = this.f387587y;
        if (adPAGFrameContainer != null) {
            adPAGFrameContainer.b();
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onCardClickAnimEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.e();
        ShakeCoverView shakeCoverView = this.f387579q;
        if (shakeCoverView != null) {
            shakeCoverView.b(0L);
        }
        SnsMethodCalculate.markEndTimeMs("onCardClickAnimEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void f(Activity activity, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, vu3.d dVar, vu3.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.f(activity, a1Var, iVar, dVar, fVar);
        if (this.f387579q == null) {
            ViewStub viewStub = (ViewStub) this.f387543f.f386235z.findViewById(R.id.naq);
            if (viewStub != null) {
                ShakeCoverView shakeCoverView = (ShakeCoverView) viewStub.inflate();
                this.f387579q = shakeCoverView;
                shakeCoverView.setVisibility(0);
                this.f387579q.setOnShakeListener(this.C);
            } else {
                m2.e("ShakeAdBusiness", "coverStub==null", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // wv3.l
    public boolean g() {
        SnsMethodCalculate.markStartTimeMs("isHighPriorityAd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        SnsMethodCalculate.markEndTimeMs("isHighPriorityAd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        return true;
    }

    @Override // wv3.l
    public int getPosition() {
        SnsMethodCalculate.markStartTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        int i16 = this.B;
        SnsMethodCalculate.markEndTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        return i16;
    }

    @Override // vz3.l
    public void h(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        if (this.f387542e == null || this.f387546i == null) {
            SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
            return;
        }
        ShakeCoverView shakeCoverView = this.f387579q;
        if (shakeCoverView != null) {
            shakeCoverView.b(j16);
        }
        v(true);
        SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // wv3.l
    public float i() {
        SnsMethodCalculate.markStartTimeMs("getAdContentExposureRatio", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        SnsMethodCalculate.markEndTimeMs("getAdContentExposureRatio", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        return 100.0f;
    }

    @Override // vz3.c, vz3.l
    public void j() {
        tr3.f fVarT;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.j();
        if (this.f387548n == 0 && (fVarT = t()) != null) {
            SnsMethodCalculate.markStartTimeMs("onShakableAdRemoved", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
            if (kotlin.jvm.internal.o.b(fVarT.f366753h, this)) {
                fVarT.f366753h = null;
            }
            SnsMethodCalculate.markEndTimeMs("onShakableAdRemoved", "com.tencent.mm.plugin.sns.ad.improve.SnsAdBizUIC");
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // vz3.c
    public boolean n() {
        SnsMethodCalculate.markStartTimeMs("isNeedBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        SnsMethodCalculate.markEndTimeMs("isNeedBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        return true;
    }

    @Override // vz3.c
    public void o(FrameLayout frameLayout) {
        SnsMethodCalculate.markStartTimeMs("onBreakFrameContainerInflated", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.o(frameLayout);
        try {
            this.f387580r = is4.a.b(this.f387541d, 100);
            this.f387581s = is4.a.b(this.f387541d, 200);
            u();
        } catch (Throwable th6) {
            m2.e("ShakeAdBusiness", "onBreakFrameContainerInflated exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onBreakFrameContainerInflated", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void onVideoPause() {
        ShakeCoverView shakeCoverView;
        SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.onVideoPause();
        if (this.f387546i != null && (shakeCoverView = this.f387579q) != null) {
            shakeCoverView.c();
        }
        v(false);
        SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // vz3.c
    public void p(FrameLayout frameLayout, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onBreakFrameContainerSizeCalcFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.p(frameLayout, i16, i17);
        if (this.f387586x <= 0) {
            m2.e("ShakeAdBusiness", "onBreakFrameContainerSizeCalcFinish but interactionLabelTitleView height <= 0", null);
            SnsMethodCalculate.markEndTimeMs("onBreakFrameContainerSizeCalcFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
            return;
        }
        try {
            SnsMethodCalculate.markStartTimeMs("getPAGViewMargins", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
            int[] iArr = this.f387584v;
            int[] iArr2 = {iArr[0] - this.f387580r, ((iArr[1] + this.f387586x) - this.f387585w[1]) - this.f387581s};
            SnsMethodCalculate.markEndTimeMs("getPAGViewMargins", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
            AdPAGFrameContainer adPAGFrameContainer = this.f387587y;
            if (adPAGFrameContainer == null || adPAGFrameContainer.getParent() != null) {
                AdPAGFrameContainer adPAGFrameContainer2 = this.f387587y;
                if (adPAGFrameContainer2 != null && adPAGFrameContainer2.getParent() != null) {
                    ViewGroup.LayoutParams layoutParams = this.f387587y.getLayoutParams();
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.width = this.f387580r;
                        layoutParams2.height = this.f387581s;
                        layoutParams2.leftMargin = iArr2[0];
                        layoutParams2.topMargin = iArr2[1];
                        this.f387587y.setLayoutParams(layoutParams2);
                    }
                }
            } else {
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(this.f387580r, this.f387581s);
                layoutParams3.leftMargin = iArr2[0];
                layoutParams3.topMargin = iArr2[1];
                frameLayout.addView(this.f387587y, layoutParams3);
            }
        } catch (Throwable th6) {
            m2.e("ShakeAdBusiness", "onBreakFrameContainerSizeCalcFinish exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onBreakFrameContainerSizeCalcFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    @Override // vz3.c
    public void q(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onContentPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        super.q(i16, i17);
        try {
            if (this.f387582t == null) {
                this.f387582t = (ViewGroup) this.f387543f.f386233x.findViewById(R.id.n46);
            }
        } catch (Throwable th6) {
            m2.e("ShakeAdBusiness", "onContentPreDraw exp is " + th6, null);
        }
        if (this.f387582t == null) {
            m2.e("ShakeAdBusiness", "onContentPreDraw but mInteractionLabelViewGroup is null", null);
            SnsMethodCalculate.markEndTimeMs("onContentPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
            return;
        }
        int[] iArr = new int[2];
        this.f387585w = iArr;
        this.f387543f.f386233x.getLocationOnScreen(iArr);
        if (this.f387583u == null) {
            this.f387583u = this.f387582t.findViewById(R.id.obc);
        }
        View view = this.f387583u;
        if (view != null) {
            int[] iArr2 = new int[2];
            this.f387584v = iArr2;
            view.getLocationOnScreen(iArr2);
            this.f387586x = this.f387583u.getHeight();
            m2.j("ShakeAdBusiness", "shake title x is " + this.f387584v[0] + ", y is " + this.f387584v[1] + ", titleView height is " + this.f387586x + ", itemRootView y is " + this.f387585w[1], null);
        } else {
            m2.e("ShakeAdBusiness", "onContentPreDraw but mInteractionLabelTitleView is null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onContentPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    public final boolean s(Activity activity) {
        int i16;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("checkListScrollState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        if (activity instanceof SnsTimeLineUI) {
            SnsTimeLineUI snsTimeLineUI = (SnsTimeLineUI) this.f387541d;
            snsTimeLineUI.getClass();
            SnsMethodCalculate.markStartTimeMs("getScrollState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            i16 = snsTimeLineUI.f157709v1;
            SnsMethodCalculate.markEndTimeMs("getScrollState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else if (activity instanceof SnsCommentDetailUI) {
            SnsCommentDetailUI snsCommentDetailUI = (SnsCommentDetailUI) this.f387541d;
            snsCommentDetailUI.getClass();
            SnsMethodCalculate.markStartTimeMs("getScrollState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            i16 = snsCommentDetailUI.F1;
            SnsMethodCalculate.markEndTimeMs("getScrollState", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        } else {
            if (activity instanceof ImproveSnsTimelineUI) {
                ImproveSnsTimelineUI activity2 = (ImproveSnsTimelineUI) this.f387541d;
                kotlin.jvm.internal.o.g(activity2, "activity");
                ImproveMainUIC improveMainUIC = (ImproveMainUIC) z.f207384a.a(activity2).a(ImproveMainUIC.class);
                improveMainUIC.getClass();
                SnsMethodCalculate.markStartTimeMs("getScrollState", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
                int i17 = improveMainUIC.f158910h;
                SnsMethodCalculate.markEndTimeMs("getScrollState", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
                z16 = i17 == 0;
                SnsMethodCalculate.markEndTimeMs("checkListScrollState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
                return z16;
            }
            i16 = -1;
        }
        z16 = i16 == 0;
        SnsMethodCalculate.markEndTimeMs("checkListScrollState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        return z16;
    }

    public tr3.f t() {
        SnsMethodCalculate.markStartTimeMs("getSnsAdBizUic", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        try {
            Activity context = this.f387541d;
            kotlin.jvm.internal.o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            tr3.f fVar = (tr3.f) zVar.a((AppCompatActivity) context).a(tr3.f.class);
            SnsMethodCalculate.markEndTimeMs("getSnsAdBizUic", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
            return fVar;
        } catch (Exception e16) {
            m2.e("ShakeAdBusiness", "getSnsAdBizUic, exp=" + e16, null);
            SnsMethodCalculate.markEndTimeMs("getSnsAdBizUic", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
            return null;
        }
    }

    public final void u() {
        SnsMethodCalculate.markStartTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        AdPAGFrameContainer adPAGFrameContainer = new AdPAGFrameContainer(this.f387541d);
        this.f387587y = adPAGFrameContainer;
        SnsMethodCalculate.markStartTimeMs("initThumbView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        try {
            adPAGFrameContainer.f153552e = new ImageView(adPAGFrameContainer.getContext());
            adPAGFrameContainer.addView(adPAGFrameContainer.f153552e, new FrameLayout.LayoutParams(-1, -1));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("initThumbView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        AdPAGFrameContainer adPAGFrameContainer2 = this.f387587y;
        adPAGFrameContainer2.getClass();
        SnsMethodCalculate.markStartTimeMs("initPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        try {
            MMPAGView mMPAGView = new MMPAGView(adPAGFrameContainer2.getContext());
            adPAGFrameContainer2.f153551d = mMPAGView;
            boolean z16 = true;
            if (qy1.d.g().c(new RepairerConfigRfxSnsSwitch()) != 1) {
                z16 = false;
            }
            mMPAGView.o(z16);
            adPAGFrameContainer2.addView(adPAGFrameContainer2.f153551d, new FrameLayout.LayoutParams(-1, -1));
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("initPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        AdPAGFrameContainer adPAGFrameContainer3 = this.f387587y;
        adPAGFrameContainer3.getClass();
        SnsMethodCalculate.markStartTimeMs("initThumbData", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        try {
            ImageView imageView = adPAGFrameContainer3.f153552e;
            if (imageView != null) {
                imageView.setImageDrawable(adPAGFrameContainer3.getContext().getResources().getDrawable(R.drawable.cfh));
            }
        } catch (Throwable unused3) {
        }
        SnsMethodCalculate.markEndTimeMs("initThumbData", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        AdPAGFrameContainer adPAGFrameContainer4 = this.f387587y;
        adPAGFrameContainer4.getClass();
        SnsMethodCalculate.markStartTimeMs("initPAGData", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        MMPAGView mMPAGView2 = adPAGFrameContainer4.f153551d;
        if (mMPAGView2 != null) {
            mMPAGView2.setPath("assets://sns/sna_ad_shake_attract_anim.pag");
            adPAGFrameContainer4.f153551d.setScaleMode(3);
            adPAGFrameContainer4.f153551d.setRepeatCount(0);
        }
        SnsMethodCalculate.markEndTimeMs("initPAGData", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        SnsMethodCalculate.markEndTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }

    public final void v(boolean z16) {
        boolean zF;
        SnsMethodCalculate.markStartTimeMs("notifyPAGPlayingStatus", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
        AdPAGFrameContainer adPAGFrameContainer = this.f387587y;
        if (adPAGFrameContainer == null) {
            SnsMethodCalculate.markEndTimeMs("notifyPAGPlayingStatus", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
            return;
        }
        boolean zF2 = false;
        try {
            if (!z16) {
                SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                MMPAGView mMPAGView = adPAGFrameContainer.f153551d;
                if (mMPAGView != null) {
                    zF2 = mMPAGView.f();
                    SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                } else {
                    SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                }
                if (zF2) {
                    this.f387587y.d();
                }
            } else {
                if (!s(this.f387541d)) {
                    SnsMethodCalculate.markEndTimeMs("notifyPAGPlayingStatus", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
                    return;
                }
                if (!this.f387587y.isAttachedToWindow()) {
                    m2.e("ShakeAdBusiness", "notifyPAGStatus, isVideoPlaying is true but mAdPAGFrameContainer is onDetachedFromWindow", null);
                    SnsMethodCalculate.markEndTimeMs("notifyPAGPlayingStatus", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
                    return;
                }
                AdPAGFrameContainer adPAGFrameContainer2 = this.f387587y;
                adPAGFrameContainer2.getClass();
                SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                MMPAGView mMPAGView2 = adPAGFrameContainer2.f153551d;
                if (mMPAGView2 != null) {
                    zF = mMPAGView2.f();
                    SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                } else {
                    SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                    zF = false;
                }
                if (!zF) {
                    AdPAGFrameContainer adPAGFrameContainer3 = this.f387587y;
                    adPAGFrameContainer3.getClass();
                    SnsMethodCalculate.markStartTimeMs("isReset", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                    boolean z17 = adPAGFrameContainer3.f153553f;
                    SnsMethodCalculate.markEndTimeMs("isReset", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                    if (z17) {
                        this.f387587y.c();
                    } else {
                        AdPAGFrameContainer adPAGFrameContainer4 = this.f387587y;
                        adPAGFrameContainer4.getClass();
                        SnsMethodCalculate.markStartTimeMs("resume", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                        MMPAGView mMPAGView3 = adPAGFrameContainer4.f153551d;
                        if (mMPAGView3 != null) {
                            mMPAGView3.setVisibility(0);
                            adPAGFrameContainer4.f153551d.post(new com.tencent.mm.plugin.sns.ad.widget.adpag.g(adPAGFrameContainer4));
                            adPAGFrameContainer4.f153553f = false;
                            m2.j("AdPAGFrameContainer", "resume", null);
                        }
                        SnsMethodCalculate.markEndTimeMs("resume", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
                    }
                }
            }
        } catch (Throwable th6) {
            m2.e("ShakeAdBusiness", "notifyPAGPlayingStatus exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("notifyPAGPlayingStatus", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness");
    }
}
