package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.Scroller;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes4.dex */
public class ScrollableLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f161085d;

    /* renamed from: e, reason: collision with root package name */
    public int f161086e;

    /* renamed from: f, reason: collision with root package name */
    public Scroller f161087f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f161088g;

    /* renamed from: h, reason: collision with root package name */
    public View f161089h;

    /* renamed from: i, reason: collision with root package name */
    public int f161090i;

    /* renamed from: m, reason: collision with root package name */
    public int f161091m;

    /* renamed from: n, reason: collision with root package name */
    public int f161092n;

    /* renamed from: o, reason: collision with root package name */
    public int f161093o;

    /* renamed from: p, reason: collision with root package name */
    public int f161094p;

    /* renamed from: q, reason: collision with root package name */
    public int f161095q;

    /* renamed from: r, reason: collision with root package name */
    public int f161096r;

    /* renamed from: s, reason: collision with root package name */
    public int f161097s;

    /* renamed from: t, reason: collision with root package name */
    public f1 f161098t;

    /* renamed from: u, reason: collision with root package name */
    public d1 f161099u;

    public ScrollableLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final boolean a(View view, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("inChild", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        boolean z16 = false;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("inChild", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            return false;
        }
        int scrollY = getScrollY();
        if (i17 >= view.getTop() - scrollY && i17 < view.getBottom() - scrollY && i16 >= view.getLeft() && i16 < view.getRight()) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("inChild", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        return z16;
    }

    public final boolean b(MotionEvent motionEvent) {
        int iFindPointerIndex;
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        int action = motionEvent.getAction();
        if (action == 2 && this.f161088g) {
            SnsMethodCalculate.markEndTimeMs("onInterceptTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            return true;
        }
        int i16 = action & 255;
        boolean z16 = false;
        if (i16 == 0) {
            SnsMethodCalculate.markStartTimeMs("onInterceptTouchActionDown", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            this.f161096r = getScrollY();
            if (a(this.f161089h, x16, y16)) {
                this.f161095q = motionEvent.getPointerId(0);
                this.f161090i = y16;
                this.f161088g = !this.f161087f.isFinished();
                SnsMethodCalculate.markStartTimeMs("computeRealScrollY", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                int i17 = this.f161091m;
                if (i17 <= 0) {
                    i17 = this.f161092n / 3;
                }
                this.f161093o = this.f161092n + i17;
                this.f161094p = -i17;
                SnsMethodCalculate.markEndTimeMs("computeRealScrollY", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            } else {
                this.f161088g = false;
            }
            m2.j("ScrollLinearLayout", "the onInterceptTouchActionDown is called " + this.f161088g + ", mScrollYWhenTouchDown = " + this.f161096r, null);
            boolean z17 = this.f161088g;
            SnsMethodCalculate.markEndTimeMs("onInterceptTouchActionDown", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            SnsMethodCalculate.markEndTimeMs("onInterceptTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            return z17;
        }
        if (i16 != 1) {
            if (i16 == 2) {
                SnsMethodCalculate.markStartTimeMs("onInterceptTouchActionMove", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                int i18 = this.f161095q;
                if (i18 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i18)) >= 0) {
                    motionEvent.getX(iFindPointerIndex);
                    int y17 = (int) motionEvent.getY(iFindPointerIndex);
                    int i19 = y17 - this.f161090i;
                    int scrollY = getScrollY();
                    if (Math.abs(i19) >= this.f161085d) {
                        d1 d1Var = this.f161099u;
                        if (d1Var != null) {
                            SnsMethodCalculate.markStartTimeMs("isChildCanScrollDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$2");
                            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
                            boolean z18 = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a0) d1Var).f155304a.B;
                            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
                            SnsMethodCalculate.markEndTimeMs("isChildCanScrollDown", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$2");
                            z16 = z18;
                        }
                        this.f161090i = y17;
                        if ((i19 < 0 && scrollY <= 0) || (i19 > 0 && scrollY >= this.f161092n && !z16)) {
                            this.f161088g = true;
                        }
                    }
                }
                m2.j("ScrollLinearLayout", "the onInterceptTouchActionMove is called " + this.f161088g, null);
                boolean z19 = this.f161088g;
                SnsMethodCalculate.markEndTimeMs("onInterceptTouchActionMove", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                SnsMethodCalculate.markEndTimeMs("onInterceptTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                return z19;
            }
            if (i16 != 3) {
                SnsMethodCalculate.markEndTimeMs("onInterceptTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                return false;
            }
        }
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchActionUpOrCancel", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        this.f161088g = false;
        this.f161095q = -1;
        m2.j("ScrollLinearLayout", "the onInterceptTouchActionUpOrCancel is called " + this.f161088g, null);
        boolean z26 = this.f161088g;
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchActionUpOrCancel", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        return z26;
    }

    public final boolean c(MotionEvent motionEvent) {
        int i16;
        int i17;
        int i18;
        SnsMethodCalculate.markStartTimeMs("onTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        int actionMasked = motionEvent.getActionMasked();
        boolean z16 = false;
        boolean z17 = true;
        if (actionMasked == 0) {
            SnsMethodCalculate.markStartTimeMs("onTouchActionDown", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            if (a(this.f161089h, x16, y16)) {
                this.f161088g = true ^ this.f161087f.isFinished();
                if (!this.f161087f.isFinished()) {
                    this.f161087f.abortAnimation();
                }
                this.f161090i = y16;
                this.f161095q = motionEvent.getPointerId(0);
                m2.j("ScrollLinearLayout", "the onTouchActionDown is called " + this.f161088g, null);
                z16 = this.f161088g;
                SnsMethodCalculate.markEndTimeMs("onTouchActionDown", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            } else {
                SnsMethodCalculate.markEndTimeMs("onTouchActionDown", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            }
            SnsMethodCalculate.markEndTimeMs("onTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
            return z16;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                SnsMethodCalculate.markStartTimeMs("onTouchActionMove", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f161095q);
                if (iFindPointerIndex < 0) {
                    m2.e("ScrollLinearLayout", "Invalid pointerId=" + this.f161095q + " in onTouchEvent", null);
                    SnsMethodCalculate.markEndTimeMs("onTouchActionMove", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                } else {
                    motionEvent.getX(iFindPointerIndex);
                    int y17 = (int) motionEvent.getY(iFindPointerIndex);
                    int i19 = y17 - this.f161090i;
                    if (!this.f161088g) {
                        int iAbs = Math.abs(i19);
                        int i26 = this.f161085d;
                        if (iAbs >= i26) {
                            this.f161088g = true;
                            i19 = i19 > 0 ? i19 - i26 : i19 + i26;
                        }
                    }
                    int scrollY = getScrollY() - i19;
                    if (this.f161088g && this.f161094p < scrollY && this.f161093o > scrollY) {
                        d(1);
                        scrollBy(0, -i19);
                        this.f161090i = y17;
                    }
                    SnsMethodCalculate.markEndTimeMs("onTouchActionMove", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                }
                SnsMethodCalculate.markEndTimeMs("onTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                return true;
            }
            if (actionMasked != 3) {
                SnsMethodCalculate.markEndTimeMs("onTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                return false;
            }
        }
        SnsMethodCalculate.markStartTimeMs("onTouchActionUpOrCancel", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        int i27 = this.f161096r;
        int scrollY2 = getScrollY();
        int i28 = scrollY2 - i27;
        if (i28 > 0) {
            i16 = this.f161092n - scrollY2;
            if (i28 < this.f161086e) {
                i17 = -scrollY2;
                i18 = i17;
            }
            i18 = i16;
        } else {
            i16 = -scrollY2;
            if (i28 > (-this.f161086e)) {
                i17 = this.f161092n - scrollY2;
                i18 = i17;
            }
            i18 = i16;
        }
        m2.j("ScrollLinearLayout", "the onTouchActionUpOrCancel is called, mScrollYWhenTouchDown = " + i27 + ", currentScrollY = " + scrollY2 + ", yDistance = " + i18, null);
        if (this.f161088g) {
            this.f161087f.startScroll(getScrollX(), scrollY2, 0, i18, TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE);
            invalidate();
            d(2);
        } else {
            d(0);
            z17 = false;
        }
        this.f161088g = false;
        this.f161095q = -1;
        this.f161090i = 0;
        SnsMethodCalculate.markEndTimeMs("onTouchActionUpOrCancel", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        SnsMethodCalculate.markEndTimeMs("onTouchEventInner", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        return z17;
    }

    @Override // android.view.View
    public void computeScroll() {
        SnsMethodCalculate.markStartTimeMs("computeScroll", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        super.computeScroll();
        try {
            if (this.f161087f.computeScrollOffset()) {
                scrollTo(this.f161087f.getCurrX(), this.f161087f.getCurrY());
                invalidate();
            } else if (this.f161097s == 2) {
                m2.j("ScrollLinearLayout", "compute scroll offset is false the currY is " + this.f161087f.getCurrY() + ", the final Y is " + this.f161087f.getFinalY(), null);
                d(0);
            }
        } catch (Throwable unused) {
            m2.s("ScrollLinearLayout", "the compute scroll has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs("computeScroll", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
    }

    public final void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("reportScrollStateChanged", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        if (i16 != this.f161097s) {
            f1 f1Var = this.f161098t;
            if (f1Var != null) {
                int i17 = 1;
                boolean z16 = getScrollY() >= this.f161092n;
                Context context = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k0) f1Var).f155306d;
                SnsMethodCalculate.markStartTimeMs("onScrollChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
                if (i16 == 0) {
                    try {
                        u4.d dVarA = u4.d.a(context);
                        Intent intent = new Intent("com.tencent.mm.adlanding.video.action.PAUSE_OR_RESUME");
                        if (!z16) {
                            i17 = 2;
                        }
                        intent.putExtra("TRY_PAUSE_OR_RESUME", i17);
                        intent.putExtra("identity", context.hashCode());
                        dVarA.c(intent);
                    } catch (Throwable unused) {
                        m2.s("AdLandingFloatWebView", "onScrollChanged method has something wrong", null);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onScrollChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            }
            m2.j("ScrollLinearLayout", "the new state is " + i16, null);
            this.f161097s = i16;
        }
        SnsMethodCalculate.markEndTimeMs("reportScrollStateChanged", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        try {
            if (b(motionEvent)) {
                SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                return true;
            }
        } catch (Throwable unused) {
            m2.e("ScrollLinearLayout", "the onInterceptTouchEventInner has something wrong", null);
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        return zOnInterceptTouchEvent;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        try {
            if (c(motionEvent)) {
                SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
                return true;
            }
        } catch (Throwable unused) {
            m2.e("ScrollLinearLayout", "the onTouchEventInner is called " + this.f161088g, null);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        return zOnTouchEvent;
    }

    public void setChildScrollableListener(d1 d1Var) {
        SnsMethodCalculate.markStartTimeMs("setChildScrollableListener", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        this.f161099u = d1Var;
        SnsMethodCalculate.markEndTimeMs("setChildScrollableListener", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
    }

    public void setDescendantScrollStatusHunter(e1 e1Var) {
        SnsMethodCalculate.markStartTimeMs("setDescendantScrollStatusHunter", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        SnsMethodCalculate.markEndTimeMs("setDescendantScrollStatusHunter", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
    }

    public void setMaxOverScrollOffset(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMaxOverScrollOffset", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        this.f161091m = i16;
        SnsMethodCalculate.markEndTimeMs("setMaxOverScrollOffset", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
    }

    public void setMaxYScrollOffset(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMaxYScrollOffset", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        this.f161092n = i16;
        SnsMethodCalculate.markEndTimeMs("setMaxYScrollOffset", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
    }

    public void setOnScrollStatusListener(f1 f1Var) {
        SnsMethodCalculate.markStartTimeMs("setOnScrollStatusListener", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        this.f161098t = f1Var;
        SnsMethodCalculate.markEndTimeMs("setOnScrollStatusListener", "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f161088g = false;
        this.f161091m = 0;
        this.f161092n = 0;
        this.f161093o = 0;
        this.f161094p = 0;
        this.f161095q = -1;
        this.f161096r = 0;
        this.f161097s = 0;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
        try {
            this.f161087f = new Scroller(context, new DecelerateInterpolator());
            this.f161085d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            setOrientation(1);
            this.f161086e = context.getResources().getDimensionPixelOffset(R.dimen.a_e);
        } catch (Throwable unused) {
            m2.s("ScrollLinearLayout", "the init method has something wrong!", null);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.ScrollableLayout");
    }
}
