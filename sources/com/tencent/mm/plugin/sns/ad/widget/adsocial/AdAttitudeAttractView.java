package com.tencent.mm.plugin.sns.ad.widget.adsocial;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import bv3.t0;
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
import iv3.a;
import iv3.f;
import iv3.k;
import iv3.p4;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import org.libpag.PAGFile;
import pw3.x0;
import r75.a0;
import s65.v1;
import vu3.d;
import zx3.b;
import zx3.c;
import zx3.e;
import zx3.p;

/* loaded from: classes4.dex */
public class AdAttitudeAttractView extends FrameLayout implements p4, x, a0 {
    public static final /* synthetic */ int H = 0;
    public boolean A;
    public String B;
    public boolean C;
    public boolean D;
    public final i2 E;
    public final v1 F;
    public final ViewTreeObserver.OnPreDrawListener G;

    /* renamed from: d, reason: collision with root package name */
    public SnsInfo f153612d;

    /* renamed from: e, reason: collision with root package name */
    public d f153613e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f153614f;

    /* renamed from: g, reason: collision with root package name */
    public MMPAGView f153615g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f153616h;

    /* renamed from: i, reason: collision with root package name */
    public String f153617i;

    /* renamed from: m, reason: collision with root package name */
    public View f153618m;

    /* renamed from: n, reason: collision with root package name */
    public int f153619n;

    /* renamed from: o, reason: collision with root package name */
    public int f153620o;

    /* renamed from: p, reason: collision with root package name */
    public int f153621p;

    /* renamed from: q, reason: collision with root package name */
    public int f153622q;

    /* renamed from: r, reason: collision with root package name */
    public int f153623r;

    /* renamed from: s, reason: collision with root package name */
    public int f153624s;

    /* renamed from: t, reason: collision with root package name */
    public int f153625t;

    /* renamed from: u, reason: collision with root package name */
    public int f153626u;

    /* renamed from: v, reason: collision with root package name */
    public int f153627v;

    /* renamed from: w, reason: collision with root package name */
    public float f153628w;

    /* renamed from: x, reason: collision with root package name */
    public int f153629x;

    /* renamed from: y, reason: collision with root package name */
    public int f153630y;

    /* renamed from: z, reason: collision with root package name */
    public int f153631z;

    public AdAttitudeAttractView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ d b(AdAttitudeAttractView adAttitudeAttractView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        d dVar = adAttitudeAttractView.f153613e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        return dVar;
    }

    public static /* synthetic */ MMPAGView c(AdAttitudeAttractView adAttitudeAttractView) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        MMPAGView mMPAGView = adAttitudeAttractView.f153615g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        return mMPAGView;
    }

    public static void d(AdAttitudeAttractView adAttitudeAttractView) {
        View view;
        SnsAvatarImageView snsAvatarImageView;
        View view2;
        View view3;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        adAttitudeAttractView.getClass();
        SnsMethodCalculate.markStartTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        try {
            d dVar = adAttitudeAttractView.f153613e;
            view = dVar.f386233x;
            snsAvatarImageView = dVar.A;
            view2 = dVar.f386235z;
        } catch (Throwable th6) {
            m2.e("AdAttitudeAttractView", th6.toString(), null);
        }
        if (view == null || view2 == null || snsAvatarImageView == null) {
            SnsMethodCalculate.markEndTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        } else {
            int width = view2.getWidth();
            int height = view2.getHeight();
            if (width > 0 && height > 0) {
                int[] iArr = new int[2];
                view2.getLocationOnScreen(iArr);
                adAttitudeAttractView.f153623r = iArr[1];
                adAttitudeAttractView.f153624s = height;
                if (!adAttitudeAttractView.f153612d.isFireworkCheerAd()) {
                    adAttitudeAttractView.f153628w = adAttitudeAttractView.f153624s * adAttitudeAttractView.f153612d.getAdXml().adSocialInfo.attractingAnimationInfo.f447910c;
                }
                int[] iArr2 = new int[2];
                snsAvatarImageView.getLocationOnScreen(iArr2);
                int i16 = iArr2[0];
                adAttitudeAttractView.f153626u = i16 - adAttitudeAttractView.f153629x;
                adAttitudeAttractView.f153627v = i16 + adAttitudeAttractView.f153630y + width + adAttitudeAttractView.f153631z;
                WindowManager windowManager = (WindowManager) adAttitudeAttractView.getContext().getSystemService("window");
                adAttitudeAttractView.f153621p = Math.min(windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight());
                int[] iArr3 = new int[2];
                view.getLocationOnScreen(iArr3);
                adAttitudeAttractView.f153625t = iArr3[1];
                int[] iArr4 = new int[2];
                adAttitudeAttractView.getLocationOnScreen(iArr4);
                adAttitudeAttractView.setLeftMarginOff(iArr4[0]);
                adAttitudeAttractView.setTopMarginOff(iArr4[1] - iArr3[1]);
                if (adAttitudeAttractView.f153613e.T.f386201a != 0 || (view3 = adAttitudeAttractView.f153618m) == null) {
                    adAttitudeAttractView.f153622q = view.getHeight();
                } else {
                    int[] iArr5 = new int[2];
                    view3.getLocationOnScreen(iArr5);
                    adAttitudeAttractView.f153622q = iArr5[1] - iArr3[1];
                }
                if (adAttitudeAttractView.f153613e.T.f386201a == 0) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) adAttitudeAttractView.getLayoutParams();
                    layoutParams.width = adAttitudeAttractView.f153621p;
                    layoutParams.height = adAttitudeAttractView.f153622q;
                } else {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) adAttitudeAttractView.getLayoutParams();
                    layoutParams2.width = adAttitudeAttractView.f153621p;
                    layoutParams2.height = adAttitudeAttractView.f153622q;
                }
                m2.j("AdAttitudeAttractView", "adAttitudeAttractView calcPagPlayViewParams width is " + adAttitudeAttractView.f153621p + ", height is " + adAttitudeAttractView.f153622q, null);
                ViewParent parent = adAttitudeAttractView.getParent();
                if (parent instanceof FrameLayout) {
                    FrameLayout frameLayout = (FrameLayout) parent;
                    frameLayout.setClipChildren(false);
                    frameLayout.setClipToPadding(false);
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
                    if (layoutParams3.width == 0) {
                        layoutParams3.width = -1;
                    }
                    if (layoutParams3.height == 0) {
                        layoutParams3.height = -1;
                    }
                }
                adAttitudeAttractView.e();
                adAttitudeAttractView.requestLayout();
                SnsMethodCalculate.markEndTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            }
            SnsMethodCalculate.markEndTimeMs("calcPagPlayViewParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        }
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    private void setLeftMarginOff(int i16) {
        SnsMethodCalculate.markStartTimeMs("setLeftMarginOff", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        if (this.f153613e.T.f386201a == 0) {
            ((RelativeLayout.LayoutParams) getLayoutParams()).leftMargin -= i16;
        } else {
            ((FrameLayout.LayoutParams) getLayoutParams()).leftMargin -= i16;
        }
        SnsMethodCalculate.markEndTimeMs("setLeftMarginOff", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    private void setTopMarginOff(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTopMarginOff", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        if (this.f153613e.T.f386201a == 0) {
            ((RelativeLayout.LayoutParams) getLayoutParams()).topMargin -= i16;
        } else {
            ((FrameLayout.LayoutParams) getLayoutParams()).topMargin -= i16;
        }
        SnsMethodCalculate.markEndTimeMs("setTopMarginOff", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    @Override // iv3.p4
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onShowAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        if (!this.f153615g.f()) {
            m2.j("AdAttitudeAttractView", "onShowAttitude but mAdAttractShowAnim is not playing so return", null);
            SnsMethodCalculate.markEndTimeMs("onShowAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.addListener(new f(this));
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("onShowAttitude", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("calcPagViewDisplayParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        if (this.f153621p <= 0 || this.f153622q <= 0 || this.f153624s <= 0) {
            m2.e("AdAttitudeAttractView", "start play pagView, but can not calcPagViewDisplayParams, mWidth or mHeight or mContentContainerHeight <= 0", null);
            SnsMethodCalculate.markEndTimeMs("calcPagViewDisplayParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f153615g.getLayoutParams();
        int i16 = this.f153621p;
        layoutParams.width = i16;
        layoutParams.height = (i16 * this.f153620o) / this.f153619n;
        this.f153615g.setLayoutParams(layoutParams);
        float f16 = ((this.f153623r + (this.f153624s / 2)) - (this.f153625t + (layoutParams.height / 2))) + this.f153628w;
        int i17 = ((this.f153627v + this.f153626u) - this.f153621p) / 2;
        m2.j("AdAttitudeAttractView", "offsetX is " + i17 + ", offsetY is " + f16 + ", showAnimLayoutParams height is " + layoutParams.height + ", mSnsLinearContentRightX is " + this.f153627v + ", mSnsLinearContentLeftX is " + this.f153626u + ", mWidth is " + this.f153621p, null);
        this.f153615g.setTranslationX((float) i17);
        this.f153615g.setTranslationY(f16);
        SnsMethodCalculate.markEndTimeMs("calcPagViewDisplayParams", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    public final boolean f() {
        String str;
        SnsMethodCalculate.markStartTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        SnsInfo snsInfo = this.f153612d;
        boolean z16 = false;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            return false;
        }
        String strA = snsInfo.getAdXml().adSocialInfo.a();
        boolean z17 = x8.f182599a;
        if (strA == null) {
            strA = "";
        }
        if (strA.equals(this.B) && this.A) {
            m2.j("AdAttitudeAttractView", "checkPAGFileDownload, return true directly", null);
            SnsMethodCalculate.markEndTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            return true;
        }
        SnsMethodCalculate.markStartTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        SnsInfo snsInfo2 = this.f153612d;
        if (snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        } else {
            String strA2 = snsInfo2.getAdXml().adSocialInfo.a();
            if (strA2 == null) {
                strA2 = "";
            }
            c cVar = this.f153612d.getAdXml().adSocialInfo;
            cVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getAttractPagMd5", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            p pVar = cVar.f447926m;
            if (pVar == null || pVar.a() == null) {
                b bVar = cVar.attractingAnimationInfo;
                if (bVar != null) {
                    str = bVar.f447909b;
                    SnsMethodCalculate.markEndTimeMs("getAttractPagMd5", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
                } else {
                    SnsMethodCalculate.markEndTimeMs("getAttractPagMd5", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
                    str = null;
                }
            } else {
                e eVarA = cVar.f447926m.a();
                eVarA.getClass();
                SnsMethodCalculate.markStartTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
                str = eVarA.f447937b;
                SnsMethodCalculate.markEndTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
                SnsMethodCalculate.markEndTimeMs("getAttractPagMd5", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            }
            String strB = l0.b(strA2, str != null ? str : "");
            this.B = strA2;
            this.A = false;
            if (TextUtils.isEmpty(strB)) {
                l0.a(strA2);
                m2.j("AdAttitudeAttractView", "initPagAnimViewData, start download pagFile", null);
                g0.INSTANCE.y(1612, 101);
                if (!this.D) {
                    k kVar = new k();
                    kVar.c(x0.V(this.f153612d), this.f153612d.getAdInfo(this.f153613e.T.f386201a).uxInfo, this.f153613e.T.f386201a, 0, 1);
                    t0.a(kVar);
                }
                this.D = true;
                SnsMethodCalculate.markEndTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            } else {
                if (this.f153615g.getUseRfx()) {
                    RfxPagFile rfxPagFileLoad = RfxPagFile.Load(l0.e(strB));
                    this.f153619n = rfxPagFileLoad.width();
                    this.f153620o = rfxPagFileLoad.height();
                    this.f153615g.setComposition(rfxPagFileLoad);
                } else {
                    PAGFile pAGFileLoad = PAGFile.Load(l0.e(strB));
                    this.f153619n = pAGFileLoad.width();
                    this.f153620o = pAGFileLoad.height();
                    this.f153615g.setComposition(pAGFileLoad);
                }
                this.f153615g.setScaleMode(3);
                this.f153615g.setRepeatCount(1);
                this.A = true;
                m2.j("AdAttitudeAttractView", "initPagAnimViewData, use server file", null);
                SnsMethodCalculate.markEndTimeMs("initPagAnimViewData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkPAGFileDownload", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        return z16;
    }

    public final void g() {
        SnsMethodCalculate.markStartTimeMs("startListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        if (this.f153612d.isFireworkCheerAd()) {
            m2.j("AdAttitudeAttractView", "mSnsInfo isFireworkCheerAd!", null);
            SnsMethodCalculate.markEndTimeMs("startListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            return;
        }
        if (!this.C) {
            this.C = true;
            this.f153615g.a(this.F);
            m2.j("AdAttitudeAttractView", "startListenPagView", null);
        }
        SnsMethodCalculate.markEndTimeMs("startListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    public i2 getCheerPagIsPlayedFlow() {
        SnsMethodCalculate.markStartTimeMs("getCheerPagIsPlayedFlow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        i2 i2Var = this.E;
        SnsMethodCalculate.markEndTimeMs("getCheerPagIsPlayedFlow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        return i2Var;
    }

    public void h(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("startPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("startPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            return;
        }
        try {
            d dVar = this.f153613e;
            if (dVar.T.f386201a == 0 && this.f153618m == null) {
                this.f153618m = dVar.f386233x.findViewById(R.id.f39612qh);
            }
            g0.INSTANCE.y(1612, 100);
            if (!f() || this.f153619n <= 0 || this.f153620o <= 0) {
                m2.s("AdAttitudeAttractView", "attract pag file width or height <= 0 or may be download attract pag file", null);
            } else {
                this.f153616h = true;
                ((g3) this.E).i(Boolean.TRUE);
                this.f153615g.setProgress(0.0d);
                setAlpha(1.0f);
                setVisibility(0);
                SnsMethodCalculate.markStartTimeMs("resizePagViewUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.G;
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
                getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
                SnsMethodCalculate.markEndTimeMs("resizePagViewUI", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
                g();
                m2.j("AdAttitudeAttractView", "mPagFileWidth is " + this.f153619n + ", mPagFileHeight is " + this.f153620o, null);
                this.f153615g.post(new iv3.b(this));
                k kVar = new k();
                kVar.c(x0.V(snsInfo), snsInfo.getAdInfo(this.f153613e.T.f386201a).uxInfo, this.f153613e.T.f386201a, 1, 0);
                t0.a(kVar);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("startPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("stopListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        try {
            if (this.C) {
                this.C = false;
                this.f153615g.i(this.F);
                m2.j("AdAttitudeAttractView", "stopListenPagView", null);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("stopListenPagView", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    public final void j() {
        SnsMethodCalculate.markStartTimeMs("stopPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        try {
            i();
            setVisibility(8);
            this.f153615g.post(new iv3.c(this));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("stopPAGAnimating", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        super.onConfigurationChanged(configuration);
        int i16 = configuration.orientation;
        j();
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        d dVar;
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        try {
            super.onDetachedFromWindow();
            m2.j("AdAttitudeAttractView", "onDetachedFromWindow", null);
            this.f153616h = false;
            ((g3) this.E).i(Boolean.FALSE);
            this.D = false;
            j();
            getViewTreeObserver().removeOnPreDrawListener(this.G);
            dVar = this.f153613e;
        } catch (Throwable unused) {
        }
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            return;
        }
        if (dVar.T.f386201a == 0) {
            this.f153617i = "";
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        try {
            super.onFinishInflate();
            MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.f42575ko2);
            this.f153615g = mMPAGView;
            boolean z16 = true;
            if (qy1.d.g().c(new RepairerConfigRfxSnsSwitch()) != 1) {
                z16 = false;
            }
            mMPAGView.o(z16);
            Object obj = this.f153614f;
            if (obj instanceof y) {
                ((y) obj).getLifecycle().a(this);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    @androidx.lifecycle.l0(m.ON_PAUSE)
    public void onUIPause() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        try {
            m2.j("AdAttitudeAttractView", "onUIPause", null);
            j();
            getViewTreeObserver().removeOnPreDrawListener(this.G);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
    }

    public AdAttitudeAttractView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdAttitudeAttractView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153616h = false;
        this.C = false;
        this.D = false;
        this.E = h3.a(Boolean.FALSE);
        this.F = new a(this);
        this.G = new iv3.d(this);
        this.f153614f = context;
    }
}
