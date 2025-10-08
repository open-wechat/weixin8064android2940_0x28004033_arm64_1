package com.tencent.mm.plugin.ball.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.s;
import com.tencent.mm.plugin.ball.service.z;
import com.tencent.mm.plugin.ball.view.FloatBallCollapseView;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.shadow.layout.WxShadowLinearLayout;
import gi1.d;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import je0.c;
import ji1.c0;
import ji1.e0;
import ji1.f0;
import ji1.g0;
import ji1.i;
import ji1.l;
import ji1.r;
import ji1.w;
import ki1.e1;
import ki1.f1;
import ki1.g1;
import ki1.h1;
import ki1.i1;
import ki1.j1;
import ki1.p0;
import ki1.v0;
import kotlin.jvm.internal.o;
import ph5.h0;
import rd5.t0;
import vt.i0;
import xh1.v;
import xh1.x;
import zh1.a0;
import zh1.b0;
import zh1.j;
import zh1.k;
import zq.g;

/* loaded from: classes13.dex */
public class FloatBallView extends FrameLayout implements b0 {

    /* renamed from: n2 */
    public static final int f88097n2 = a.f(a3.f181960a, R.dimen.a06);

    /* renamed from: o2 */
    public static final int f88098o2 = a.f(a3.f181960a, R.dimen.a07);

    /* renamed from: p2 */
    public static final int f88099p2 = a.f(a3.f181960a, R.dimen.a0l);

    /* renamed from: q2 */
    public static final int f88100q2 = a.f(a3.f181960a, R.dimen.a0m);

    /* renamed from: r2 */
    public static final int f88101r2 = a.f(a3.f181960a, R.dimen.bj);

    /* renamed from: s2 */
    public static final int f88102s2 = a.f(a3.f181960a, R.dimen.bl);

    /* renamed from: t2 */
    public static final int f88103t2 = a.f(a3.f181960a, R.dimen.bn);

    /* renamed from: u2 */
    public static final int f88104u2 = a.f(a3.f181960a, R.dimen.dv);

    /* renamed from: v2 */
    public static final int f88105v2 = a.f(a3.f181960a, R.dimen.c8);

    /* renamed from: w2 */
    public static final int f88106w2;

    /* renamed from: x2 */
    public static final int f88107x2;

    /* renamed from: y2 */
    public static final int f88108y2;

    /* renamed from: z2 */
    public static final int f88109z2;
    public FloatBallRoundCornerFrameLayout A;
    public boolean A1;
    public WxShadowLinearLayout B;
    public boolean B1;
    public FrameLayout C;
    public int C1;
    public ImageView D;
    public int D1;
    public FrameLayout E;
    public BallInfo E1;
    public CircleAnimateView F;
    public BallInfo F1;
    public CircleAnimateView G;
    public BallInfo G1;
    public CircleAnimateView H;
    public Point H1;
    public CircleAnimateView I;
    public final Point I1;

    /* renamed from: J */
    public WeImageView f88110J;
    public boolean J1;
    public int K;
    public final int K1;
    public FloatBallCollapseView L;
    public int L1;
    public boolean M;
    public int M1;
    public int N;
    public int N1;
    public boolean O1;
    public int P;
    public float P1;
    public String Q;
    public float Q1;
    public List R;
    public boolean R1;
    public int S;
    public boolean S1;
    public int T;
    public final r T1;
    public LayoutTransition U;
    public final l U1;
    public boolean V;
    public final boolean V1;
    public boolean W;
    public final v0 W1;
    public boolean X1;
    public final Handler Y1;
    public zh1.l Z1;

    /* renamed from: a2 */
    public boolean f88111a2;

    /* renamed from: b2 */
    public boolean f88112b2;

    /* renamed from: c2 */
    public boolean f88113c2;

    /* renamed from: d */
    public int f88114d;

    /* renamed from: d2 */
    public int f88115d2;

    /* renamed from: e */
    public int f88116e;

    /* renamed from: e2 */
    public boolean f88117e2;

    /* renamed from: f */
    public Point f88118f;

    /* renamed from: f2 */
    public boolean f88119f2;

    /* renamed from: g */
    public int f88120g;

    /* renamed from: g2 */
    public final boolean f88121g2;

    /* renamed from: h */
    public int f88122h;

    /* renamed from: h2 */
    public final Handler f88123h2;

    /* renamed from: i */
    public Vibrator f88124i;

    /* renamed from: i2 */
    public final Runnable f88125i2;

    /* renamed from: j2 */
    public boolean f88126j2;

    /* renamed from: k2 */
    public boolean f88127k2;

    /* renamed from: l1 */
    public int f88128l1;

    /* renamed from: l2 */
    public boolean f88129l2;

    /* renamed from: m */
    public ValueAnimator f88130m;

    /* renamed from: m2 */
    public int f88131m2;

    /* renamed from: n */
    public WindowManager f88132n;

    /* renamed from: o */
    public x f88133o;

    /* renamed from: p */
    public final Set f88134p;

    /* renamed from: p0 */
    public int f88135p0;

    /* renamed from: p1 */
    public boolean f88136p1;

    /* renamed from: q */
    public View f88137q;

    /* renamed from: q1 */
    public boolean f88138q1;

    /* renamed from: r */
    public View f88139r;

    /* renamed from: r1 */
    public Point f88140r1;

    /* renamed from: s */
    public LinearLayout f88141s;

    /* renamed from: s1 */
    public final PointF f88142s1;

    /* renamed from: t */
    public FloatBallRoundCornerFrameLayout f88143t;

    /* renamed from: t1 */
    public final Point f88144t1;

    /* renamed from: u */
    public View f88145u;

    /* renamed from: u1 */
    public float f88146u1;

    /* renamed from: v */
    public LinearLayout f88147v;

    /* renamed from: v1 */
    public int f88148v1;

    /* renamed from: w */
    public FrameLayout f88149w;

    /* renamed from: w1 */
    public boolean f88150w1;

    /* renamed from: x */
    public WxShadowLinearLayout f88151x;

    /* renamed from: x0 */
    public int f88152x0;

    /* renamed from: x1 */
    public boolean f88153x1;

    /* renamed from: y */
    public FloatBallBlurView f88154y;

    /* renamed from: y0 */
    public long f88155y0;

    /* renamed from: y1 */
    public boolean f88156y1;

    /* renamed from: z */
    public BaseFloatBallButtonView f88157z;

    /* renamed from: z1 */
    public boolean f88158z1;

    static {
        a.f(a3.f181960a, R.dimen.c9);
        f88106w2 = a.f(a3.f181960a, R.dimen.ca);
        a.f(a3.f181960a, R.dimen.cn);
        f88107x2 = a.h(a3.f181960a, R.dimen.a0n);
        f88108y2 = a.f(a3.f181960a, R.dimen.a05);
        f88109z2 = a.f(a3.f181960a, R.dimen.bn);
    }

    public FloatBallView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(FloatBallView floatBallView, boolean z16) {
        ViewPropertyAnimator duration;
        ViewPropertyAnimator updateListener;
        ViewPropertyAnimator interpolator;
        boolean zG = floatBallView.g();
        m2.j("MicroMsg.FloatBallView", "onIdleStateChange isIdle: %s, last: %s, canEnter: %s", Boolean.valueOf(z16), Boolean.valueOf(floatBallView.X1), Boolean.valueOf(zG));
        if (zG && z16 && !floatBallView.X1) {
            e1 e1Var = new e1(floatBallView);
            g0.a(floatBallView);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = floatBallView.animate();
            if (viewPropertyAnimatorAnimate != null && (duration = viewPropertyAnimatorAnimate.setDuration(100L)) != null && (updateListener = duration.setUpdateListener(new f0(e1Var))) != null && (interpolator = updateListener.setInterpolator(new LinearInterpolator())) != null) {
                interpolator.start();
            }
        } else if (zG && z16) {
            g0.a(floatBallView);
            floatBallView.H0(floatBallView.getIdleAlpha());
        } else if (floatBallView.R1 && floatBallView.X()) {
            floatBallView.H0(1.0f);
        }
        floatBallView.X1 = z16;
    }

    public static void d(FloatBallView floatBallView, int i16) {
        floatBallView.getClass();
        m2.j("MicroMsg.FloatBallView", "switchVoipState state: %d", Integer.valueOf(i16));
        if (i16 == 16) {
            floatBallView.f88114d = (floatBallView.f88114d & (-9)) | 16;
        } else if (i16 == 1024) {
            floatBallView.f88114d = (((floatBallView.f88114d & (-17)) | 8) & (-2049)) | 1024;
        }
        floatBallView.f88116e = floatBallView.f88114d;
    }

    private int getAppBrandVoipBallInfoIndex() {
        if (w.a(this.R)) {
            for (int i16 = 0; i16 < this.R.size(); i16++) {
                BallInfo ballInfo = (BallInfo) this.R.get(i16);
                if (ballInfo != null && ballInfo.f87634d == 17) {
                    return i16;
                }
            }
        }
        return 0;
    }

    private int getCurrentBallHeight() {
        return ((WindowManager.LayoutParams) getLayoutParams()).height;
    }

    private int getCurrentBallX() {
        return ((WindowManager.LayoutParams) getLayoutParams()).x;
    }

    private int getCurrentStateHeight() {
        int iA;
        int iW;
        int i16;
        int i17 = this.f88114d;
        if (F(i17)) {
            iA = r(i17);
            if (C(i17)) {
                iW = q(true);
                i16 = f88102s2;
            } else if (G(i17) || H(i17)) {
                iW = w(false, true);
                i16 = f88103t2;
            }
            iA += iW + (i16 * 2) + f88107x2;
        } else {
            iA = A(i17);
        }
        return e0.a(iA + c0.f280161m + c0.f280163o);
    }

    private int getCurrentStateWidth() {
        int i16 = this.f88114d;
        boolean zF = F(i16);
        Point point = this.I1;
        return e0.a(zF ? e0.a(s(i16) + getHorizontalShadowSize() + point.x) + getExtendWidth() : e0.a(B(i16) + getHorizontalShadowSize() + point.x));
    }

    private float getCustomViewAlphaAnimationStartX() {
        if (this.f88138q1) {
            return -this.f88141s.getPaddingLeft();
        }
        int paddingLeft = (this.f88140r1.x + this.f88141s.getPaddingLeft()) - getLayoutParams().width;
        if (this.f88128l1 == 2 && !this.f88138q1) {
            paddingLeft -= this.C1;
        }
        return paddingLeft;
    }

    private int getExtendWidth() {
        if (!this.f88153x1 || !this.f88150w1) {
            return 0;
        }
        Context context = getContext();
        if (w.f280213a == null) {
            w.f280213a = Boolean.valueOf(oj.u(context, false));
        }
        if (!w.f280213a.booleanValue()) {
            return 0;
        }
        int rotation = this.f88132n.getDefaultDisplay().getRotation();
        boolean z16 = this.f88138q1;
        if (!(z16 && rotation == 1) && (z16 || rotation != 3)) {
            return 0;
        }
        return w.m(getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.Point getFloatBallSizeExceptShadow() {
        /*
            r8 = this;
            int r0 = r8.f88114d
            boolean r0 = r8.c0(r0)
            r1 = 0
            if (r0 == 0) goto L66
            int r0 = r8.f88114d
            boolean r0 = r8.F(r0)
            if (r0 == 0) goto L59
            int r0 = r8.f88114d
            int r0 = r8.s(r0)
            int r2 = r8.f88114d
            int r2 = r8.r(r2)
            int r3 = r8.f88114d
            boolean r3 = r8.C(r3)
            int r4 = com.tencent.mm.plugin.ball.view.FloatBallView.f88107x2
            r5 = 1
            if (r3 == 0) goto L37
            int r1 = q(r5)
            int r3 = com.tencent.mm.plugin.ball.view.FloatBallView.f88102s2
            int r3 = r3 * 2
            int r1 = r1 + r3
        L31:
            int r1 = r1 + r4
            int r1 = r1 + r2
            r7 = r1
            r1 = r0
            r0 = r7
            goto L98
        L37:
            int r3 = r8.f88114d
            boolean r3 = r8.G(r3)
            int r6 = com.tencent.mm.plugin.ball.view.FloatBallView.f88103t2
            if (r3 == 0) goto L49
            int r1 = w(r1, r5)
        L45:
            int r6 = r6 * 2
            int r1 = r1 + r6
            goto L31
        L49:
            int r3 = r8.f88114d
            boolean r3 = r8.H(r3)
            if (r3 == 0) goto L56
            int r1 = w(r1, r5)
            goto L45
        L56:
            r1 = r0
            r0 = r2
            goto L98
        L59:
            int r0 = r8.f88114d
            int r1 = r8.B(r0)
            int r0 = r8.f88114d
            int r0 = r8.A(r0)
            goto L98
        L66:
            int r0 = r8.f88114d
            boolean r0 = r8.F(r0)
            if (r0 == 0) goto L84
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r8.E1
            if (r0 == 0) goto L77
            boolean r0 = r0.P
            if (r0 == 0) goto L77
            goto L97
        L77:
            int r0 = r8.f88114d
            int r1 = r8.s(r0)
            int r0 = r8.f88114d
            int r0 = r8.r(r0)
            goto L98
        L84:
            int r0 = r8.f88114d
            boolean r0 = r8.E(r0)
            if (r0 == 0) goto L97
            int r0 = com.tencent.mm.plugin.ball.view.FloatBallView.f88104u2
            int r1 = r0 * 2
            int r2 = com.tencent.mm.plugin.ball.view.FloatBallView.f88100q2
            int r1 = r1 + r2
            int r0 = r0 * 2
            int r0 = r0 + r2
            goto L98
        L97:
            r0 = r1
        L98:
            android.graphics.Point r2 = new android.graphics.Point
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.view.FloatBallView.getFloatBallSizeExceptShadow():android.graphics.Point");
    }

    private Point getFloatBallViewSize() {
        Point floatBallSizeExceptShadow = getFloatBallSizeExceptShadow();
        int iA = floatBallSizeExceptShadow.x;
        int iA2 = floatBallSizeExceptShadow.y;
        int horizontalShadowSize = getHorizontalShadowSize();
        int verticalShadowSize = getVerticalShadowSize();
        if (iA != 0 && iA2 != 0) {
            int i16 = iA + horizontalShadowSize;
            Point point = this.I1;
            iA = e0.a(i16 + point.x) + getExtendWidth();
            iA2 = e0.a(iA2 + verticalShadowSize + point.y);
        }
        return new Point(iA, iA2);
    }

    private static int getHorizontalShadowSize() {
        return c0.f280164p * 2;
    }

    public float getIdleAlpha() {
        if (X() && this.O1) {
            return 0.4f;
        }
        return T(this.f88114d) ? 0.6f : 1.0f;
    }

    private int getOtherContentViewHeight() {
        if (!c0(this.f88114d)) {
            if (!E(this.f88114d)) {
                return 0;
            }
            return f88100q2 + (f88104u2 * 2);
        }
        if (!F(this.f88114d)) {
            return A(this.f88114d);
        }
        if (C(this.f88114d)) {
            return (f88102s2 * 2) + q(true);
        }
        boolean zG = G(this.f88114d);
        int i16 = f88103t2;
        if (!zG && !H(this.f88114d)) {
            return 0;
        }
        int iW = w(false, true);
        return iW + (i16 * 2);
    }

    private static int getVerticalShadowSize() {
        return c0.f280161m + c0.f280163o;
    }

    public static int q(boolean z16) {
        return z16 ? f88097n2 : f88098o2;
    }

    private void setBlurViewAlpha(float f16) {
        FloatBallBlurView floatBallBlurView = this.f88154y;
        if (floatBallBlurView == null || this.R1) {
            return;
        }
        ImageView imageView = floatBallBlurView.f88045f;
        if (imageView == null) {
            o.o("mBlurImageView");
            throw null;
        }
        if (imageView.getVisibility() != 0) {
            ImageView imageView2 = floatBallBlurView.f88046g;
            if (imageView2 == null) {
                o.o("mTopBlurMask");
                throw null;
            }
            imageView2.setAlpha(floatBallBlurView.f88050n != null ? 1.0f - f16 : 0.0f);
            ImageView imageView3 = floatBallBlurView.f88047h;
            if (imageView3 != null) {
                imageView3.setAlpha(floatBallBlurView.f88050n == null ? 0.0f : 1.0f);
                return;
            } else {
                o.o("mBottomBlurMask");
                throw null;
            }
        }
        ImageView imageView4 = floatBallBlurView.f88046g;
        if (imageView4 == null) {
            o.o("mTopBlurMask");
            throw null;
        }
        imageView4.setAlpha(1.0f - f16);
        ImageView imageView5 = floatBallBlurView.f88047h;
        if (imageView5 != null) {
            imageView5.setAlpha(f16);
        } else {
            o.o("mBottomBlurMask");
            throw null;
        }
    }

    private void setCollapseLayoutAlpha(float f16) {
        if (this.O1) {
            this.f88147v.setAlpha(f16);
        }
    }

    private void setCustomViewButtonLayoutAlpha(float f16) {
        BaseFloatBallButtonView baseFloatBallButtonView = this.f88157z;
        if (baseFloatBallButtonView != null) {
            baseFloatBallButtonView.setAlpha(f16);
        }
    }

    private void setCustomViewLayoutAlpha(float f16) {
        View view = this.f88137q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "setCustomViewLayoutAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatBallView", "setCustomViewLayoutAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    public void setFloatBallAlphaInternal(float f16) {
        setAlpha(f16);
        if (f16 == 0.0f) {
            m2.j("MicroMsg.FloatBallView", "setFloatBallAlphaInternal, GONE", null);
            setVisibility(8);
        } else {
            m2.j("MicroMsg.FloatBallView", "setFloatBallAlphaInternal, VISIBLE, alpha:%s", Float.valueOf(f16));
            setVisibility(0);
        }
    }

    private void setOtherContentViewLayoutAlpha(float f16) {
        WxShadowLinearLayout wxShadowLinearLayout = this.B;
        if (wxShadowLinearLayout != null) {
            wxShadowLinearLayout.setAlpha(f16);
        }
    }

    public static int w(boolean z16, boolean z17) {
        return (z17 || z16) ? f88099p2 : f88100q2;
    }

    public final int A(int i16) {
        int iW;
        int i17;
        if (C(i16)) {
            iW = q(false);
            i17 = f88102s2;
        } else {
            if (!H(i16)) {
                return 0;
            }
            iW = w(false, false);
            i17 = f88104u2;
        }
        return iW + (i17 * 2);
    }

    public final void A0(int i16, boolean z16) {
        m2.j("MicroMsg.FloatBallView", "updateBallRootViewLayout gravity: %d, isSettled: %s", Integer.valueOf(i16), Boolean.valueOf(z16));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f88141s.getLayoutParams();
        layoutParams.gravity = i16;
        this.f88141s.setLayoutParams(layoutParams);
        if (z16 || c0(this.f88114d) || this.A.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams2.gravity = 17;
        this.A.setLayoutParams(layoutParams2);
    }

    public final int B(int i16) {
        int iQ;
        int iW;
        int iW2;
        boolean zM = M(i16);
        int i17 = f88102s2;
        if (zM) {
            return q(false) + (i17 * 2);
        }
        if (S(i16) || (!c0(i16) && E(i16))) {
            return w(false, false) + (f88104u2 * 2);
        }
        boolean zV = V(i16);
        int i18 = f88103t2;
        if (zV) {
            iW2 = w(false, false) * 2;
        } else if (U(i16)) {
            iW2 = w(false, false) * 3;
        } else {
            if (!R(i16)) {
                if (L(i16)) {
                    iQ = q(false) + i17 + i18;
                    iW = w(true, false);
                } else {
                    if (!O(i16) && !N(i16) && !K(i16)) {
                        return 0;
                    }
                    iQ = q(false) + i17 + i18;
                    iW = w(true, false) * 2;
                }
                iW2 = iQ + iW;
                return iW2 + i18;
            }
            iW2 = w(false, false) * 4;
        }
        i18 *= 2;
        return iW2 + i18;
    }

    /* JADX WARN: Removed duplicated region for block: B:291:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int B0(boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.view.FloatBallView.B0(boolean, boolean):int");
    }

    public final boolean C(int i16) {
        return (i16 & 1) != 0;
    }

    public final void C0() {
        if (this.M1 == 0) {
            this.f88141s.setLayoutTransition(null);
            this.f88147v.setVisibility(8);
            return;
        }
        if (this.f88147v.getVisibility() != 0) {
            this.f88147v.setVisibility(0);
            this.f88147v.setAlpha(1.0f);
        }
        if (this.f88121g2) {
            return;
        }
        int i16 = this.M1;
        if (i16 == 3 || i16 == 1) {
            this.K = 0;
            this.f88110J.setRotation(0);
        } else if (i16 == 4 || i16 == 2) {
            this.K = 180;
            this.f88110J.setRotation(180);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:380:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0268 A[EDGE_INSN: B:479:0x0268->B:387:0x0268 BREAK  A[LOOP:5: B:382:0x0254->B:480:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:493:? A[RETURN, SYNTHETIC] */
    @Override // zh1.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D(java.util.List r22, com.tencent.mm.plugin.ball.model.BallInfo r23) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.view.FloatBallView.D(java.util.List, com.tencent.mm.plugin.ball.model.BallInfo):void");
    }

    public final void D0(boolean z16) {
        C0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f88147v.getLayoutParams();
        layoutParams.gravity = (z16 ? 8388613 : 8388611) | 16;
        this.f88147v.setLayoutParams(layoutParams);
    }

    public final boolean E(int i16) {
        return ((i16 & 256) == 0 && (i16 & 512) == 0) ? false : true;
    }

    public final void E0(boolean z16) {
        C0();
        this.f88141s.setLayoutTransition(this.U);
        if (this.M1 == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f88143t.getLayoutParams();
            layoutParams.gravity = z16 ? 8388611 : 8388613;
            this.f88143t.setLayoutParams(layoutParams);
        }
    }

    public final boolean F(int i16) {
        if ((i16 & 8) != 0) {
            return true;
        }
        if ((i16 & 16) != 0) {
            return true;
        }
        return (i16 & 4096) != 0;
    }

    public final void F0(boolean z16, boolean z17, int i16, int i17) {
        int i18 = this.M1;
        if (z17) {
            if (this.f88138q1) {
                this.M1 = 1;
            } else {
                this.M1 = 2;
            }
            s0();
        } else {
            this.M1 = 0;
            this.f88141s.setLayoutTransition(null);
            this.f88147v.setVisibility(8);
        }
        int i19 = this.M1;
        if (i18 != i19) {
            e0(this.E1, i18, i19, i16, i17);
        }
        if (z17) {
            this.N1 = i16;
        } else {
            this.N1 = 0;
        }
    }

    public final boolean G(int i16) {
        return (i16 & 2) != 0;
    }

    public final void G0(boolean z16) {
        if (!z16 || !this.R1 || !X()) {
            p0(false);
        } else {
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
            I0(this.f88138q1, layoutParams.x, layoutParams.y, true, false);
        }
    }

    public final boolean H(int i16) {
        if (G(i16)) {
            return true;
        }
        if ((i16 & 4) != 0) {
            return true;
        }
        if ((i16 & 64) != 0) {
            return true;
        }
        return (i16 & 128) != 0;
    }

    public final void H0(float f16) {
        m2.j("MicroMsg.FloatBallView", "updateCollapseViewAlpha alpha: %s", Float.valueOf(f16));
        FloatBallCollapseView floatBallCollapseView = this.L;
        if (floatBallCollapseView != null) {
            floatBallCollapseView.setAlpha(f16);
        }
    }

    public void I(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(z16));
        arrayList.add(animatorListenerAdapter);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "hide", "(ZLandroid/animation/AnimatorListenerAdapter;)V", this, array);
        G0(false);
        if (getVisibility() == 8) {
            m2.j("MicroMsg.FloatBallView", "hideFloatBallView already hide", null);
            ie0.a.h(this, "com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "hide", "(ZLandroid/animation/AnimatorListenerAdapter;)V");
            return;
        }
        if (!z16 || this.f88133o == null) {
            m2.j("MicroMsg.FloatBallView", "hideFloatBallView without animation", null);
            setVisibility(8);
            if (this.J1) {
                Point point = this.I1;
                try {
                    if (point.x != 0 || point.y != 0) {
                        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
                        int iA = this.f88138q1 ? 0 : layoutParams.x + e0.a(point.x);
                        int iA2 = layoutParams.y + e0.a(point.y);
                        point.x = 0;
                        point.y = 0;
                        T0();
                        y0(iA, iA2, true, false);
                        I0(this.f88138q1, iA, iA2, true, false);
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.FloatBallView", e16, "resetFloatBallViewSizeAndPosition", new Object[0]);
                }
            }
        } else {
            m2.j("MicroMsg.FloatBallView", "hideFloatBallView with animation", null);
            this.f88133o.e(animatorListenerAdapter);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "hide", "(ZLandroid/animation/AnimatorListenerAdapter;)V");
    }

    public final void I0(boolean z16, int i16, int i17, boolean z17, boolean z18) {
        int iY = y(z16, false);
        int iY2 = y(z16, false);
        int i18 = f88109z2;
        int iA = z16 ? iY2 - e0.a((s(this.f88114d) / 2) + i18) : iY2 + e0.a((s(this.f88114d) / 2) + i18);
        float fY = y(z16, true) - iY;
        float fMin = Math.min(1.0f, Math.max(0.0f, ((i16 - iY) * 1.0f) / fY));
        float fMin2 = Math.min(1.0f, Math.max(0.0f, ((iA - iY) * 1.0f) / fY));
        float fMin3 = Math.min(1.0f, Math.max(0.0f, ((i16 - iA) * 1.0f) / (r7 - iA)));
        this.Q1 = 1.0f - ((1.0f - this.P1) * fMin3);
        if (fMin <= fMin2) {
            Y0(Math.min(1.0f, Math.max(0.0f, 1.0f - (fMin / fMin2))));
        } else {
            FloatBallBlurView floatBallBlurView = this.f88154y;
            if (floatBallBlurView != null) {
                ImageView imageView = floatBallBlurView.f88045f;
                if (imageView == null) {
                    o.o("mBlurImageView");
                    throw null;
                }
                if (imageView.getVisibility() != 0) {
                    if (floatBallBlurView.f88050n != null) {
                        ImageView imageView2 = floatBallBlurView.f88046g;
                        if (imageView2 == null) {
                            o.o("mTopBlurMask");
                            throw null;
                        }
                        imageView2.setAlpha(1.0f - fMin3);
                        ImageView imageView3 = floatBallBlurView.f88047h;
                        if (imageView3 == null) {
                            o.o("mBottomBlurMask");
                            throw null;
                        }
                        imageView3.setAlpha(1.0f);
                    } else {
                        ImageView imageView4 = floatBallBlurView.f88046g;
                        if (imageView4 == null) {
                            o.o("mTopBlurMask");
                            throw null;
                        }
                        imageView4.setAlpha(0.0f);
                        ImageView imageView5 = floatBallBlurView.f88047h;
                        if (imageView5 == null) {
                            o.o("mBottomBlurMask");
                            throw null;
                        }
                        imageView5.setAlpha(fMin3);
                    }
                    ImageView imageView6 = floatBallBlurView.f88045f;
                    if (imageView6 == null) {
                        o.o("mBlurImageView");
                        throw null;
                    }
                    imageView6.setAlpha(0.0f);
                } else {
                    ImageView imageView7 = floatBallBlurView.f88046g;
                    if (imageView7 == null) {
                        o.o("mTopBlurMask");
                        throw null;
                    }
                    imageView7.setAlpha(fMin3);
                    ImageView imageView8 = floatBallBlurView.f88047h;
                    if (imageView8 == null) {
                        o.o("mBottomBlurMask");
                        throw null;
                    }
                    imageView8.setAlpha(0.0f);
                    ImageView imageView9 = floatBallBlurView.f88045f;
                    if (imageView9 == null) {
                        o.o("mBlurImageView");
                        throw null;
                    }
                    imageView9.setAlpha(fMin3);
                }
            }
            LinearLayout linearLayout = this.f88147v;
            if (linearLayout != null) {
                linearLayout.setAlpha(fMin3);
            }
        }
        if (fMin >= fMin2 + 0.1d) {
            super.setAlpha(0.0f);
        } else {
            super.setAlpha(1.0f);
        }
        FloatBallCollapseView floatBallCollapseView = this.L;
        if (floatBallCollapseView != null) {
            floatBallCollapseView.d(this.Q1, i16, i17, z16);
            if (this.P1 == 1.0f) {
                p0(fMin > fMin2);
            } else {
                p0(this.Q1 < 1.0f);
            }
        }
        N0(this.Q1);
    }

    public void J(AnimatorListenerAdapter animatorListenerAdapter) {
        m2.j("MicroMsg.FloatBallView", "hideByTranslation", null);
        setNeedTranslateAnimation(false);
        if (getVisibility() == 8) {
            m2.j("MicroMsg.FloatBallView", "hideByTranslation float ball already hide", null);
            return;
        }
        if (this.f88133o != null) {
            boolean Z = Z(((WindowManager.LayoutParams) getLayoutParams()).x);
            x xVar = this.f88133o;
            int currentStateWidth = getCurrentStateWidth();
            View view = xVar.f423804a;
            if (view == null) {
                return;
            }
            if (xVar.c()) {
                m2.j("MicroMsg.FloatBallViewAnimationHandler", "isAnimatingHide", null);
                return;
            }
            if (xVar.d()) {
                m2.j("MicroMsg.FloatBallViewAnimationHandler", "cancel show animator", null);
                xVar.f423805b.cancel();
            }
            Animator animatorA = xVar.a(false, currentStateWidth, Z, new v(xVar, view, animatorListenerAdapter));
            xVar.f423806c = animatorA;
            animatorA.start();
        }
    }

    public final void J0(FrameLayout.LayoutParams layoutParams) {
        int iA = e0.a(q(F(this.f88114d)));
        layoutParams.width = iA;
        layoutParams.height = iA;
        ImageView imageView = this.D;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams2.width = iA;
            layoutParams2.height = iA;
            this.D.setLayoutParams(layoutParams2);
        }
    }

    public final boolean K(int i16) {
        return ((i16 & 128) != 0) && C(i16) && !F(i16);
    }

    public final void K0(int i16) {
        n0(true);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.C.getLayoutParams();
        J0(layoutParams);
        layoutParams.gravity = 8388627;
        int iA = e0.a(f88102s2);
        layoutParams.setMargins(e0.a(i16), iA, iA, iA);
        this.C.setLayoutParams(layoutParams);
    }

    public final boolean L(int i16) {
        return G(i16) && C(i16) && !F(i16);
    }

    public final void L0(int i16) {
        n0(true);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.C.getLayoutParams();
        J0(layoutParams);
        layoutParams.gravity = 8388629;
        int iA = e0.a(f88102s2);
        layoutParams.setMargins(iA, iA, e0.a(i16), iA);
        this.C.setLayoutParams(layoutParams);
    }

    public final boolean M(int i16) {
        return (!C(i16) || F(i16) || H(i16)) ? false : true;
    }

    public final void M0(boolean z16) {
        s(this.f88114d);
        r(this.f88114d);
        N0(this.Q1);
        float fA = e0.a(getResources().getDimensionPixelSize(R.dimen.a0s));
        this.f88151x.setBlurRadius(fA);
        this.B.setBlurRadius(fA);
    }

    public final boolean N(int i16) {
        return ((i16 & 64) != 0) && C(i16) && !F(i16);
    }

    public final void N0(float f16) {
        int iA = e0.a(s(this.f88114d));
        int iA2 = (int) (e0.a(r(this.f88114d)) * f16);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f88149w.getLayoutParams();
        layoutParams.width = iA;
        layoutParams.height = iA2;
        layoutParams.gravity = 16;
        this.f88149w.setLayoutParams(layoutParams);
        g0.e(this.f88145u, iA, iA2);
    }

    public final boolean O(int i16) {
        return ((i16 & 4) != 0) && C(i16) && !F(i16);
    }

    public final void O0(BallInfo ballInfo) {
        int i16;
        int i17;
        int i18;
        int i19;
        Point point;
        Point point2;
        FloatBallCollapseView floatBallCollapseView = this.L;
        if (floatBallCollapseView != null && (point2 = ballInfo.f87639i) != null) {
            floatBallCollapseView.setCustomViewSize(point2);
        }
        Point point3 = ballInfo.f87639i;
        if (point3 == null || (point = this.H1) == null || point3.x != point.x || point3.y != point.y) {
            if (point3 == null) {
                this.H1 = null;
            } else {
                Point point4 = ballInfo.f87639i;
                this.H1 = new Point(point4.x, point4.y);
            }
            this.J1 = true;
            this.V = true;
            Point point5 = this.I1;
            point5.x = 0;
            point5.y = 0;
            d dVar = this.E1.N;
            if (dVar != null) {
                Point point6 = dVar.f247257a;
                Point point7 = dVar.f247258b;
                if (b0(point6) && b0(point7) && (i16 = point6.x) < (i17 = point7.x) && (i18 = point6.y) < (i19 = point7.y)) {
                    point5.x = i17 - i16;
                    point5.y = i19 - i18;
                    this.J1 = false;
                }
            }
            if (this.f88138q1) {
                return;
            }
            this.W = true;
        }
    }

    public final boolean P(int i16) {
        return (!((i16 & 16) != 0) || C(i16) || H(i16)) ? false : true;
    }

    public final void P0(boolean z16, boolean z17, boolean z18, int i16) {
        if (this.f88127k2 == z16 && this.f88129l2 == z17 && this.f88126j2 == z18 && this.f88131m2 == i16) {
            return;
        }
        m2.j("MicroMsg.FloatBallView", "updateFloatBallBackground, isSettled:%s, isDockLeft:%s, isManual:%s, state:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18), Integer.valueOf(i16));
        this.f88131m2 = i16;
        this.f88126j2 = z18;
        this.f88127k2 = z16;
        this.f88129l2 = z17;
        if (z16) {
            this.A.setBackgroundColorMask(z18 ? this.N : this.P);
        } else {
            this.A.setBackgroundColorMask(this.P);
        }
    }

    public final boolean Q(int i16) {
        return (!((i16 & 4096) != 0) || C(i16) || H(i16)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:338:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x030c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q0(boolean r10, boolean r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 987
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.view.FloatBallView.Q0(boolean, boolean, boolean, boolean):void");
    }

    public final boolean R(int i16) {
        return (!((i16 & 128) != 0) || F(i16) || C(i16)) ? false : true;
    }

    public final void R0(boolean z16) {
        if (F(this.f88114d)) {
            View view = this.f88139r;
            int i16 = (C(this.f88114d) || H(this.f88114d)) ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockLeft", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockLeft", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q0(true);
            M0(true);
            if (W(this.f88114d) || P(this.f88114d) || Q(this.f88114d)) {
                View view2 = this.f88139r;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockLeft", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockLeft", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                r0(false);
            } else {
                r0(true);
                V0(z16);
            }
        } else {
            View view3 = this.f88139r;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockLeft", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockLeft", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q0(false);
            r0(true);
            V0(z16);
        }
        if (z16) {
            if (!F(this.f88116e) && F(this.f88114d)) {
                w0(true);
                return;
            }
            if (!F(this.f88116e) || (!(C(this.f88116e) || H(this.f88116e)) || F(this.f88114d))) {
                w0(true);
            } else {
                w0(true);
            }
        }
    }

    public final boolean S(int i16) {
        return (!G(i16) || F(i16) || C(i16)) ? false : true;
    }

    public final void S0(boolean z16) {
        if (F(this.f88114d)) {
            View view = this.f88139r;
            int i16 = (C(this.f88114d) || H(this.f88114d)) ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockRight", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockRight", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q0(true);
            M0(false);
            if (W(this.f88114d) || P(this.f88114d) || Q(this.f88114d)) {
                View view2 = this.f88139r;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockRight", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockRight", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                r0(false);
            } else {
                r0(true);
                W0(z16);
            }
        } else {
            View view3 = this.f88139r;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockRight", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/ball/view/FloatBallView", "updateFloatBallViewLayoutWhenDockRight", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q0(false);
            r0(true);
            W0(z16);
        }
        if (z16) {
            v0();
        }
    }

    public final boolean T(int i16) {
        return S(i16) || V(i16) || U(i16) || R(i16);
    }

    public final void T0() {
        Point floatBallViewSize = getFloatBallViewSize();
        int i16 = floatBallViewSize.x;
        int i17 = floatBallViewSize.y;
        if (this.f88118f == null) {
            this.f88118f = new Point();
        }
        this.f88118f.set(i16, i17);
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        if (i16 == 0 || i17 == 0) {
            layoutParams.width = 0;
            layoutParams.height = 0;
        } else {
            layoutParams.width = i16;
            layoutParams.height = i17;
        }
        try {
            this.f88132n.updateViewLayout(this, layoutParams);
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallView", e16, "updateFloatBallViewSize exception", new Object[0]);
        }
        m2.j("MicroMsg.FloatBallView", "updateFloatBallViewSize, width:%s, height:%s, notify: %b", Integer.valueOf(layoutParams.width), Integer.valueOf(layoutParams.height), Boolean.TRUE);
        Iterator it = ((CopyOnWriteArraySet) this.f88134p).iterator();
        while (it.hasNext()) {
            zh1.e0 e0Var = (zh1.e0) it.next();
            int i18 = layoutParams.x;
            e0Var.a(i18, layoutParams.y, layoutParams.width, layoutParams.height, this.f88112b2, Z(i18), this.M1, 0, this.f88111a2, true);
        }
    }

    public final boolean U(int i16) {
        return (!((i16 & 64) != 0) || F(i16) || C(i16)) ? false : true;
    }

    public final void U0(boolean z16, boolean z17) {
        if (!z16) {
            this.A.setRoundCorner(true);
            return;
        }
        if (F(this.f88114d)) {
            this.A.setRoundCorner(true);
            return;
        }
        FloatBallRoundCornerFrameLayout floatBallRoundCornerFrameLayout = this.A;
        boolean z18 = !z17;
        floatBallRoundCornerFrameLayout.f88087n = false;
        if (floatBallRoundCornerFrameLayout.f88088o == z18 && floatBallRoundCornerFrameLayout.f88089p == z17) {
            return;
        }
        floatBallRoundCornerFrameLayout.f88088o = z18;
        floatBallRoundCornerFrameLayout.f88089p = z17;
        floatBallRoundCornerFrameLayout.c();
        floatBallRoundCornerFrameLayout.invalidate();
    }

    public final boolean V(int i16) {
        return (!((i16 & 4) != 0) || F(i16) || C(i16)) ? false : true;
    }

    public final void V0(boolean z16) {
        U0(z16, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.B.getLayoutParams();
        layoutParams.gravity = 8388627;
        this.B.setLayoutParams(layoutParams);
        X0();
        if (C(this.f88114d) && H(this.f88114d)) {
            K0(B0(true, true));
            return;
        }
        int i16 = this.f88114d;
        if ((C(i16) && F(i16) && !H(i16)) || M(this.f88114d)) {
            o0(false);
            K0(f88102s2);
        } else if (H(this.f88114d)) {
            n0(false);
            B0(true, true);
        }
    }

    public final boolean W(int i16) {
        return (!((i16 & 8) != 0) || C(i16) || H(i16)) ? false : true;
    }

    public final void W0(boolean z16) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.B.getLayoutParams();
        layoutParams.gravity = 8388629;
        this.B.setLayoutParams(layoutParams);
        X0();
        U0(z16, false);
        if (C(this.f88114d) && H(this.f88114d)) {
            L0(B0(false, true));
            return;
        }
        int i16 = this.f88114d;
        if ((C(i16) && F(i16) && !H(i16)) || M(this.f88114d)) {
            o0(false);
            L0(f88102s2);
        } else if (H(this.f88114d)) {
            n0(false);
            B0(false, true);
        }
    }

    public boolean X() {
        return j.a(this.M1);
    }

    public final void X0() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.A.getLayoutParams();
        if (F(this.f88114d)) {
            layoutParams.width = -2;
        } else {
            layoutParams.width = e0.a(B(this.f88114d));
        }
        layoutParams.height = e0.a(getOtherContentViewHeight());
        this.A.setLayoutParams(layoutParams);
    }

    public final boolean Y() {
        return ((i0) ((wt.e0) n0.c(wt.e0.class))).da() != null && ((i0) ((wt.e0) n0.c(wt.e0.class))).da().Z();
    }

    public final void Y0(float f16) {
        setCustomViewLayoutAlpha(f16);
        setCollapseLayoutAlpha(1.0f - f16);
        setCustomViewButtonLayoutAlpha(f16);
        setBlurViewAlpha(f16);
        setOtherContentViewLayoutAlpha(f16);
    }

    public final boolean Z(int i16) {
        return i16 + (getCurrentStateWidth() / 2) <= this.f88140r1.x / 2;
    }

    public boolean a0() {
        FloatBallCollapseView floatBallCollapseView;
        if (getVisibility() == 0) {
            return true;
        }
        if (this.R1 && X() && (floatBallCollapseView = this.L) != null) {
            if (floatBallCollapseView.getVisibility() == 0 && floatBallCollapseView.getAlpha() > 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final boolean b0(Point point) {
        return point != null && point.x > 0 && point.y > 0;
    }

    public final boolean c0(int i16) {
        return (i16 & 32) != 0;
    }

    public final void d0(float f16, float f17) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= this.f88155y0 + 800) {
            m2.j("MicroMsg.FloatBallView", "notifyBallClickedIfNeed, you clicked too fast!", null);
            return;
        }
        this.f88155y0 = jCurrentTimeMillis;
        boolean zX = X();
        Set set = this.f88134p;
        if (zX) {
            m2.j("MicroMsg.FloatBallView", "notifyBallClickedIfNeed, click collapseLayout", null);
            Iterator it = ((CopyOnWriteArraySet) set).iterator();
            while (it.hasNext()) {
                ((zh1.e0) it.next()).c();
            }
            m(true, true, 1);
            return;
        }
        View view = this.f88137q;
        if (view != null && view.getVisibility() == 0 && l((int) f16, (int) f17)) {
            m2.s("MicroMsg.FloatBallView", "notifyBallClickedIfNeed, click voip unexpectedly", null);
            return;
        }
        if (P(this.f88114d) || W(this.f88114d) || Q(this.f88114d)) {
            m2.j("MicroMsg.FloatBallView", "notifyBallClickedIfNeed, ignore click", null);
            return;
        }
        if (c0(this.f88114d)) {
            m2.j("MicroMsg.FloatBallView", "notifyBallClickedIfNeed, wechat in foreground", null);
            k0();
            Iterator it5 = ((CopyOnWriteArraySet) set).iterator();
            while (it5.hasNext()) {
                ((zh1.e0) it5.next()).h();
            }
            return;
        }
        if (this.G1 == null || ((i0) ((wt.e0) n0.c(wt.e0.class))).da() == null) {
            return;
        }
        m2.j("MicroMsg.FloatBallView", "notifyBallClickedIfNeed, you clicked appbrand voip", null);
        this.G1.M.f87677m = 3;
        k0();
        ((i0) ((wt.e0) n0.c(wt.e0.class))).da().b0(this.G1);
    }

    public void e0(BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        if (this.O1) {
            if (j.a(i17)) {
                ballInfo.E = System.currentTimeMillis();
            }
            Iterator it = ((CopyOnWriteArraySet) this.f88134p).iterator();
            while (it.hasNext()) {
                ((zh1.e0) it.next()).b(ballInfo, i16, i17);
            }
            if (j.b(i16) && j.b(i17)) {
                return;
            }
            s sVarE0 = s.E0();
            sVarE0.getClass();
            try {
                synchronized (sVarE0.f87805d) {
                    Set set = (Set) sVarE0.f87805d.get(ballInfo.f87634d);
                    if (w.a(set)) {
                        Iterator it5 = set.iterator();
                        while (it5.hasNext()) {
                            ((zh1.c0) it5.next()).k(ballInfo, i16, i17, i18, i19);
                        }
                    }
                    g.c(a0.class, Integer.valueOf(ballInfo.f87634d), new z(sVarE0, ballInfo, i16, i17, i18, i19));
                    Set set2 = (Set) sVarE0.f87805d.get(0);
                    if (w.a(set2)) {
                        Iterator it6 = set2.iterator();
                        while (it6.hasNext()) {
                            ((zh1.c0) it6.next()).k(ballInfo, i16, i17, i18, i19);
                        }
                    }
                    g.c(a0.class, 0, new com.tencent.mm.plugin.ball.service.a0(sVarE0, ballInfo, i16, i17, i18, i19));
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.FloatBallService", e16, "notifyBallCollapseStateChanged exception", new Object[0]);
            }
        }
    }

    public void f0(int i16, int i17, boolean z16, boolean z17, boolean z18) {
        boolean Z = Z(i16);
        this.f88138q1 = Z;
        FloatBallCollapseView floatBallCollapseView = this.L;
        if (floatBallCollapseView != null && !o.b(floatBallCollapseView.f88069i, Boolean.valueOf(Z))) {
            floatBallCollapseView.f88069i = Boolean.valueOf(Z);
            LinearLayout linearLayout = floatBallCollapseView.f88067g;
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = null;
                } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                    if (Z) {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 8388629;
                    } else {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 8388627;
                    }
                }
                linearLayout.setLayoutParams(layoutParams);
            }
        }
        if (this.f88117e2) {
            boolean z19 = this.f88113c2;
            boolean z26 = this.f88138q1;
            if (z19 != z26) {
                int i18 = z26 ? 4 : 3;
                int i19 = this.M1;
                if (i19 != i18) {
                    e0(this.E1, i19, i18, -1, -1);
                }
                this.L1 = this.M1;
                this.M1 = i18;
                s0();
                m2.j("MicroMsg.FloatBallView", "updateCollapseStateWhenPositionChanged last: %d, current: %d", Integer.valueOf(this.L1), Integer.valueOf(this.M1));
            }
        }
        P0(z16, this.f88138q1, z17, this.f88114d);
        Q0(z16, this.f88138q1, z17, false);
        if (z16) {
            this.f88146u1 = i17 / this.f88140r1.y;
        }
        this.f88148v1 = i17;
        m2.j("MicroMsg.FloatBallView", "notifyBallPositionChanged-normal, x:%s, y:%s, isSettled:%s, isManual:%s, isDockLeft:%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(this.f88138q1));
        Iterator it = ((CopyOnWriteArraySet) this.f88134p).iterator();
        while (it.hasNext()) {
            ((zh1.e0) it.next()).a(i16, i17, getCurrentStateWidth(), getCurrentStateHeight(), z16, this.f88138q1, this.M1, 0, z17, z18);
        }
    }

    public final boolean g() {
        return (this.E1 != null && X() && this.O1) || T(this.f88114d);
    }

    public void g0(Configuration configuration) {
        zh1.l lVar = this.Z1;
        Integer numF = lVar != null ? lVar.f() : null;
        m2.j("MicroMsg.FloatBallView", "onConfigurationChanged, orientation:%d, lastOrientation: %s, otherOrientation: %s", Integer.valueOf(configuration.orientation), Integer.valueOf(this.f88128l1), numF);
        int i16 = configuration.orientation;
        h0(i16, numF != null && i16 == numF.intValue());
        int i17 = configuration.orientation;
        Iterator it = ((CopyOnWriteArraySet) this.f88134p).iterator();
        while (it.hasNext()) {
            ((zh1.e0) it.next()).onOrientationChange(i17);
        }
    }

    public Point getBallPosition() {
        int left;
        int i16;
        int i17;
        int iR;
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        if (layoutParams == null) {
            m2.s("MicroMsg.FloatBallView", "getBallPosition layoutParams is null", null);
            return null;
        }
        boolean z16 = this.f88138q1;
        int i18 = f88107x2;
        if (z16) {
            left = layoutParams.x + c0.f280164p;
            if (F(this.f88114d)) {
                i17 = layoutParams.y + c0.f280161m;
                iR = r(this.f88114d);
                i16 = i17 + iR;
            } else {
                i16 = layoutParams.y;
                i18 = c0.f280161m;
            }
        } else if (F(this.f88114d)) {
            left = layoutParams.x + this.B.getLeft() + c0.f280164p;
            i17 = layoutParams.y + c0.f280161m;
            iR = r(this.f88114d);
            i16 = i17 + iR;
        } else {
            left = layoutParams.x + c0.f280164p;
            i16 = layoutParams.y;
            i18 = c0.f280161m;
        }
        return new Point(left, i16 + i18);
    }

    public int getCurrentCollapseState() {
        int i16 = this.M1;
        if (i16 == -1) {
            k[] kVarArr = k.f444802d;
            return -1;
        }
        if (i16 == 0) {
            k[] kVarArr2 = k.f444802d;
            return 0;
        }
        if (i16 == 1) {
            k[] kVarArr3 = k.f444802d;
            return 1;
        }
        if (i16 == 2) {
            k[] kVarArr4 = k.f444802d;
            return 2;
        }
        if (i16 == 3 || i16 == 4) {
            k[] kVarArr5 = k.f444802d;
            return 3;
        }
        k[] kVarArr6 = k.f444802d;
        return -1;
    }

    public Point getCurrentCustomBallSize() {
        Point point = this.H1;
        int iA = e0.a(point != null ? point.x : 0);
        Point point2 = this.H1;
        return new Point(iA, e0.a(point2 != null ? point2.y : 0));
    }

    public Point getCurrentFloatBallPosition() {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        return new Point(layoutParams.x, layoutParams.y);
    }

    public int getCurrentOrientation() {
        return this.f88128l1;
    }

    public Point getFloatBallCurrentPositionExceptShadow() {
        int iA;
        int i16;
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        int i17 = layoutParams.x;
        int i18 = layoutParams.y;
        int i19 = c0.f280161m;
        int iA2 = i18 + e0.a(i19);
        if (this.L == null || !this.R1 || (!X() && !this.f88117e2)) {
            if (!this.f88117e2 && this.f88138q1) {
                iA = e0.a(f88109z2);
                return new Point(iA, iA2);
            }
            int iA3 = e0.a(c0.f280164p);
            iA = i17 + iA3;
            return new Point(iA, iA2);
        }
        int collapseViewPosY = this.L.getCollapseViewPosY();
        if (!this.f88117e2 && this.f88138q1) {
            i16 = 0;
            return new Point(i16, collapseViewPosY + e0.a(i19));
        }
        int iA4 = e0.a(c0.f280164p);
        i16 = i17 + iA4;
        return new Point(i16, collapseViewPosY + e0.a(i19));
    }

    public Point getFloatBallCurrentSizeExceptShadow() {
        if (this.L != null && this.R1 && (X() || this.f88117e2)) {
            return this.L.getCollapseViewSize();
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        return new Point(layoutParams.width - e0.a(getHorizontalShadowSize()), layoutParams.height - e0.a(getVerticalShadowSize()));
    }

    public Point getFloatBallPosition() {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        if (layoutParams == null) {
            return null;
        }
        if (!this.f88138q1) {
            return new Point(layoutParams.x + c0.f280164p, layoutParams.y + c0.f280161m);
        }
        return new Point(f88109z2, layoutParams.y + c0.f280161m);
    }

    public int getMenuOffsetY() {
        return F(this.f88114d) ? e0.a(r(this.f88114d) + c0.f280161m + f88107x2) : e0.a(f88106w2);
    }

    public int getPositionY() {
        return this.f88148v1;
    }

    public final void h() {
        Point point;
        if (this.O1 && this.f88121g2 && (point = this.H1) != null) {
            int i16 = point.y;
            int i17 = c0.f280153e;
            if (i16 >= i17) {
                this.P1 = (i17 * 1.0f) / e0.a(i16);
                this.R1 = true;
            } else {
                this.P1 = 1.0f;
                this.R1 = true;
            }
            m2.j("MicroMsg.FloatBallView", "checkCustomBallNeedScaleAnimation customBallCollapsedScale: %s, customView height: %s, needAnimateCustomBallScale: %s", Float.valueOf(this.P1), Boolean.valueOf(this.R1), Integer.valueOf(this.H1.y));
        }
    }

    public final void h0(int i16, boolean z16) {
        int i17;
        int iA;
        int iA2;
        int iZ;
        int i18;
        int i19;
        Point point = this.f88140r1;
        this.f88140r1 = oj.h(getContext());
        if (oj.s0() && oj.P(getContext())) {
            this.f88140r1.x = oj.g();
        }
        if (oj.y()) {
            this.f88140r1.x = oj.f();
        }
        m2.j("MicroMsg.FloatBallView", "processOrientationChanged, screenResolution: %s, lastResolution: %s, lastOrientation: %s, checkConflict: %s", this.f88140r1, point, Integer.valueOf(this.f88128l1), Boolean.valueOf(z16));
        if (this.f88128l1 == i16) {
            if (point == null) {
                return;
            }
            int i26 = point.x;
            Point point2 = this.f88140r1;
            if (i26 == point2.x && point.y == point2.y) {
                return;
            }
        }
        this.f88128l1 = i16;
        if (this.f88153x1) {
            this.f88150w1 = true;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        int i27 = layoutParams.x;
        int i28 = (int) (this.f88140r1.y * this.f88146u1);
        boolean z17 = this.O1 && X();
        int iMax = Math.max(Math.min(i27, this.f88140r1.x), 0);
        int iMax2 = Math.max(Math.min(i28, this.f88140r1.y), 0);
        if (this.O1) {
            if (z17) {
                int iS = s(this.f88114d);
                iA2 = this.f88138q1 ? e0.a(((this.D1 + 0) - iS) - c0.f280164p) : (this.f88140r1.x + e0.a((iS + c0.f280164p) - this.D1)) - getLayoutParams().width;
            } else {
                boolean z18 = this.f88138q1;
                int i29 = f88109z2;
                if (z18) {
                    iA2 = e0.a(i29 - c0.f280164p);
                } else {
                    i17 = this.f88140r1.x - getLayoutParams().width;
                    iA = e0.a(c0.f280164p - i29);
                    iA2 = i17 + iA;
                }
            }
        } else if (this.f88138q1) {
            iA2 = 0 - (F(this.f88114d) ? e0.a(c0.f280164p) : e0.a(c0.f280164p));
        } else {
            i17 = this.f88140r1.x - getLayoutParams().width;
            iA = F(this.f88114d) ? e0.a(c0.f280164p) : e0.a(c0.f280164p);
            iA2 = i17 + iA;
        }
        int iO = o(iA2);
        int i36 = this.f88140r1.x;
        int i37 = getLayoutParams().width;
        if (z16) {
            Point point3 = new Point(iMax, iMax2);
            zh1.l lVar = this.Z1;
            Point pointX = null;
            if (lVar != null) {
                Point pointB = lVar.b();
                Point pointC = this.Z1.c();
                boolean zEquals = Boolean.TRUE.equals(this.Z1.e());
                m2.j("MicroMsg.FloatBallView", "getFixedPositionAfterConflictFix-normal otherBallViewSize: %s, otherBallViewPos: %s, otherBallViewDockLeft: %s", pointB, pointC, Boolean.valueOf(zEquals));
                if (pointB != null && (i18 = pointB.x) != 0 && (i19 = pointB.y) != 0 && pointC != null) {
                    pointX = x(point3, pointC.x, pointC.y, i18, i19, zEquals);
                    m2.j("MicroMsg.FloatBallView", "getFixedPositionAfterConflictFix-normal fixedPos: %s", pointX);
                }
            }
            iZ = pointX != null ? pointX.y : z(iMax2);
        } else {
            iZ = z(iMax2);
        }
        int i38 = iZ;
        boolean z19 = iO <= 0;
        m2.j("MicroMsg.FloatBallView", "processOrientationChanged, layoutParams.x: %s, layoutParams.y: %s, stickToLeft:%s, startSticky:[%s, %s]=>[%s, %s]", Integer.valueOf(layoutParams.x), Integer.valueOf(layoutParams.y), Boolean.valueOf(z19), Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(iO), Integer.valueOf(i38));
        FloatBallCollapseView floatBallCollapseView = this.L;
        if (floatBallCollapseView != null) {
            floatBallCollapseView.setExtendWidth(getExtendWidth());
        }
        u0(z19, z17, iMax, iMax2, iO, i38, false, this.N1, 2, false);
    }

    public final void i() {
        if (((i0) ((wt.e0) n0.c(wt.e0.class))).da() != null && ((i0) ((wt.e0) n0.c(wt.e0.class))).da().Z()) {
            m2.s("MicroMsg.FloatBallView", "checkDoTranslateAnimation forceHideAllFloatBall and ignore", null);
            return;
        }
        m2.j("MicroMsg.FloatBallView", "checkDoTranslateAnimation: %s", Boolean.valueOf(this.f88156y1));
        if (this.f88158z1 || !this.f88156y1) {
            return;
        }
        g1 g1Var = new g1(this);
        m2.j("MicroMsg.FloatBallView", "showByTranslation", null);
        setNeedTranslateAnimation(false);
        if (this.f88133o != null) {
            boolean Z = Z(((WindowManager.LayoutParams) getLayoutParams()).x);
            x xVar = this.f88133o;
            int currentStateWidth = getCurrentStateWidth() - c0.f280164p;
            View view = xVar.f423804a;
            if (view == null) {
                return;
            }
            if (xVar.d()) {
                m2.j("MicroMsg.FloatBallViewAnimationHandler", "isAnimatingShow", null);
                return;
            }
            if (xVar.c()) {
                m2.j("MicroMsg.FloatBallViewAnimationHandler", "cancel hide animator", null);
                xVar.f423806c.cancel();
            }
            Animator animatorA = xVar.a(true, currentStateWidth, Z, new xh1.w(xVar, view, g1Var));
            xVar.f423805b = animatorA;
            animatorA.start();
            View view2 = xVar.f423804a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallViewAnimationHandler", "playShowTranslateAnimation", "(IZLandroid/animation/AnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/ball/animation/FloatBallViewAnimationHandler", "playShowTranslateAnimation", "(IZLandroid/animation/AnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view3 = xVar.f423804a;
            if (view3 instanceof FloatBallView) {
                ((FloatBallView) view3).p();
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallViewAnimationHandler", "playShowTranslateAnimation", "(IZLandroid/animation/AnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/ball/animation/FloatBallViewAnimationHandler", "playShowTranslateAnimation", "(IZLandroid/animation/AnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void i0(boolean z16) {
        if (!z16 || c0(this.f88114d)) {
            if (!H(this.f88114d) && !C(this.f88114d)) {
                this.M = false;
                return;
            }
            this.M = !z16;
            this.B.setVisibility(z16 ? 0 : 4);
            if (z16) {
                r0(true);
            }
        }
    }

    public final boolean j(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        PointF pointF = this.f88142s1;
        return Math.abs(rawX - pointF.x) > ((float) this.f88120g) || Math.abs(motionEvent.getRawY() - pointF.y) > ((float) this.f88120g);
    }

    public final void j0(MotionEvent motionEvent) {
        PointF pointF = this.f88142s1;
        pointF.x = motionEvent.getRawX();
        pointF.y = motionEvent.getRawY();
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        Point point = this.f88144t1;
        point.x = layoutParams.x;
        point.y = layoutParams.y;
    }

    public final void k() {
        int i16;
        if (((int) getAlpha()) == 1 && getVisibility() == 0 && (i16 = getResources().getConfiguration().orientation) != this.f88128l1) {
            m2.j("MicroMsg.FloatBallView", "checkOrientationIfNeed currentOrientation: %d, lastOrientation: %d", Integer.valueOf(i16), Integer.valueOf(this.f88128l1));
            h0(i16, false);
        }
    }

    public final void k0() {
        if (this.V1) {
            final v0 v0Var = this.W1;
            Objects.requireNonNull(v0Var);
            ah0.v.W(new Runnable() { // from class: ki1.d1$$c
                @Override // java.lang.Runnable
                public final void run() {
                    v0Var.b();
                }
            });
        }
    }

    public final boolean l(int i16, int i17) {
        View view = this.f88137q;
        if (view == null) {
            return false;
        }
        try {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
            if (layoutParams == null) {
                return false;
            }
            int i18 = layoutParams.x;
            int i19 = layoutParams.y;
            int i26 = iArr[0] + i18;
            int i27 = iArr[1] + i19;
            return new Rect(i26, i27, view.getWidth() + i26, view.getHeight() + i27).contains(i16, i17);
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallView", e16, "checkPositionInCustomView exception", new Object[0]);
            return false;
        }
    }

    public void l0(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(z16));
        arrayList.add(animatorListenerAdapter);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "show", "(ZLandroid/animation/AnimatorListenerAdapter;)V", this, array);
        m0(z16, false, animatorListenerAdapter);
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "show", "(ZLandroid/animation/AnimatorListenerAdapter;)V");
    }

    public final void m(boolean z16, boolean z17, int i16) {
        k0();
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        int iY = y(Z(layoutParams.x), false);
        if (z17) {
            boolean z18 = this.f88138q1;
            int i17 = layoutParams.x;
            int i18 = layoutParams.y;
            t0(z18, false, i17, i18, iY, i18, z16, -1, i16);
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f88143t.getLayoutParams();
        layoutParams2.gravity = this.f88138q1 ? 8388611 : 8388613;
        this.f88143t.setLayoutParams(layoutParams2);
        F0(z16, false, -1, i16);
        y0(iY, layoutParams.y, true, z16);
        I0(this.f88138q1, iY, layoutParams.y, true, false);
        Y0(1.0f);
    }

    public void m0(boolean z16, boolean z17, AnimatorListenerAdapter animatorListenerAdapter) {
        G0(this.R1 && X());
        if (getVisibility() == 0 && z17) {
            boolean z18 = this.f88137q != null;
            WxShadowLinearLayout wxShadowLinearLayout = this.f88151x;
            if (wxShadowLinearLayout != null) {
                wxShadowLinearLayout.setAlpha(z18 ? 1.0f : 0.0f);
            }
            m2.j("MicroMsg.FloatBallView", "showFloatBallView already show", null);
            i();
            return;
        }
        if (this.A1 || !z16 || this.f88133o == null) {
            m2.j("MicroMsg.FloatBallView", "showFloatBallView without animation", null);
            setVisibility(0);
        } else {
            m2.j("MicroMsg.FloatBallView", "showFloatBallView with animation", null);
            this.f88133o.f(animatorListenerAdapter);
        }
        s0();
    }

    public void n(boolean z16, boolean z17, int i16) {
        if (X()) {
            if (z16 || (this.O1 && this.N1 == 2)) {
                m(false, z17, i16);
            }
        }
    }

    public final void n0(boolean z16) {
        this.C.setVisibility(z16 ? 0 : 8);
    }

    public final int o(int i16) {
        if (this.f88128l1 != 2) {
            return i16;
        }
        int rotation = this.f88132n.getDefaultDisplay().getRotation();
        w.m(getContext());
        return (this.f88138q1 || rotation != 3) ? i16 : i16 - this.C1;
    }

    public final void o0(boolean z16) {
        this.E.setVisibility(z16 ? 0 : 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ie0.a.a("com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "onAttachedToWindow", "()V", this);
        super.onAttachedToWindow();
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        int iY = y(Z(layoutParams.x), false);
        m2.j("MicroMsg.FloatBallView", "onAttachedToWindow targetX: %s", Integer.valueOf(iY));
        int i16 = layoutParams.x;
        if (i16 != iY) {
            y0(iY, layoutParams.y, true, false);
        } else {
            f0(i16, layoutParams.y, true, false, true);
        }
        if (X()) {
            I0(this.f88138q1, layoutParams.x, layoutParams.y, true, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "onAttachedToWindow", "()V");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        g0(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ie0.a.a("com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "onDetachedFromWindow", "()V", this);
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f88130m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f88130m = null;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/view/FloatBallView", "com/tencent/mm/plugin/ball/view/FloatBallView", "onDetachedFromWindow", "()V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (X()) {
            return true;
        }
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        if (motionEvent.getAction() == 0) {
            j0(motionEvent);
        }
        if (!l(rawX, rawY)) {
            return true;
        }
        if (motionEvent.getAction() != 2) {
            return false;
        }
        return j(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x0124  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r16) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.view.FloatBallView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p() {
        super.setVisibility(0);
    }

    public final void p0(boolean z16) {
        if (this.L == null) {
            return;
        }
        if (!this.R1 || Y()) {
            this.L.b();
        } else {
            H0(z16 ? (this.V1 && this.W1.f289873c) ? getIdleAlpha() : 1.0f : 0.0f);
            ((t0) t0.f344539d).B(new Runnable() { // from class: ki1.d1$$b
                @Override // java.lang.Runnable
                public final void run() {
                    FloatBallView floatBallView = this.f289706d;
                    FloatBallCollapseView floatBallCollapseView = floatBallView.L;
                    if (floatBallCollapseView == null || !floatBallView.R1 || floatBallCollapseView.getVisibility() == 0) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallCollapseView", "quickShow", null);
                    floatBallCollapseView.setVisibility(0);
                }
            });
        }
    }

    public final void q0(boolean z16) {
        if (z16 && this.f88151x.getVisibility() != 0) {
            this.f88151x.setVisibility(0);
            if (this.f88137q == null || this.H1 == null) {
                this.f88151x.setVisibility(4);
            }
        } else if (!z16 && this.f88151x.getVisibility() != 8) {
            this.f88151x.setVisibility(8);
        }
        View view = this.f88137q;
        if (view != null) {
            if (z16 && view.getVisibility() != 0) {
                View view2 = this.f88137q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "showCustomView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/ball/view/FloatBallView", "showCustomView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (z16 || this.f88137q.getVisibility() == 8) {
                return;
            }
            View view3 = this.f88137q;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "showCustomView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/ball/view/FloatBallView", "showCustomView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final int r(int i16) {
        Point point;
        int i17;
        if (!F(i16) || (point = this.H1) == null || point.x <= 0 || (i17 = point.y) <= 0) {
            return 0;
        }
        return i17;
    }

    public final void r0(boolean z16) {
        if (this.M) {
            m2.s("MicroMsg.FloatBallView", "showOtherContentView not show", null);
            this.B.setVisibility(4);
            return;
        }
        this.B.setVisibility(z16 ? 0 : 8);
        if (z16) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.B.getLayoutParams();
            marginLayoutParams.topMargin = F(this.f88114d) ? -e0.a(c0.f280161m + c0.f280163o) : 0;
            this.B.setLayoutParams(marginLayoutParams);
        }
    }

    public final int s(int i16) {
        Point point;
        int i17;
        if (!F(i16) || (point = this.H1) == null || (i17 = point.x) <= 0 || point.y <= 0) {
            return 0;
        }
        return i17;
    }

    public final void s0() {
        if (this.V1) {
            final v0 v0Var = this.W1;
            if (!v0Var.f289873c && g()) {
                Objects.requireNonNull(v0Var);
                ah0.v.W(new Runnable() { // from class: ki1.d1$$h
                    @Override // java.lang.Runnable
                    public final void run() {
                        v0Var.c();
                    }
                });
            }
        }
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        if (!this.V1 || !this.W1.f289873c) {
            super.setAlpha(f16);
        } else if (this.R1 && X()) {
            m2.j("MicroMsg.FloatBallView", "setAlpha isCurrentCollapsed", Float.valueOf(f16));
            super.setAlpha(0.0f);
            H0(getIdleAlpha());
        } else {
            super.setAlpha(getIdleAlpha());
        }
        k();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setCustomView(com.tencent.mm.plugin.ball.model.BallInfo r15) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.view.FloatBallView.setCustomView(com.tencent.mm.plugin.ball.model.BallInfo):void");
    }

    public void setEnableClick(boolean z16) {
        this.B1 = z16;
    }

    public void setFloatBallAlpha(float f16) {
        x xVar = this.f88133o;
        if (!(xVar.d() || xVar.c())) {
            setFloatBallAlphaInternal(f16);
        } else {
            this.f88133o.f423807d.add(new h1(this, f16));
        }
    }

    public void setFloatBallPageAnimating(boolean z16) {
        this.A1 = z16;
        if (z16) {
            this.f88156y1 = false;
            n(true, false, 2);
        }
    }

    public void setFloatBallViewDelegate(zh1.l lVar) {
        this.Z1 = lVar;
    }

    public void setNeedTranslateAnimation(boolean z16) {
        this.f88156y1 = z16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (!this.f88158z1 && Y()) {
            super.setVisibility(8);
            FloatBallCollapseView floatBallCollapseView = this.L;
            if (floatBallCollapseView != null) {
                floatBallCollapseView.b();
                return;
            }
            return;
        }
        if (this.R1 && X()) {
            m2.j("MicroMsg.FloatBallView", "setVisibility isCurrentCollapsed", null);
            super.setVisibility(8);
            this.f88136p1 = true;
            return;
        }
        super.setVisibility(i16);
        int alpha = (int) getAlpha();
        if (alpha != 0 && alpha == 1) {
            this.f88136p1 = true;
            k();
        }
        if (getAlpha() <= 0.0f || !this.W1.f289873c) {
            return;
        }
        this.f88136p1 = true;
    }

    public final int t(MotionEvent motionEvent) {
        return (int) Math.max(Math.min((this.f88144t1.x + motionEvent.getRawX()) - this.f88142s1.x, this.f88140r1.x), -getLayoutParams().width);
    }

    public final void t0(boolean z16, boolean z17, int i16, int i17, int i18, int i19, boolean z18, int i26, int i27) {
        u0(z16, z17, i16, i17, i18, i19, z18, i26, i27, true);
    }

    public final int u(MotionEvent motionEvent) {
        return (int) Math.max(Math.min((this.f88144t1.y + motionEvent.getRawY()) - this.f88142s1.y, this.f88140r1.y), -getLayoutParams().height);
    }

    public final void u0(boolean z16, boolean z17, int i16, int i17, int i18, int i19, boolean z18, int i26, int i27, boolean z19) {
        boolean z26;
        View view;
        m2.j("MicroMsg.FloatBallView", "startStickyAnimation, stickToLeft:%s, needCollapse: %s, startPositionX: %s, targetPositionX: %s, startPositionY: %s, targetPositionY: %scollapseReason: %d, expandReason: %d", Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(i17), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27));
        if (z17) {
            i.a();
        }
        ValueAnimator valueAnimator = this.f88130m;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            m2.j("MicroMsg.FloatBallView", "cancelStickyAnimation", null);
            this.f88130m.cancel();
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f88143t.getLayoutParams();
        if (z16) {
            layoutParams.getMarginEnd();
        } else {
            layoutParams.getMarginStart();
        }
        float customViewAlphaAnimationStartX = getCustomViewAlphaAnimationStartX();
        boolean z27 = true;
        boolean z28 = ((z16 && (((float) i16) > customViewAlphaAnimationStartX ? 1 : (((float) i16) == customViewAlphaAnimationStartX ? 0 : -1)) < 0) || (!z16 && (((float) i16) > customViewAlphaAnimationStartX ? 1 : (((float) i16) == customViewAlphaAnimationStartX ? 0 : -1)) > 0)) && this.E1 != null;
        float alpha = (!z28 || (view = this.f88137q) == null) ? 0.0f : view.getAlpha();
        float f16 = z17 ? 0.0f : 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f88130m = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        float f17 = this.Q1;
        if (this.R1) {
            if (!z17 && f17 >= 1.0f) {
                int iY = y(z16, false);
                if (!z16 ? i16 <= iY : i16 >= iY) {
                    z27 = false;
                }
            }
            z26 = z27;
        } else {
            z26 = false;
        }
        this.f88130m.setDuration(200L);
        this.f88130m.addUpdateListener(new i1(this, i16, i18, i17, i19, z26, z19, z17, z16, z28, alpha, f16));
        this.f88130m.addListener(new j1(this, z17, z18, i26, i27, layoutParams, z19, z26));
        this.f88130m.start();
    }

    public Point v(int i16, int i17) {
        return (this.L != null && this.R1 && (X() || this.f88117e2 || this.S1)) ? this.L.getCollapseViewSize() : new Point(i16 - e0.a(getHorizontalShadowSize()), i17 - e0.a(getVerticalShadowSize()));
    }

    public final boolean v0() {
        Point point = this.f88118f;
        if (point != null && point.x <= 0) {
            m2.j("MicroMsg.FloatBallView", "stickToScreenEdgeIfNeed ignore because of view size = 0", null);
            return false;
        }
        boolean zW0 = w0(this.W);
        this.W = false;
        return zW0;
    }

    public final boolean w0(boolean z16) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        int i16 = layoutParams.x;
        int i17 = layoutParams.y;
        int currentStateWidth = getCurrentStateWidth() + i16;
        int i18 = this.f88140r1.x;
        boolean z17 = false;
        if (!(currentStateWidth != i18) && !z16) {
            return false;
        }
        int iMax = Math.max(Math.min(i16, i18), -getLayoutParams().width);
        int iMax2 = Math.max(Math.min(i17, this.f88140r1.y), 0);
        if (this.O1 && X()) {
            z17 = true;
        }
        int iY = y(Z(iMax), z17);
        int iZ = z(iMax2);
        m2.j("MicroMsg.FloatBallView", "stickToScreenEdgeIfNeed, start:[%s, %s], target:[%s, %s]", Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(iY), Integer.valueOf(iZ));
        if (iMax != iY || iMax2 != iZ) {
            z0(iY, iZ, true, false, true, true);
            I0(this.f88138q1, iY, iZ, true, false);
        }
        return true;
    }

    public final Point x(Point point, int i16, int i17, int i18, int i19, boolean z16) {
        int iC;
        if (point == null) {
            point = getFloatBallCurrentPositionExceptShadow();
        }
        int i26 = point.x;
        int i27 = point.y;
        Point floatBallCurrentSizeExceptShadow = getFloatBallCurrentSizeExceptShadow();
        if (z16 != this.f88113c2) {
            return null;
        }
        int i28 = floatBallCurrentSizeExceptShadow.x;
        boolean z17 = true;
        if (i26 <= i16 ? i26 + i28 <= i16 : i16 + i18 <= i26) {
            z17 = false;
        }
        if (!z17 || (iC = g0.c(i17, i19, i27, floatBallCurrentSizeExceptShadow.y, new di5.l() { // from class: ki1.d1$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                int iIntValue = ((Integer) obj).intValue();
                int i29 = FloatBallView.f88097n2;
                FloatBallView floatBallView = this.f289705d;
                floatBallView.getClass();
                int iA = iIntValue - ji1.e0.a(ji1.c0.f280161m);
                if (floatBallView.L != null && floatBallView.R1 && floatBallView.X()) {
                    iA -= (ji1.e0.a(floatBallView.r(floatBallView.f88114d)) - floatBallView.L.getCollapseViewHeight()) / 2;
                }
                return Boolean.valueOf(floatBallView.z(iA) == iA);
            }
        })) == i27) {
            return null;
        }
        int iA = iC - e0.a(c0.f280161m);
        if (this.R1 && X()) {
            iA -= (e0.a(r(this.f88114d)) - floatBallCurrentSizeExceptShadow.y) / 2;
        }
        return new Point(getCurrentBallX(), iA);
    }

    public final void x0(BallInfo.BallBlurInfo ballBlurInfo) {
        if (ballBlurInfo.f87656f != null) {
            View view = this.f88145u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "updateBallContainerMask", "(Lcom/tencent/mm/plugin/ball/model/BallInfo$BallBlurInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatBallView", "updateBallContainerMask", "(Lcom/tencent/mm/plugin/ball/model/BallInfo$BallBlurInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f88145u;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ball/view/FloatBallView", "updateBallContainerMask", "(Lcom/tencent/mm/plugin/ball/model/BallInfo$BallBlurInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/ball/view/FloatBallView", "updateBallContainerMask", "(Lcom/tencent/mm/plugin/ball/model/BallInfo$BallBlurInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final int y(boolean z16, boolean z17) {
        int i16;
        int iA;
        int iA2;
        if (this.O1) {
            if (z17) {
                int iS = s(this.f88114d);
                iA2 = z16 ? e0.a(((this.D1 + 0) - iS) - c0.f280164p) : (this.f88140r1.x + e0.a((iS + c0.f280164p) - this.D1)) - getLayoutParams().width;
            } else {
                int i17 = f88109z2;
                if (z16) {
                    iA2 = e0.a(i17 - c0.f280164p);
                } else {
                    i16 = this.f88140r1.x - getLayoutParams().width;
                    iA = e0.a(c0.f280164p - i17);
                    iA2 = i16 + iA;
                }
            }
        } else if (z16) {
            iA2 = 0 - (F(this.f88114d) ? e0.a(c0.f280164p) : e0.a(c0.f280164p));
        } else {
            i16 = this.f88140r1.x - getLayoutParams().width;
            iA = F(this.f88114d) ? e0.a(c0.f280164p) : e0.a(c0.f280164p);
            iA2 = i16 + iA;
        }
        int iO = o(iA2);
        int i18 = this.f88140r1.x;
        int i19 = c0.f280149a;
        int i26 = getLayoutParams().width;
        return iO;
    }

    public void y0(int i16, int i17, boolean z16, boolean z17) {
        z0(i16, i17, z16, z17, true, true);
    }

    public final int z(int i16) {
        int currentBallHeight = this.f88140r1.y - getCurrentBallHeight();
        int i17 = c0.f280159k;
        return Math.max(Math.min(i16, currentBallHeight - i17), i17);
    }

    public void z0(int i16, int i17, boolean z16, boolean z17, boolean z18, boolean z19) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
        int i18 = layoutParams.x;
        int i19 = layoutParams.y;
        if (this.f88132n != null) {
            if (i18 == i16 && i19 == i17) {
                return;
            }
            layoutParams.x = i16;
            layoutParams.y = i17;
            try {
                this.f88132n.updateViewLayout(this, layoutParams);
                if (z18) {
                    f0(i16, i17, z16, z17, z19);
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.FloatBallView", th6, "updateBallPosition fail", new Object[0]);
            }
        }
    }

    public FloatBallView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f88114d = 0;
        this.f88116e = 0;
        ViewGroup.LayoutParams layoutParams = null;
        this.f88118f = null;
        this.f88134p = new CopyOnWriteArraySet();
        this.M = false;
        this.S = 0;
        this.T = -1;
        this.V = false;
        this.W = false;
        this.f88135p0 = 0;
        this.f88152x0 = 0;
        this.f88142s1 = new PointF();
        this.f88144t1 = new Point();
        this.f88146u1 = -1.0f;
        this.f88148v1 = 0;
        this.f88150w1 = false;
        this.f88153x1 = true;
        this.f88156y1 = false;
        this.f88158z1 = false;
        this.A1 = false;
        this.B1 = true;
        this.C1 = 0;
        this.D1 = f88108y2;
        this.H1 = null;
        this.I1 = new Point();
        this.J1 = false;
        this.K1 = 16;
        this.L1 = -1;
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = false;
        this.P1 = 1.0f;
        this.Q1 = 1.0f;
        this.R1 = false;
        this.S1 = false;
        r rVar = new r(getContext());
        this.T1 = rVar;
        l lVar = new l(getContext());
        this.U1 = lVar;
        boolean zFa = ((i0) ((wt.e0) n0.c(wt.e0.class))).fa();
        this.V1 = zFa;
        v0 v0Var = new v0("normal");
        this.W1 = v0Var;
        this.X1 = false;
        this.Y1 = new Handler(Looper.getMainLooper());
        this.Z1 = null;
        this.f88111a2 = false;
        this.f88112b2 = false;
        this.f88113c2 = false;
        this.f88115d2 = 0;
        this.f88117e2 = false;
        this.f88119f2 = false;
        boolean zFa2 = ((i0) ((wt.e0) n0.c(wt.e0.class))).fa();
        this.f88121g2 = zFa2;
        this.f88123h2 = new Handler(Looper.getMainLooper());
        this.f88125i2 = new f1(this);
        this.f88126j2 = false;
        this.f88127k2 = false;
        this.f88129l2 = false;
        this.f88131m2 = 0;
        View.inflate(context, R.layout.bo7, this);
        this.N = getContext().getResources().getColor(R.color.BW_0_Alpha_0_1);
        this.P = getContext().getResources().getColor(R.color.a9e);
        if (zFa2) {
            this.D1 = getContext().getResources().getDimensionPixelSize(R.dimen.cn);
            this.f88153x1 = false;
        }
        this.f88141s = (LinearLayout) findViewById(R.id.acz);
        this.f88143t = (FloatBallRoundCornerFrameLayout) findViewById(R.id.ad3);
        this.f88145u = findViewById(R.id.ptz);
        this.C = (FrameLayout) findViewById(R.id.acy);
        this.D = (ImageView) findViewById(R.id.ad4);
        this.f88149w = (FrameLayout) findViewById(R.id.co9);
        this.f88151x = (WxShadowLinearLayout) findViewById(R.id.cpn);
        this.A = (FloatBallRoundCornerFrameLayout) findViewById(R.id.kmu);
        this.B = (WxShadowLinearLayout) findViewById(R.id.kmw);
        this.f88139r = findViewById(R.id.d1a);
        this.E = (FrameLayout) findViewById(R.id.ad0);
        this.F = (CircleAnimateView) findViewById(R.id.of7);
        this.G = (CircleAnimateView) findViewById(R.id.atd);
        this.H = (CircleAnimateView) findViewById(R.id.o60);
        this.I = (CircleAnimateView) findViewById(R.id.gd7);
        FrameLayout ballStateViewContainer = this.E;
        o.g(ballStateViewContainer, "ballStateViewContainer");
        rVar.f280196b = ballStateViewContainer;
        h0.v(rVar.f280197c, new CircleAnimateView[]{this.F, this.G, this.H, this.I});
        ImageView contentImageView = this.D;
        o.g(contentImageView, "contentImageView");
        lVar.f280192e = contentImageView;
        if (zFa2) {
            Context context2 = getContext();
            o.g(context2, "context");
            FloatBallCollapseView floatBallCollapseView = new FloatBallCollapseView(context2, null);
            this.L = floatBallCollapseView;
            floatBallCollapseView.f88070m = this;
            this.f88147v = floatBallCollapseView.getF88067g();
            this.f88110J = this.L.getF88068h();
            this.L.setOnClickListener(new View.OnClickListener() { // from class: ki1.d1$$i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i17 = FloatBallView.f88097n2;
                    FloatBallView floatBallView = this.f289713d;
                    floatBallView.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/ball/view/FloatBallView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", floatBallView, array);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallView", "onCollapseViewClick-normal isCurrentCollapsedState: %s", Boolean.valueOf(floatBallView.X()));
                    if (floatBallView.L.getVisibility() == 0 && floatBallView.X()) {
                        PointF pointF = floatBallView.f88142s1;
                        floatBallView.d0(pointF.x, pointF.y);
                    }
                    ie0.a.h(floatBallView, "com/tencent/mm/plugin/ball/view/FloatBallView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        } else {
            this.f88147v = (LinearLayout) findViewById(R.id.ad2);
            WeImageView weImageView = (WeImageView) findViewById(R.id.ad1);
            this.f88110J = weImageView;
            g0.e(weImageView, e0.a(getResources().getDimensionPixelSize(R.dimen.a04)), e0.a(getResources().getDimensionPixelSize(R.dimen.a03)));
            LinearLayout linearLayout = this.f88147v;
            int iA = e0.a(getResources().getDimensionPixelSize(R.dimen.a05));
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = iA;
                } else {
                    layoutParams2 = null;
                }
                linearLayout.setLayoutParams(layoutParams2);
            }
        }
        this.f88141s.setLayoutTransition(null);
        this.f88147v.setVisibility(8);
        if (zFa) {
            v0Var.f289874d = new p0() { // from class: ki1.d1$$d
                @Override // ki1.p0
                public final void a(boolean z16) {
                    FloatBallView.a(this.f289708a, z16);
                }
            };
        }
        this.f88133o = new x(this);
        this.f88124i = (Vibrator) context.getSystemService("vibrator");
        this.f88132n = (WindowManager) context.getSystemService("window");
        this.f88120g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f88140r1 = oj.h(context);
        if (oj.s0() && oj.P(context)) {
            this.f88140r1.x = oj.g();
        }
        if (oj.y()) {
            this.f88140r1.x = oj.f();
        }
        this.f88122h = ViewConfiguration.getLongPressTimeout();
        LayoutTransition layoutTransition = new LayoutTransition();
        this.U = layoutTransition;
        this.f88141s.setLayoutTransition(layoutTransition);
        this.f88128l1 = getResources().getConfiguration().orientation;
        this.C1 = oj.j(getContext());
        oj.p(getContext());
        this.f88143t.setRadius(e0.a(getResources().getDimensionPixelSize(R.dimen.a0p)));
        View view = this.f88139r;
        int iA2 = e0.a(getResources().getDimensionPixelSize(R.dimen.a0n));
        o.g(view, "view");
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.height = iA2;
            layoutParams = layoutParams3;
        }
        view.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams4 = this.B.getLayoutParams();
        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = -e0.a(a.b(getContext(), 20));
        }
    }
}
