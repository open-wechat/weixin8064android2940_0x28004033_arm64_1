package com.tencent.mm.plugin.sns.ad.landingpage.halfscreen;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import rs3.b;
import rs3.f;
import rs3.i;
import rs3.j;
import rs3.k;
import rs3.l;
import rs3.m;
import rs3.n;

/* loaded from: classes4.dex */
public class AdLandingPageHalfScreenContainer extends RoundedCornerFrameLayout {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f153321x = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f153322g;

    /* renamed from: h, reason: collision with root package name */
    public int f153323h;

    /* renamed from: i, reason: collision with root package name */
    public float f153324i;

    /* renamed from: m, reason: collision with root package name */
    public float f153325m;

    /* renamed from: n, reason: collision with root package name */
    public int f153326n;

    /* renamed from: o, reason: collision with root package name */
    public int f153327o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f153328p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f153329q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f153330r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f153331s;

    /* renamed from: t, reason: collision with root package name */
    public Context f153332t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f153333u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f153334v;

    /* renamed from: w, reason: collision with root package name */
    public n f153335w;

    public AdLandingPageHalfScreenContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f153328p = false;
        this.f153329q = false;
        this.f153330r = false;
        this.f153331s = true;
        this.f153333u = true;
        this.f153334v = false;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        this.f153332t = context;
        this.f153327o = ViewConfiguration.getTouchSlop();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    public static /* synthetic */ n c(AdLandingPageHalfScreenContainer adLandingPageHalfScreenContainer) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        n nVar = adLandingPageHalfScreenContainer.f153335w;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        return nVar;
    }

    private int getCurrentPosition() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        int translationY = (int) getTranslationY();
        SnsMethodCalculate.markEndTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        return translationY;
    }

    private ViewGroup.LayoutParams getModifyLayoutParams() {
        SnsMethodCalculate.markStartTimeMs("getModifyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        SnsMethodCalculate.markEndTimeMs("getModifyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        return layoutParams;
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("doSlideToBottomAnim", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getCurrentPosition(), getHeight());
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new l(this));
        valueAnimatorOfInt.addListener(new m(this));
        if (i.a() && !g()) {
            AdLandingPagesProxy.getInstance().onHalfScreenAnimationChange(false, true);
        }
        valueAnimatorOfInt.start();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.5f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("doSlideToBottomAnim", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0105  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void e() {
        n nVar;
        SnsMethodCalculate.markStartTimeMs("doSlideToTopAnim", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        if (!this.f153333u) {
            SnsMethodCalculate.markEndTimeMs("doSlideToTopAnim", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
            return;
        }
        int currentPosition = getCurrentPosition();
        int i16 = this.f153323h;
        if (currentPosition != i16) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(currentPosition, i16);
            valueAnimatorOfInt.setDuration(150L);
            valueAnimatorOfInt.addUpdateListener(new j(this));
            valueAnimatorOfInt.addListener(new k(this));
            valueAnimatorOfInt.start();
            SnsMethodCalculate.markEndTimeMs("doSlideToTopAnim", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
            return;
        }
        m2.j("LandingPageHalfScreenContainer", "arend doSlideToTopAnim mIsStayTop = " + this.f153328p, null);
        if (!this.f153328p && (nVar = this.f153335w) != null) {
            this.f153328p = true;
            ((b) nVar).a();
        }
        this.f153328p = true;
        SnsMethodCalculate.markEndTimeMs("doSlideToTopAnim", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    public boolean f() {
        int iComputeVerticalScrollOffset;
        SnsMethodCalculate.markStartTimeMs("isChildCanScrollDown", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        n nVar = this.f153335w;
        if (nVar == null) {
            SnsMethodCalculate.markEndTimeMs("isChildCanScrollDown", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
            return false;
        }
        b bVar = (b) nVar;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("isChildCanScrollDown", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
        ContentFragment contentFragmentQ7 = f.a(bVar.f349203a).q7();
        if (contentFragmentQ7 == null) {
            SnsMethodCalculate.markEndTimeMs("isChildCanScrollDown", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
        } else {
            SnsMethodCalculate.markStartTimeMs("canScrollDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            try {
                iComputeVerticalScrollOffset = contentFragmentQ7.C.f368035g.computeVerticalScrollOffset();
            } catch (Exception unused) {
            }
            if (contentFragmentQ7.f156015n) {
                z = iComputeVerticalScrollOffset > 1;
                SnsMethodCalculate.markEndTimeMs("canScrollDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            } else {
                SnsMethodCalculate.markEndTimeMs("canScrollDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                z = true;
            }
            SnsMethodCalculate.markEndTimeMs("isChildCanScrollDown", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
        }
        SnsMethodCalculate.markEndTimeMs("isChildCanScrollDown", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        return z;
    }

    public final boolean g() {
        SnsMethodCalculate.markStartTimeMs("isOpenFromHalfScreenMode", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        Context context = this.f153332t;
        if (!(context instanceof SnsAdNativeLandingPagesUI)) {
            SnsMethodCalculate.markEndTimeMs("isOpenFromHalfScreenMode", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
            return false;
        }
        boolean zU = ((SnsAdNativeLandingPagesUI) context).r7().u();
        SnsMethodCalculate.markEndTimeMs("isOpenFromHalfScreenMode", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        return zU;
    }

    public final void h(int i16) {
        SnsMethodCalculate.markStartTimeMs("notifyHalfScreenPercent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        try {
        } catch (Throwable th6) {
            m2.e("LandingPageHalfScreenContainer", "notifyHalfScreenPercent, exp=" + th6.toString(), null);
        }
        if (i.a() && !g()) {
            int i17 = this.f153322g;
            if (i16 < i17) {
                i16 = i17;
            }
            AdLandingPagesProxy.getInstance().onHalfScreenHeightChange(1.0f - ((getHeight() - i16) / (getHeight() - this.f153322g)));
            SnsMethodCalculate.markEndTimeMs("notifyHalfScreenPercent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
            return;
        }
        SnsMethodCalculate.markEndTimeMs("notifyHalfScreenPercent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    public final void i() {
        SnsMethodCalculate.markStartTimeMs("onSlideToBottom", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        m2.j("LandingPageHalfScreenContainer", "onSlideToBottom, hash=" + hashCode(), null);
        n nVar = this.f153335w;
        if (nVar != null) {
            b bVar = (b) nVar;
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onStartSlideToBottom", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
            f.a(bVar.f349203a).d8();
            SnsMethodCalculate.markEndTimeMs("onStartSlideToBottom", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
        } else {
            d();
        }
        SnsMethodCalculate.markEndTimeMs("onSlideToBottom", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    public final void j(int i16) {
        SnsMethodCalculate.markStartTimeMs("updatePosition", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        setTranslationY(i16);
        n nVar = this.f153335w;
        if (nVar != null) {
            b bVar = (b) nVar;
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onTransYChange", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIA = f.a(bVar.f349203a);
            snsAdNativeLandingPagesUIA.getClass();
            SnsMethodCalculate.markStartTimeMs("getFixedBottomContainer", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            FrameLayout frameLayout = snsAdNativeLandingPagesUIA.K2;
            SnsMethodCalculate.markEndTimeMs("getFixedBottomContainer", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (frameLayout != null && frameLayout.getVisibility() == 0) {
                frameLayout.setTranslationY(-i16);
            }
            SnsMethodCalculate.markEndTimeMs("onTransYChange", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper$2");
        }
        SnsMethodCalculate.markEndTimeMs("updatePosition", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        if (this.f153334v) {
            boolean z16 = this.f153329q;
            SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
            return z16;
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        return zOnInterceptTouchEvent;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        if (this.f153334v) {
            SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        return zOnTouchEvent;
    }

    public void setEnableSlideToTop(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnableSlideToTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        m2.j("LandingPageHalfScreenContainer", "setEnableSlideToTop, enable=" + z16, null);
        this.f153333u = z16;
        SnsMethodCalculate.markEndTimeMs("setEnableSlideToTop", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    public void setHalfScreenListener(n nVar) {
        SnsMethodCalculate.markStartTimeMs("setHalfScreenListener", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        this.f153335w = nVar;
        SnsMethodCalculate.markEndTimeMs("setHalfScreenListener", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    public void setHalfScreenModeEnable(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setHalfScreenModeEnable", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        this.f153334v = z16;
        SnsMethodCalculate.markEndTimeMs("setHalfScreenModeEnable", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }

    public AdLandingPageHalfScreenContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153328p = false;
        this.f153329q = false;
        this.f153330r = false;
        this.f153331s = true;
        this.f153333u = true;
        this.f153334v = false;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
        this.f153332t = context;
        this.f153327o = ViewConfiguration.getTouchSlop();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdLandingPageHalfScreenContainer");
    }
}
