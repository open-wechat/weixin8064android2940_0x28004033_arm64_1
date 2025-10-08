package com.tencent.mm.plugin.sns.ad.widget.adsocial;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.MMPAGView;
import is4.a;
import iv3.f6;
import iv3.g;
import iv3.h;
import iv3.i;
import iv3.j;
import iv3.p4;
import org.libpag.PAGFile;
import r75.a0;
import s65.v1;
import vu3.c;
import vu3.d;

/* loaded from: classes4.dex */
public class AdAttitudePlayView extends FrameLayout implements p4, x, a0 {
    public static final /* synthetic */ int F = 0;
    public int A;
    public int B;
    public int C;
    public int D;
    public final ViewTreeObserver.OnPreDrawListener E;

    /* renamed from: d, reason: collision with root package name */
    public MMPAGView f153632d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f153633e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f153634f;

    /* renamed from: g, reason: collision with root package name */
    public SnsInfo f153635g;

    /* renamed from: h, reason: collision with root package name */
    public d f153636h;

    /* renamed from: i, reason: collision with root package name */
    public String f153637i;

    /* renamed from: m, reason: collision with root package name */
    public int f153638m;

    /* renamed from: n, reason: collision with root package name */
    public f6 f153639n;

    /* renamed from: o, reason: collision with root package name */
    public int f153640o;

    /* renamed from: p, reason: collision with root package name */
    public int f153641p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f153642q;

    /* renamed from: r, reason: collision with root package name */
    public String f153643r;

    /* renamed from: s, reason: collision with root package name */
    public final int f153644s;

    /* renamed from: t, reason: collision with root package name */
    public int f153645t;

    /* renamed from: u, reason: collision with root package name */
    public int f153646u;

    /* renamed from: v, reason: collision with root package name */
    public int f153647v;

    /* renamed from: w, reason: collision with root package name */
    public final v1 f153648w;

    /* renamed from: x, reason: collision with root package name */
    public int f153649x;

    /* renamed from: y, reason: collision with root package name */
    public int f153650y;

    /* renamed from: z, reason: collision with root package name */
    public int f153651z;

    public AdAttitudePlayView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ f6 b(AdAttitudePlayView adAttitudePlayView) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        f6 f6Var = adAttitudePlayView.f153639n;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        return f6Var;
    }

    private void setLeftMarginOff(int i16) {
        SnsMethodCalculate.markStartTimeMs("setLeftMarginOff", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        if (this.f153636h.T.f386201a == 0) {
            ((RelativeLayout.LayoutParams) getLayoutParams()).leftMargin -= i16;
        } else {
            ((FrameLayout.LayoutParams) getLayoutParams()).leftMargin -= i16;
        }
        SnsMethodCalculate.markEndTimeMs("setLeftMarginOff", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    private void setTopMarginOff(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTopMarginOff", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        if (this.f153636h.T.f386201a == 0) {
            ((RelativeLayout.LayoutParams) getLayoutParams()).topMargin -= i16;
        } else {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin -= i16;
        }
        SnsMethodCalculate.markEndTimeMs("setTopMarginOff", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    @Override // iv3.p4
    public void a() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onShowAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        int i16 = this.f153638m;
        if (i16 == 1 || i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("onShowAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            return;
        }
        g0 g0Var = g0.INSTANCE;
        g0Var.y(1612, 76);
        SnsMethodCalculate.markStartTimeMs("startPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        SnsMethodCalculate.markStartTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        SnsInfo snsInfo = this.f153635g;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            z16 = false;
        } else {
            String str = snsInfo.getAdXml().adSocialInfo.pagAnimationUrl;
            boolean z17 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (str.equals(this.f153643r) && this.f153642q) {
                m2.j("AdAttitudePlayView", "checkPAGFileDownload, return true directly", null);
                SnsMethodCalculate.markEndTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
                z16 = true;
            } else {
                SnsMethodCalculate.markStartTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
                SnsInfo snsInfo2 = this.f153635g;
                if (snsInfo2 == null) {
                    SnsMethodCalculate.markEndTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
                } else {
                    String str2 = snsInfo2.getAdXml().adSocialInfo.pagAnimationUrl;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = this.f153635g.getAdXml().adSocialInfo.f447923j;
                    String strB = l0.b(str2, str3 != null ? str3 : "");
                    this.f153643r = str2;
                    this.f153642q = false;
                    if (TextUtils.isEmpty(strB)) {
                        l0.a(str2);
                        m2.j("AdAttitudePlayView", "initPagAnimViewData, start download pagFile", null);
                        g0Var.y(1612, 77);
                        SnsMethodCalculate.markEndTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
                    } else {
                        if (this.f153632d.getUseRfx()) {
                            RfxPagFile rfxPagFileLoad = RfxPagFile.Load(l0.e(strB));
                            this.f153640o = rfxPagFileLoad.width();
                            this.f153641p = rfxPagFileLoad.height();
                            this.f153632d.setComposition(rfxPagFileLoad);
                        } else {
                            PAGFile pAGFileLoad = PAGFile.Load(l0.e(strB));
                            this.f153640o = pAGFileLoad.width();
                            this.f153641p = pAGFileLoad.height();
                            this.f153632d.setComposition(pAGFileLoad);
                        }
                        this.f153632d.setScaleMode(3);
                        this.f153632d.setRepeatCount(1);
                        this.f153642q = true;
                        m2.j("AdAttitudePlayView", "initPagAnimViewData, use server file", null);
                        SnsMethodCalculate.markEndTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
                        z16 = true;
                        SnsMethodCalculate.markEndTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
                    }
                }
                z16 = false;
                SnsMethodCalculate.markEndTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            }
        }
        if (!z16 || this.f153640o <= 0 || this.f153641p <= 0) {
            m2.s("AdAttitudePlayView", "pag file width or height <= 0 or may be download pag file", null);
        } else {
            this.f153632d.setProgress(0.0d);
            setVisibility(0);
            SnsMethodCalculate.markStartTimeMs("resizePagViewUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.E;
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
            SnsMethodCalculate.markEndTimeMs("resizePagViewUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            this.f153638m = 1;
            m2.j("AdAttitudePlayView", "mPagFileWidth is " + this.f153640o + ", mPagFileHeight is " + this.f153641p, null);
            this.f153632d.post(new h(this));
        }
        SnsMethodCalculate.markEndTimeMs("startPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        SnsMethodCalculate.markEndTimeMs("onShowAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    public void c() {
        d dVar;
        SnsMethodCalculate.markStartTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        try {
            dVar = this.f153636h;
        } catch (Throwable th6) {
            m2.n("AdAttitudePlayView", th6, "calculate error", new Object[0]);
        }
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            return;
        }
        View view = dVar.f386233x;
        AdSocialAttitudeView adSocialAttitudeView = dVar.H;
        View view2 = dVar.f386235z;
        SnsAvatarImageView snsAvatarImageView = dVar.A;
        if (view != null && adSocialAttitudeView != null && view2 != null && snsAvatarImageView != null) {
            int width = view2.getWidth();
            int height = view2.getHeight();
            if (width > 0 && height > 0) {
                int[] iArr = new int[2];
                view2.getLocationOnScreen(iArr);
                this.A = iArr[1];
                this.B = height;
                WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
                this.f153649x = Math.min(windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight());
                int[] iArr2 = new int[2];
                snsAvatarImageView.getLocationOnScreen(iArr2);
                int i16 = iArr2[0];
                int i17 = i16 - this.f153645t;
                this.C = i17;
                int i18 = i16 + this.f153646u + width + this.f153647v;
                this.D = i18;
                if (dVar.T.f386207g) {
                    this.f153649x = i18 - i17;
                }
                int[] iArr3 = new int[2];
                adSocialAttitudeView.getLocationOnScreen(iArr3);
                int[] iArr4 = new int[2];
                view.getLocationOnScreen(iArr4);
                this.f153651z = iArr4[1];
                int[] iArr5 = new int[2];
                getLocationOnScreen(iArr5);
                setLeftMarginOff(iArr5[0] - this.C);
                setTopMarginOff(iArr5[1] - iArr4[1]);
                this.f153650y = (iArr3[1] + adSocialAttitudeView.getHeight()) - iArr4[1];
                if (this.f153636h.T.f386201a == 0) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                    layoutParams.width = this.f153649x;
                    layoutParams.height = this.f153650y;
                } else {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
                    layoutParams2.width = this.f153649x;
                    layoutParams2.height = this.f153650y;
                }
                ViewParent parent = getParent();
                if (parent instanceof FrameLayout) {
                    ViewParent parent2 = parent.getParent();
                    if (parent2 instanceof RelativeLayout) {
                        ((RelativeLayout) parent2).setClipChildren(false);
                        ((RelativeLayout) parent2).setClipToPadding(false);
                    }
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) ((FrameLayout) parent).getLayoutParams();
                    if (layoutParams3.width == 0) {
                        layoutParams3.width = -1;
                    }
                    if (layoutParams3.height == 0) {
                        layoutParams3.height = -1;
                    }
                }
                d();
                requestLayout();
                SnsMethodCalculate.markEndTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
                return;
            }
            SnsMethodCalculate.markEndTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            return;
        }
        SnsMethodCalculate.markEndTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("calcPagViewDisplayParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        if (this.f153649x <= 0 || this.f153650y <= 0 || this.B <= 0 || this.f153640o == 0 || this.f153641p == 0) {
            m2.j("AdAttitudePlayView", "start play pagView, but can not calcPagViewDisplayParams, mWidth or mHeight or mContentContainerHeight <= 0", null);
            SnsMethodCalculate.markEndTimeMs("calcPagViewDisplayParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f153632d.getLayoutParams();
        int i16 = this.f153649x;
        layoutParams.width = i16;
        layoutParams.height = (i16 * this.f153641p) / this.f153640o;
        this.f153632d.setLayoutParams(layoutParams);
        int i17 = ((this.A + (this.B / 2)) - (this.f153651z + (layoutParams.height / 2))) + this.f153644s;
        m2.j("AdAttitudePlayView", "offsetY is " + i17 + ", showAnimLayoutParams height is " + layoutParams.height + ", mSnsLinearContentRightX is " + this.D + ", mSnsLinearContentLeftX is " + this.C + ", mWidth is " + this.f153649x + ", inLargeWindow is " + this.f153636h.T.f386207g, null);
        this.f153632d.setTranslationY((float) i17);
        SnsMethodCalculate.markEndTimeMs("calcPagViewDisplayParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    public void e(d dVar, SnsInfo snsInfo) {
        c cVar;
        SnsMethodCalculate.markStartTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            return;
        }
        String snsId = snsInfo.getSnsId();
        if (x8.K0(snsId)) {
            m2.e("AdAttitudePlayView", "resetUI, snsId is null", null);
            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            return;
        }
        if (x8.D0(snsId, this.f153637i)) {
            SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            return;
        }
        this.f153637i = snsId;
        this.f153635g = snsInfo;
        this.f153636h = dVar;
        if (dVar != null && (cVar = dVar.T) != null) {
            int i16 = cVar.f386201a;
            SnsMethodCalculate.markStartTimeMs("calcParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            if (i16 == 0) {
                this.f153645t = a.b(getContext(), 14);
                this.f153646u = a.b(getContext(), 56);
                this.f153647v = getContext().getResources().getDimensionPixelSize(R.dimen.i_);
            } else {
                Context context = this.f153634f;
                this.f153645t = context.getResources().getDimensionPixelSize(R.dimen.i_);
                this.f153646u = context.getResources().getDimensionPixelSize(R.dimen.aa7) + context.getResources().getDimensionPixelSize(R.dimen.f36462bl);
                this.f153647v = this.f153645t;
            }
            SnsMethodCalculate.markEndTimeMs("calcParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        }
        h();
        f();
        SnsMethodCalculate.markEndTimeMs("resetUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    public final void f() {
        SnsMethodCalculate.markStartTimeMs("startListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        try {
            if (!this.f153633e) {
                this.f153633e = true;
                this.f153632d.a(this.f153648w);
                m2.j("AdAttitudePlayView", "startListenPagView", null);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("startListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("stopListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        try {
            if (this.f153633e) {
                this.f153633e = false;
                this.f153632d.i(this.f153648w);
                m2.j("AdAttitudePlayView", "stopListenPagView", null);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("stopListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    public final void h() {
        SnsMethodCalculate.markStartTimeMs("stopPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        try {
            this.f153638m = 3;
            setVisibility(8);
            this.f153632d.post(new i(this));
            f6 f6Var = this.f153639n;
            if (f6Var != null) {
                ((AdSocialAttitudeView) f6Var).s();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("stopPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        super.onConfigurationChanged(configuration);
        int i16 = configuration.orientation;
        int i17 = this.f153638m;
        if (i17 == 1 || i17 == 2) {
            h();
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        d dVar;
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        try {
            super.onDetachedFromWindow();
            m2.j("AdAttitudePlayView", "onDetachedFromWindow", null);
            dVar = this.f153636h;
        } catch (Throwable unused) {
        }
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
            return;
        }
        if (dVar.T.f386201a == 0) {
            this.f153637i = "";
            g();
        }
        h();
        getViewTreeObserver().removeOnPreDrawListener(this.E);
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        try {
            super.onFinishInflate();
            MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.f42574ko1);
            this.f153632d = mMPAGView;
            boolean z16 = true;
            if (qy1.d.g().c(new RepairerConfigRfxSnsSwitch()) != 1) {
                z16 = false;
            }
            mMPAGView.o(z16);
            Object obj = this.f153634f;
            if (obj instanceof y) {
                ((y) obj).getLifecycle().a(this);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    @androidx.lifecycle.l0(m.ON_PAUSE)
    public void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        try {
            m2.j("AdAttitudePlayView", "onUIPause", null);
            h();
            g();
            getViewTreeObserver().removeOnPreDrawListener(this.E);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    @androidx.lifecycle.l0(m.ON_RESUME)
    public void onUIResume() {
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        try {
            m2.j("AdAttitudePlayView", "onUIResume", null);
            f();
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    public void setOnAnimationStatusListener(f6 f6Var) {
        SnsMethodCalculate.markStartTimeMs("setOnAnimationStatusListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        f6 f6Var2 = this.f153639n;
        if (f6Var2 != null && f6Var2 != f6Var) {
            ((AdSocialAttitudeView) f6Var2).s();
        }
        this.f153639n = f6Var;
        SnsMethodCalculate.markEndTimeMs("setOnAnimationStatusListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
    }

    public AdAttitudePlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdAttitudePlayView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153633e = false;
        this.f153638m = 0;
        this.f153648w = new g(this);
        this.E = new j(this);
        this.f153634f = context;
        this.f153644s = a.b(getContext(), 13);
    }
}
