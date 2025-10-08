package com.tencent.mm.openim.ui.view;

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
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import yx0.h;
import yx0.j;
import zx0.a;
import zx0.b;
import zx0.c;
import zx0.d;
import zx0.f;
import zx0.g;
import zx0.i;
import zx0.k;
import zx0.l;
import zx0.m;
import zx0.n;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u00a2\u0006\u0004\b$\u0010%B#\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010&\u001a\u00020\u0002\u00a2\u0006\u0004\b$\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0004J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0010J\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0010J\u000e\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0010J\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0010\u00a8\u0006("}, d2 = {"Lcom/tencent/mm/openim/ui/view/BaseDialogView;", "Landroid/widget/RelativeLayout;", "", "getMaxTranslationY", "getContentViewLayoutId", "getCloseLayoutHeight", "", "getAnimationTime", "Lzx0/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOnCloseClickListener", "Lzx0/n;", "setBackgroundListener", "Lzx0/m;", "setBackgroundTouchListener", "", "fixed", "setIsFixDialogHeight", "fixedHeight", "setFixDialogHeight", "", TPReportKeys.Common.COMMON_MEDIA_RATE, "setFixDialogHeightRate", "wrapContent", "setContentViewWrapContent", "enableScroll", "setEnableDialogScroll", "enableScrollRightClose", "setEnableScrollRightClose", "cancel", "setCanceledOnTouchOutside", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public abstract class BaseDialogView extends RelativeLayout {

    /* renamed from: l1 */
    public static final /* synthetic */ int f68122l1 = 0;
    public int A;
    public int B;
    public int C;
    public final boolean D;
    public int E;
    public int F;
    public boolean G;
    public int H;
    public int I;

    /* renamed from: J */
    public float f68123J;
    public boolean K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: d */
    public float f68124d;

    /* renamed from: e */
    public float f68125e;

    /* renamed from: f */
    public float f68126f;

    /* renamed from: g */
    public float f68127g;

    /* renamed from: h */
    public VelocityTracker f68128h;

    /* renamed from: i */
    public b f68129i;

    /* renamed from: m */
    public View f68130m;

    /* renamed from: n */
    public View f68131n;

    /* renamed from: o */
    public RelativeLayout f68132o;

    /* renamed from: p */
    public View f68133p;

    /* renamed from: p0 */
    public boolean f68134p0;

    /* renamed from: q */
    public n f68135q;

    /* renamed from: r */
    public a f68136r;

    /* renamed from: s */
    public int f68137s;

    /* renamed from: t */
    public float f68138t;

    /* renamed from: u */
    public float f68139u;

    /* renamed from: v */
    public float f68140v;

    /* renamed from: w */
    public int f68141w;

    /* renamed from: x */
    public int f68142x;

    /* renamed from: x0 */
    public final DecelerateInterpolator f68143x0;

    /* renamed from: y */
    public int f68144y;

    /* renamed from: y0 */
    public int f68145y0;

    /* renamed from: z */
    public int f68146z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDialogView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    /* renamed from: getMaxTranslationY, reason: from getter */
    private final int getF68137s() {
        return this.f68137s;
    }

    public final void a(float f16, float f17, long j16, boolean z16) {
        if (f16 == f17) {
            m2.s("MicroMsg.BaseDialogView", "animateDialogVerticalTranslation start equals end and ignore", null);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.addUpdateListener(new c(this));
        valueAnimatorOfFloat.addListener(new d(this, z16));
        valueAnimatorOfFloat.start();
    }

    public final void b(int i16) {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator updateListener;
        float f68137s = getF68137s();
        this.N = true;
        this.P = false;
        View view = this.f68131n;
        if (view == null) {
            o.o("dialogContainer");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(f68137s)) == null || (duration = viewPropertyAnimatorTranslationY.setDuration(getAnimationTime())) == null || (interpolator = duration.setInterpolator(new AccelerateInterpolator())) == null || (listener = interpolator.setListener(new f(this, i16))) == null || (updateListener = listener.setUpdateListener(new g(this))) == null) {
            return;
        }
        updateListener.start();
    }

    public abstract View c(View view);

    public final void d(float f16, boolean z16) {
        if (this.U) {
            if (!this.T) {
                this.T = true;
            }
            if (this.G) {
                if (this.E > this.I) {
                    this.f68139u = Math.max(this.f68139u, this.E - Math.max(r1, this.F));
                }
            }
            float f17 = f16 * (z16 ? 0.68f : 0.85f);
            float fMin = Math.min(this.f68137s, Math.max(this.f68139u, this.f68138t + f17));
            this.L = f17;
            View view = this.f68131n;
            if (view == null) {
                o.o("dialogContainer");
                throw null;
            }
            view.setTranslationY(fMin);
            g(fMin);
        }
    }

    public final void e() {
        View decorView;
        if (getContext() instanceof Activity) {
            Rect rect = new Rect();
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Window window = ((Activity) context).getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                decorView.getWindowVisibleDisplayFrame(rect);
            }
            this.f68146z = rect.height();
            m2.j("MicroMsg.BaseDialogView", "initWindowVisibleHeight: %s, height: %d, windowVisibleHeight: %d, navigationBarHeight: %d", rect, Integer.valueOf(rect.height()), Integer.valueOf(this.f68146z), Integer.valueOf(this.C));
        }
    }

    public void f(View view) {
        o.g(view, "view");
    }

    public final void g(float f16) {
        n nVar = this.f68135q;
        if (nVar != null) {
            j jVar = ((h) nVar).f440196a;
            float fMax = Math.max(0.0f, jVar.f440204o - f16);
            i15.a aVar = jVar.f440199g;
            if (aVar != null) {
                aVar.b((int) fMax, jVar.f440204o);
            }
        }
    }

    public long getAnimationTime() {
        return 300L;
    }

    public abstract int getCloseLayoutHeight();

    public abstract int getContentViewLayoutId();

    public final void h() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator updateListener;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator duration;
        this.M = false;
        this.N = true;
        float f68137s = getF68137s();
        float f16 = this.f68140v;
        View view = this.f68131n;
        if (view == null) {
            o.o("dialogContainer");
            throw null;
        }
        view.setTranslationY(f68137s);
        View view2 = this.f68131n;
        if (view2 == null) {
            o.o("dialogContainer");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(f16)) == null || (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(this.f68143x0)) == null || (updateListener = interpolator.setUpdateListener(new zx0.j(this))) == null || (listener = updateListener.setListener(new k(this, f68137s, f16))) == null || (duration = listener.setDuration(getAnimationTime())) == null) {
            return;
        }
        duration.start();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Object[] objArr = new Object[2];
        boolean z16 = false;
        objArr[0] = configuration != null ? Integer.valueOf(configuration.orientation) : null;
        objArr[1] = Integer.valueOf(this.f68145y0);
        m2.j("MicroMsg.BaseDialogView", "onConfigurationChanged newConfig orientation: %s, last: %s", objArr);
        if (configuration != null && this.f68145y0 == configuration.orientation) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        e();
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
        if (this.f68128h == null) {
            this.f68128h = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f68128h;
        o.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        VelocityTracker velocityTracker2 = this.f68128h;
        o.d(velocityTracker2);
        velocityTracker2.computeCurrentVelocity(1000);
        VelocityTracker velocityTracker3 = this.f68128h;
        o.d(velocityTracker3);
        int xVelocity = (int) velocityTracker3.getXVelocity();
        VelocityTracker velocityTracker4 = this.f68128h;
        o.d(velocityTracker4);
        int yVelocity = (int) velocityTracker4.getYVelocity();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            motionEvent.getRawX();
            motionEvent.getRawY();
            View view = this.f68131n;
            if (view == null) {
                o.o("dialogContainer");
                throw null;
            }
            view.getTranslationY();
            this.f68126f = motionEvent.getRawX();
            this.f68127g = motionEvent.getRawY();
        } else if (action != 1 && action == 2) {
            float rawX = motionEvent.getRawX() - this.f68126f;
            float rawY = motionEvent.getRawY() - this.f68127g;
            float rawY2 = motionEvent.getRawY();
            View view2 = this.f68131n;
            if (view2 == null) {
                o.o("dialogContainer");
                throw null;
            }
            if (rawY2 >= view2.getTranslationY()) {
                if (Math.abs(rawY) >= 5.0f && this.V && Math.abs(rawX) <= 250.0f && Math.abs(yVelocity) > Math.abs(xVelocity) && Math.abs(yVelocity) > 0 && Math.abs(rawY) > Math.abs(rawX)) {
                    m2.j("MicroMsg.BaseDialogView", "ViewPager onInterceptTouchEvent action: %d, dialogContainerCurrentTranslationY: %s", Integer.valueOf(motionEvent.getAction()), Float.valueOf(this.f68138t));
                    if (this.f68138t > this.f68139u || (this.Q && rawY >= 0.0f)) {
                        z16 = true;
                    }
                    if (z16) {
                        this.R = true;
                    }
                } else if (this.W) {
                    if (Math.abs(xVelocity) > Math.abs(yVelocity) && rawX > 0.0f && Math.abs(rawX) > Math.abs(rawY) && this.f68126f <= 20.0f) {
                        z16 = true;
                    }
                    if (z16) {
                        this.S = true;
                    }
                }
            }
        }
        motionEvent.getAction();
        return z16;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        int iMin;
        super.onMeasure(i16, i17);
        if (this.f68146z == 0) {
            e();
        }
        View view = this.f68131n;
        if (view == null) {
            o.o("dialogContainer");
            throw null;
        }
        if (view.getMeasuredHeight() == this.f68137s || !this.D) {
            return;
        }
        View view2 = this.f68131n;
        if (view2 == null) {
            o.o("dialogContainer");
            throw null;
        }
        int measuredHeight = view2.getMeasuredHeight();
        this.f68137s = measuredHeight;
        this.B = Math.max(0, this.A - Math.max(0, this.f68146z - measuredHeight));
        if (this.G) {
            this.B = getContext().getResources().getDimensionPixelSize(R.dimen.dv);
        }
        int i19 = this.f68137s;
        int i26 = this.f68141w;
        this.E = (i19 - i26) - this.B;
        this.F = (this.f68146z / 2) - i26;
        View view3 = this.f68130m;
        if (view3 == null) {
            o.o("dialogBg");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        layoutParams.height = this.f68146z / 2;
        view3.setLayoutParams(layoutParams);
        boolean z16 = this.G;
        if (z16 || this.K) {
            if (this.K) {
                RelativeLayout relativeLayout = this.f68132o;
                if (relativeLayout == null) {
                    o.o("contentContainer");
                    throw null;
                }
                iMin = relativeLayout.getMeasuredHeight();
            } else {
                int i27 = this.f68137s;
                int i28 = this.H;
                if (i28 > 0) {
                    i18 = i28 - this.f68141w;
                } else {
                    float f16 = this.f68123J;
                    i18 = f16 > 0.0f ? (int) ((f16 * i27) - this.f68141w) : 0;
                }
                iMin = Math.min(this.E, i18);
            }
            this.I = iMin;
            this.E = iMin;
            if (iMin > 0) {
                this.F = iMin;
            } else {
                z16 = false;
            }
        }
        RelativeLayout relativeLayout2 = this.f68132o;
        if (relativeLayout2 == null) {
            o.o("contentContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout2.getLayoutParams();
        int i29 = layoutParams2 != null ? layoutParams2.height : 0;
        if (z16 || this.K) {
            if (z16) {
                RelativeLayout relativeLayout3 = this.f68132o;
                if (relativeLayout3 == null) {
                    o.o("contentContainer");
                    throw null;
                }
                int i36 = relativeLayout3.getLayoutParams().height;
                int i37 = this.I;
                if (i36 != i37) {
                    RelativeLayout relativeLayout4 = this.f68132o;
                    if (relativeLayout4 == null) {
                        o.o("contentContainer");
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams3 = relativeLayout4.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.height = i37;
                    } else {
                        layoutParams3 = null;
                    }
                    relativeLayout4.setLayoutParams(layoutParams3);
                    post(new l(relativeLayout4));
                }
            }
            View view4 = this.f68131n;
            if (view4 == null) {
                o.o("dialogContainer");
                throw null;
            }
            float translationY = view4.getTranslationY();
            float f17 = this.E - this.I;
            if (!(translationY == f17)) {
                this.f68138t = f17;
                this.f68140v = f17;
                if (this.P) {
                    View view5 = this.f68131n;
                    if (view5 == null) {
                        o.o("dialogContainer");
                        throw null;
                    }
                    view5.setTranslationY(f17);
                }
            }
        } else {
            RelativeLayout relativeLayout5 = this.f68132o;
            if (relativeLayout5 == null) {
                o.o("contentContainer");
                throw null;
            }
            int measuredHeight2 = relativeLayout5.getMeasuredHeight();
            this.F = measuredHeight2;
            m2.j("MicroMsg.BaseDialogView", "initContentViewHeight: %s", Integer.valueOf(measuredHeight2));
            View view6 = this.f68131n;
            if (view6 == null) {
                o.o("dialogContainer");
                throw null;
            }
            float translationY2 = view6.getTranslationY();
            float f18 = this.E - this.F;
            if (!(translationY2 == f18)) {
                this.f68138t = f18;
                this.f68140v = f18;
                if (this.P) {
                    View view7 = this.f68131n;
                    if (view7 == null) {
                        o.o("dialogContainer");
                        throw null;
                    }
                    view7.setTranslationY(f18);
                }
            }
        }
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(this.E);
        objArr[1] = Integer.valueOf(this.F);
        View view8 = this.f68131n;
        if (view8 == null) {
            o.o("dialogContainer");
            throw null;
        }
        objArr[2] = Float.valueOf(view8.getTranslationY());
        objArr[3] = Float.valueOf(this.f68138t);
        objArr[4] = Boolean.valueOf(z16);
        objArr[5] = Integer.valueOf(this.I);
        objArr[6] = Integer.valueOf(i29);
        m2.j("MicroMsg.BaseDialogView", "initContentViewHeight maxContentViewHeight: %d, minContentViewHeight: %d, translationY: %s, dialogContainerCurrentTranslationY: %s, fixedDialog: %b, fixedContentViewHeight: %s, currentContentHeight: %s", objArr);
        is4.a.B(getContext());
        View view9 = this.f68131n;
        if (view9 != null) {
            view9.getMeasuredHeight();
        } else {
            o.o("dialogContainer");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0046  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.openim.ui.view.BaseDialogView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setBackgroundListener(n listener) {
        o.g(listener, "listener");
        this.f68135q = listener;
    }

    public final void setBackgroundTouchListener(m listener) {
        o.g(listener, "listener");
    }

    public final void setCanceledOnTouchOutside(boolean z16) {
        this.f68134p0 = z16;
        if (z16) {
            View view = this.f68130m;
            if (view == null) {
                o.o("dialogBg");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/openim/ui/view/BaseDialogView", "setCanceledOnTouchOutside", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/openim/ui/view/BaseDialogView", "setCanceledOnTouchOutside", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f68130m;
            if (view2 != null) {
                view2.setOnClickListener(new i(this));
                return;
            } else {
                o.o("dialogBg");
                throw null;
            }
        }
        View view3 = this.f68130m;
        if (view3 == null) {
            o.o("dialogBg");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/openim/ui/view/BaseDialogView", "setCanceledOnTouchOutside", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/openim/ui/view/BaseDialogView", "setCanceledOnTouchOutside", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f68130m;
        if (view4 != null) {
            view4.setOnClickListener(null);
        } else {
            o.o("dialogBg");
            throw null;
        }
    }

    public final void setContentViewWrapContent(boolean z16) {
        this.K = z16;
    }

    public final void setEnableDialogScroll(boolean z16) {
        this.V = z16;
    }

    public final void setEnableScrollRightClose(boolean z16) {
        this.W = z16;
    }

    public final void setFixDialogHeight(int i16) {
        this.H = i16;
    }

    public final void setFixDialogHeightRate(float f16) {
        this.f68123J = f16;
    }

    public final void setIsFixDialogHeight(boolean z16) {
        this.G = z16;
    }

    public final void setOnCloseClickListener(a listener) {
        o.g(listener, "listener");
        this.f68136r = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDialogView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.D = true;
        this.K = true;
        this.Q = true;
        this.U = true;
        this.V = true;
        this.f68134p0 = true;
        this.f68143x0 = new DecelerateInterpolator();
        setFitsSystemWindows(true);
        this.f68145y0 = getResources().getConfiguration().orientation;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bns, (ViewGroup) this, true);
        o.d(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.cgz);
        o.f(viewFindViewById, "findViewById(...)");
        this.f68132o = (RelativeLayout) viewFindViewById;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int contentViewLayoutId = getContentViewLayoutId();
        RelativeLayout relativeLayout = this.f68132o;
        if (relativeLayout == null) {
            o.o("contentContainer");
            throw null;
        }
        layoutInflaterFrom.inflate(contentViewLayoutId, (ViewGroup) relativeLayout, true);
        View viewFindViewById2 = viewInflate.findViewById(R.id.cz9);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f68131n = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.cz0);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f68130m = viewFindViewById3;
        this.f68133p = c(viewInflate);
        View view = this.f68130m;
        if (view == null) {
            o.o("dialogBg");
            throw null;
        }
        view.setOnClickListener(new i(this));
        View view2 = this.f68133p;
        if (view2 == null) {
            o.o("closeButton");
            throw null;
        }
        view2.setOnClickListener(new zx0.h(this));
        RelativeLayout relativeLayout2 = this.f68132o;
        if (relativeLayout2 == null) {
            o.o("contentContainer");
            throw null;
        }
        f(relativeLayout2);
        this.C = nk.c(context);
        this.f68144y = nk.h(context);
        this.f68142x = is4.a.k(context) + this.f68144y;
        this.f68141w = getCloseLayoutHeight();
        this.A = is4.a.b(context, 50);
        m2.j("MicroMsg.BaseDialogView", "initBoxDialogView orientation: %s, getScreenHeight: %d, statusBarHeight: %d, topEmptyHeight: %d", Integer.valueOf(this.f68145y0), Integer.valueOf(this.f68142x), Integer.valueOf(this.f68144y), Integer.valueOf(this.A));
        View view3 = this.f68131n;
        if (view3 == null) {
            o.o("dialogContainer");
            throw null;
        }
        view3.setTranslationY(this.f68142x);
        e();
    }
}
