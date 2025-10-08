package com.tencent.mm.plugin.scanner.box;

import an3.a;
import an3.b;
import an3.c;
import an3.d;
import an3.e;
import an3.h;
import an3.i;
import an3.j;
import an3.k;
import an3.l;
import an3.m;
import an3.n;
import an3.q;
import an3.r;
import an3.s;
import an3.t;
import an3.u;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001+B\u001b\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\b'\u0010(B#\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\u0006\u0010)\u001a\u00020\u0002\u00a2\u0006\u0004\b'\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0002H&J\b\u0010\t\u001a\u00020\u0002H&J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0002J\u000e\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0015J\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0015J\u000e\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0015J\u000e\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0015\u00a8\u0006,"}, d2 = {"Lcom/tencent/mm/plugin/scanner/box/BaseBoxDialogView;", "Landroid/widget/RelativeLayout;", "", "getMaxTranslationY", "", "transY", "Loh5/f0;", "setBackgroundTranslationY", "getLayoutId", "getCloseLayoutHeight", "Lan3/u;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setBackgroundListener", "Lan3/r;", "setBackgroundTouchListener", "Lan3/s;", "model", "setBackgroundViewModel", "Lan3/q;", "opView", "setBackgroundOpView", "", "fixed", "setIsFixDialogHeight", "fixedHeight", "setFixDialogHeight", TPReportKeys.Common.COMMON_MEDIA_RATE, "setFixDialogHeightRate", "enableScroll", "setEnableWebViewScroll", "setEnableDialogScroll", "enableScrollRightClose", "setEnableScrollRightClose", "cancel", "setCanceledOnTouchOutside", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "an3/a", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public abstract class BaseBoxDialogView extends RelativeLayout {

    /* renamed from: y1, reason: collision with root package name */
    public static final /* synthetic */ int f149342y1 = 0;
    public float A;
    public float B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f149343J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public int P;
    public int Q;
    public float R;
    public float S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: d, reason: collision with root package name */
    public float f149344d;

    /* renamed from: e, reason: collision with root package name */
    public float f149345e;

    /* renamed from: f, reason: collision with root package name */
    public float f149346f;

    /* renamed from: g, reason: collision with root package name */
    public float f149347g;

    /* renamed from: h, reason: collision with root package name */
    public VelocityTracker f149348h;

    /* renamed from: i, reason: collision with root package name */
    public t f149349i;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f149350l1;

    /* renamed from: m, reason: collision with root package name */
    public View f149351m;

    /* renamed from: n, reason: collision with root package name */
    public View f149352n;

    /* renamed from: o, reason: collision with root package name */
    public BoxWebViewContainer f149353o;

    /* renamed from: p, reason: collision with root package name */
    public View f149354p;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f149355p0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f149356p1;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f149357q;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f149358q1;

    /* renamed from: r, reason: collision with root package name */
    public MMWebView f149359r;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f149360r1;

    /* renamed from: s, reason: collision with root package name */
    public u f149361s;

    /* renamed from: s1, reason: collision with root package name */
    public final ValueAnimator f149362s1;

    /* renamed from: t, reason: collision with root package name */
    public r f149363t;

    /* renamed from: t1, reason: collision with root package name */
    public final a f149364t1;

    /* renamed from: u, reason: collision with root package name */
    public s f149365u;

    /* renamed from: u1, reason: collision with root package name */
    public final a f149366u1;

    /* renamed from: v, reason: collision with root package name */
    public q f149367v;

    /* renamed from: v1, reason: collision with root package name */
    public final DecelerateInterpolator f149368v1;

    /* renamed from: w, reason: collision with root package name */
    public float f149369w;

    /* renamed from: w1, reason: collision with root package name */
    public int f149370w1;

    /* renamed from: x, reason: collision with root package name */
    public float f149371x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f149372x0;

    /* renamed from: x1, reason: collision with root package name */
    public int f149373x1;

    /* renamed from: y, reason: collision with root package name */
    public int f149374y;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f149375y0;

    /* renamed from: z, reason: collision with root package name */
    public float f149376z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseBoxDialogView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* renamed from: getMaxTranslationY, reason: from getter */
    private final int getF149374y() {
        return this.f149374y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBackgroundTranslationY(float f16) {
        s sVar = this.f149365u;
        if (sVar != null) {
            sVar.setBackgroundTransY(f16);
        }
        s sVar2 = this.f149365u;
        if (sVar2 != null) {
            sVar2.setMarkViewTransY(f16 + this.f149371x);
        }
    }

    public final void b(float f16, float f17, long j16, boolean z16) {
        if (f16 == f17) {
            m2.s("MicroMsg.BaseBoxDialogView", "animateDialogVerticalTranslation start equals end and ignore", null);
            return;
        }
        s sVar = this.f149365u;
        float backgroundTransY = sVar != null ? sVar.getBackgroundTransY() : 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.addUpdateListener(new b(this, z16, f16, f17, backgroundTransY));
        valueAnimatorOfFloat.addListener(new c(this, z16));
        valueAnimatorOfFloat.start();
    }

    public final void c(int i16) {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator updateListener;
        float f149374y = getF149374y();
        s sVar = this.f149365u;
        float backgroundTransY = sVar != null ? sVar.getBackgroundTransY() : 0.0f;
        this.U = true;
        this.V = false;
        View view = this.f149352n;
        if (view == null) {
            o.o("dialogContainer");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(f149374y)) == null || (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) == null || (interpolator = duration.setInterpolator(new AccelerateInterpolator())) == null || (listener = interpolator.setListener(new h(this, i16))) == null || (updateListener = listener.setUpdateListener(new i(this, backgroundTransY, 0.0f))) == null) {
            return;
        }
        updateListener.start();
    }

    public abstract View d(View view);

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(float r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.box.BaseBoxDialogView.e(float, boolean):void");
    }

    public final void f() {
        View decorView;
        if (getContext() instanceof Activity) {
            Rect rect = new Rect();
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Window window = ((Activity) context).getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                decorView.getWindowVisibleDisplayFrame(rect);
            }
            this.F = rect.height();
            m2.j("MicroMsg.BaseBoxDialogView", "initWindowVisibleHeight: %s, height: %d, windowVisibleHeight: %d, navigationBarHeight: %d", rect, Integer.valueOf(rect.height()), Integer.valueOf(this.F), Integer.valueOf(this.I));
        }
    }

    public final boolean g() {
        return this.N && (this.P > 0 || this.R > 0.0f);
    }

    public abstract int getCloseLayoutHeight();

    public abstract int getLayoutId();

    public void h(View view) {
        o.g(view, "view");
    }

    public final void i(float f16) {
        float f17 = (1.0f * f16) / this.f149374y;
        u uVar = this.f149361s;
        if (uVar != null) {
            uVar.d(this.f149370w1, f16, f17);
        }
        LinearLayout linearLayout = this.f149357q;
        if (linearLayout != null) {
            linearLayout.setTranslationY(f16 - (this.f149367v != null ? r1.getF149381f() : 0));
        }
        q qVar = this.f149367v;
        if (qVar != null) {
            qVar.getF149381f();
        }
    }

    public final void j() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator updateListener;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator duration;
        this.T = false;
        this.U = true;
        this.f149370w1 = 0;
        float f149374y = getF149374y();
        float f16 = this.B;
        View view = this.f149352n;
        if (view == null) {
            o.o("dialogContainer");
            throw null;
        }
        view.setTranslationY(f149374y);
        View view2 = this.f149352n;
        if (view2 == null) {
            o.o("dialogContainer");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(f16)) != null && (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(this.f149368v1)) != null && (updateListener = interpolator.setUpdateListener(new l(this))) != null && (listener = updateListener.setListener(new m(this, f149374y, f16))) != null && (duration = listener.setDuration(300L)) != null) {
            duration.start();
        }
        ValueAnimator valueAnimator = this.f149362s1;
        valueAnimator.setInterpolator(new DecelerateInterpolator());
        valueAnimator.setDuration(300L);
        a aVar = this.f149364t1;
        valueAnimator.setFloatValues(aVar.f4640a, aVar.f4641b);
        valueAnimator.addUpdateListener(new d(this));
        valueAnimator.addListener(new e(this));
        valueAnimator.setStartDelay(50L);
        valueAnimator.start();
    }

    public final void k(View view, int i16, boolean z16) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i16;
            } else {
                layoutParams = null;
            }
            view.setLayoutParams(layoutParams);
        }
        if (z16) {
            post(new n(view));
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Object[] objArr = new Object[2];
        boolean z16 = false;
        objArr[0] = configuration != null ? Integer.valueOf(configuration.orientation) : null;
        objArr[1] = Integer.valueOf(this.f149373x1);
        m2.j("MicroMsg.BaseBoxDialogView", "onConfigurationChanged newConfig orientation: %s, last: %s", objArr);
        if (configuration != null && this.f149373x1 == configuration.orientation) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        f();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            motionEvent.getAction();
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (zOnInterceptTouchEvent) {
            return zOnInterceptTouchEvent;
        }
        boolean z16 = false;
        if (motionEvent == null) {
            return false;
        }
        if (this.f149348h == null) {
            this.f149348h = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f149348h;
        o.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        VelocityTracker velocityTracker2 = this.f149348h;
        o.d(velocityTracker2);
        velocityTracker2.computeCurrentVelocity(1000);
        VelocityTracker velocityTracker3 = this.f149348h;
        o.d(velocityTracker3);
        int xVelocity = (int) velocityTracker3.getXVelocity();
        VelocityTracker velocityTracker4 = this.f149348h;
        o.d(velocityTracker4);
        int yVelocity = (int) velocityTracker4.getYVelocity();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            motionEvent.getRawX();
            motionEvent.getRawY();
            View view = this.f149352n;
            if (view == null) {
                o.o("dialogContainer");
                throw null;
            }
            view.getTranslationY();
            this.f149346f = motionEvent.getRawX();
            this.f149347g = motionEvent.getRawY();
        } else if (action != 1 && action == 2) {
            float rawX = motionEvent.getRawX() - this.f149346f;
            float rawY = motionEvent.getRawY() - this.f149347g;
            float rawY2 = motionEvent.getRawY();
            View view2 = this.f149352n;
            if (view2 == null) {
                o.o("dialogContainer");
                throw null;
            }
            if (rawY2 >= view2.getTranslationY()) {
                if (Math.abs(rawY) >= 5.0f && this.f149356p1 && Math.abs(rawX) <= 250.0f && Math.abs(yVelocity) > Math.abs(xVelocity) && Math.abs(yVelocity) > 0 && Math.abs(rawY) > Math.abs(rawX)) {
                    m2.j("MicroMsg.BaseBoxDialogView", "ViewPager onInterceptTouchEvent action: %d, dialogContainerCurrentTranslationY: %s", Integer.valueOf(motionEvent.getAction()), Float.valueOf(this.f149376z));
                    if (this.f149376z > this.A || (this.W && rawY >= 0.0f)) {
                        z16 = true;
                    }
                    if (z16) {
                        this.f149355p0 = true;
                    }
                } else if (this.f149358q1) {
                    if (Math.abs(xVelocity) > Math.abs(yVelocity) && rawX > 0.0f && Math.abs(rawX) > Math.abs(rawY) && this.f149346f <= 20.0f) {
                        z16 = true;
                    }
                    if (z16) {
                        this.f149372x0 = true;
                    }
                }
            }
        }
        motionEvent.getAction();
        return z16;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        ViewGroup.LayoutParams layoutParams;
        int i18;
        super.onMeasure(i16, i17);
        if (this.F == 0) {
            f();
        }
        View view = this.f149352n;
        if (view == null) {
            o.o("dialogContainer");
            throw null;
        }
        if (view.getMeasuredHeight() == this.f149374y || !this.f149343J) {
            return;
        }
        View view2 = this.f149352n;
        if (view2 == null) {
            o.o("dialogContainer");
            throw null;
        }
        int measuredHeight = view2.getMeasuredHeight();
        this.f149374y = measuredHeight;
        this.H = Math.max(0, this.G - Math.max(0, this.F - measuredHeight));
        if (g()) {
            this.H = getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv);
        }
        int i19 = this.f149374y;
        int i26 = this.C;
        this.L = (i19 - i26) - this.H;
        this.M = (this.F / 2) - i26;
        View view3 = this.f149351m;
        if (view3 == null) {
            o.o("dialogBg");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = this.F / 2;
        view3.setLayoutParams(layoutParams2);
        boolean zG = g();
        if (zG) {
            int i27 = this.f149374y;
            int i28 = this.P;
            if (i28 > 0) {
                i18 = i28 - this.C;
            } else {
                float f16 = this.R;
                i18 = f16 > 0.0f ? (int) ((f16 * i27) - this.C) : 0;
            }
            int iMin = Math.min(this.L, i18);
            this.Q = iMin;
            if (iMin > 0) {
                this.M = iMin;
            } else {
                zG = false;
            }
        }
        MMWebView mMWebView = this.f149359r;
        int i29 = (mMWebView == null || (layoutParams = mMWebView.getLayoutParams()) == null) ? 0 : layoutParams.height;
        if (zG) {
            if (this.L > this.Q) {
                this.A = Math.max(this.A, this.L - Math.max(r7, this.M));
            }
            MMWebView mMWebView2 = this.f149359r;
            if (mMWebView2 != null) {
                int i36 = mMWebView2.getLayoutParams().height;
                int i37 = this.Q;
                if (i36 != i37) {
                    k(this.f149359r, i37, false);
                    i29 = i37;
                }
            }
            BoxWebViewContainer boxWebViewContainer = this.f149353o;
            if (boxWebViewContainer == null) {
                o.o("webViewContainer");
                throw null;
            }
            int i38 = boxWebViewContainer.getLayoutParams().height;
            int i39 = this.L;
            if (i38 != i39) {
                BoxWebViewContainer boxWebViewContainer2 = this.f149353o;
                if (boxWebViewContainer2 == null) {
                    o.o("webViewContainer");
                    throw null;
                }
                k(boxWebViewContainer2, i39, true);
            }
            View view4 = this.f149352n;
            if (view4 == null) {
                o.o("dialogContainer");
                throw null;
            }
            float translationY = view4.getTranslationY();
            float f17 = this.L - this.Q;
            if (!(translationY == f17)) {
                this.f149376z = f17;
                this.B = f17;
                if (this.V) {
                    View view5 = this.f149352n;
                    if (view5 == null) {
                        o.o("dialogContainer");
                        throw null;
                    }
                    view5.setTranslationY(f17);
                }
            }
        } else {
            MMWebView mMWebView3 = this.f149359r;
            if (mMWebView3 != null) {
                int i46 = mMWebView3.getLayoutParams().height;
                int i47 = this.L;
                if (i46 != i47) {
                    k(this.f149359r, i47, true);
                    i29 = i47;
                }
            }
            View view6 = this.f149352n;
            if (view6 == null) {
                o.o("dialogContainer");
                throw null;
            }
            float translationY2 = view6.getTranslationY();
            float f18 = this.L - this.M;
            if (!(translationY2 == f18)) {
                this.f149376z = f18;
                this.B = f18;
                if (this.V) {
                    View view7 = this.f149352n;
                    if (view7 == null) {
                        o.o("dialogContainer");
                        throw null;
                    }
                    view7.setTranslationY(f18);
                }
            }
        }
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(this.L);
        objArr[1] = Integer.valueOf(this.M);
        View view8 = this.f149352n;
        if (view8 == null) {
            o.o("dialogContainer");
            throw null;
        }
        objArr[2] = Float.valueOf(view8.getTranslationY());
        objArr[3] = Float.valueOf(this.f149376z);
        objArr[4] = Boolean.valueOf(zG);
        objArr[5] = Integer.valueOf(this.Q);
        objArr[6] = Integer.valueOf(i29);
        m2.j("MicroMsg.BaseBoxDialogView", "initWebViewHeight maxWebViewHeight: %d, minWebVieHeight: %d, translationY: %s, dialogContainerCurrentTranslationY: %s, fixedDialog: %b, fixedWebViewHeight: %s, currentWebViewHeight: %s", objArr);
        is4.a.B(getContext());
        View view9 = this.f149352n;
        if (view9 == null) {
            o.o("dialogContainer");
            throw null;
        }
        view9.getMeasuredHeight();
        a aVar = this.f149364t1;
        aVar.f4640a = 0.0f;
        int i48 = (this.F - this.M) - this.C;
        s sVar = this.f149365u;
        float markViewHeight = sVar != null ? sVar.getMarkViewHeight() : 0.0f;
        s sVar2 = this.f149365u;
        float markViewTransY = sVar2 != null ? sVar2.getMarkViewTransY() : 0.0f;
        float f19 = i48 / 2.0f;
        m2.j("MicroMsg.BaseBoxDialogView", "computeHalfScreenAnimationInfo temp: %f, %f, markViewTransY: %f", Float.valueOf(f19), Float.valueOf(this.F / 4.0f), Float.valueOf(markViewTransY));
        float f26 = markViewHeight / 2.0f;
        float f27 = f19 - f26;
        if (markViewTransY > f27) {
            if (markViewTransY >= (this.F - f19) - f26) {
                aVar.f4641b = -this.B;
            } else {
                aVar.f4641b = f27 - this.f149371x;
            }
        }
        a aVar2 = this.f149366u1;
        aVar2.getClass();
        float f28 = aVar.f4641b;
        aVar2.f4640a = f28;
        float f29 = f28 + this.f149371x;
        float f36 = this.G / 2.0f;
        if (f29 <= f36) {
            return;
        }
        float f37 = this.f149374y;
        if (f29 >= (f37 / 2.0f) - f36) {
            aVar2.f4641b = -f37;
        } else {
            s sVar3 = this.f149365u;
            aVar2.f4641b = (aVar.f4641b - f29) - (((sVar3 != null ? sVar3.getMarkViewHeight() : 0.0f) - this.G) / 2.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.box.BaseBoxDialogView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setBackgroundListener(u listener) {
        o.g(listener, "listener");
        this.f149361s = listener;
    }

    public final void setBackgroundOpView(q opView) {
        o.g(opView, "opView");
        this.f149367v = opView;
        if (!(opView instanceof View)) {
            LinearLayout linearLayout = this.f149357q;
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        LinearLayout linearLayout2 = this.f149357q;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        LinearLayout linearLayout3 = this.f149357q;
        if (linearLayout3 != null) {
            Object obj = this.f149367v;
            o.e(obj, "null cannot be cast to non-null type android.view.View");
            linearLayout3.addView((View) obj);
        }
        LinearLayout linearLayout4 = this.f149357q;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(0);
        }
        requestLayout();
    }

    public final void setBackgroundTouchListener(r listener) {
        o.g(listener, "listener");
        this.f149363t = listener;
    }

    public final void setBackgroundViewModel(s model) {
        o.g(model, "model");
        this.f149365u = model;
        this.f149371x = model.getMarkViewTransY();
        s sVar = this.f149365u;
        if (sVar != null) {
            o.d(sVar);
            if (sVar.getMarkViewHeight() > this.G) {
                s sVar2 = this.f149365u;
                o.d(sVar2);
                this.G = (int) sVar2.getMarkViewHeight();
            }
        }
        s sVar3 = this.f149365u;
        if (sVar3 != null) {
            sVar3.getMarkViewTransY();
        }
    }

    public final void setCanceledOnTouchOutside(boolean z16) {
        this.f149360r1 = z16;
        if (z16) {
            View view = this.f149351m;
            if (view == null) {
                o.o("dialogBg");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/box/BaseBoxDialogView", "setCanceledOnTouchOutside", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/box/BaseBoxDialogView", "setCanceledOnTouchOutside", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f149351m;
            if (view2 != null) {
                view2.setOnClickListener(new k(this));
                return;
            } else {
                o.o("dialogBg");
                throw null;
            }
        }
        View view3 = this.f149351m;
        if (view3 == null) {
            o.o("dialogBg");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/box/BaseBoxDialogView", "setCanceledOnTouchOutside", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/scanner/box/BaseBoxDialogView", "setCanceledOnTouchOutside", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f149351m;
        if (view4 != null) {
            view4.setOnClickListener(null);
        } else {
            o.o("dialogBg");
            throw null;
        }
    }

    public final void setEnableDialogScroll(boolean z16) {
        this.f149356p1 = z16;
    }

    public final void setEnableScrollRightClose(boolean z16) {
        this.f149358q1 = z16;
    }

    public final void setEnableWebViewScroll(boolean z16) {
        BoxWebViewContainer boxWebViewContainer = this.f149353o;
        if (boxWebViewContainer != null) {
            boxWebViewContainer.setEnableScroll(z16);
        } else {
            o.o("webViewContainer");
            throw null;
        }
    }

    public final void setFixDialogHeight(int i16) {
        this.P = i16;
    }

    public final void setFixDialogHeightRate(float f16) {
        this.R = f16;
    }

    public final void setIsFixDialogHeight(boolean z16) {
        this.N = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBoxDialogView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f149343J = true;
        this.W = true;
        this.f149350l1 = true;
        this.f149356p1 = true;
        this.f149360r1 = true;
        this.f149362s1 = new ValueAnimator();
        this.f149364t1 = new a(this);
        this.f149366u1 = new a(this);
        this.f149368v1 = new DecelerateInterpolator();
        setFitsSystemWindows(true);
        this.f149373x1 = getResources().getConfiguration().orientation;
        View viewInflate = LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) this, true);
        o.d(viewInflate);
        h(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.cz9);
        o.f(viewFindViewById, "findViewById(...)");
        this.f149352n = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f40699cz0);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f149351m = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.f43828pi0);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f149353o = (BoxWebViewContainer) viewFindViewById3;
        this.f149354p = d(viewInflate);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.aao);
        this.f149357q = linearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        this.I = nk.c(context);
        View view = this.f149351m;
        if (view == null) {
            o.o("dialogBg");
            throw null;
        }
        view.setOnClickListener(new k(this));
        View view2 = this.f149354p;
        if (view2 == null) {
            o.o("closeButton");
            throw null;
        }
        view2.setOnClickListener(new j(this));
        this.E = nk.h(context);
        this.D = is4.a.k(context) + this.E;
        this.C = getCloseLayoutHeight();
        this.G = is4.a.b(context, 50);
        m2.j("MicroMsg.BaseBoxDialogView", "initBoxDialogView orientation: %s, getScreenHeight: %d, statusBarHeight: %d, topEmptyHeight: %d", Integer.valueOf(this.f149373x1), Integer.valueOf(this.D), Integer.valueOf(this.E), Integer.valueOf(this.G));
        View view3 = this.f149352n;
        if (view3 == null) {
            o.o("dialogContainer");
            throw null;
        }
        view3.setTranslationY(this.D);
        f();
    }
}
