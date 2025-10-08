package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListView;
import g4.d1;
import g4.h0;
import g4.i0;
import g4.l0;
import g4.m0;
import g4.o1;
import java.util.WeakHashMap;
import l5.a;
import l5.d;
import l5.e;
import l5.f;
import l5.g;
import l5.h;
import l5.i;
import l5.j;
import l5.k;
import l5.l;
import l5.m;
import l5.n;

/* loaded from: classes12.dex */
public class SwipeRefreshLayout extends ViewGroup implements l0, h0 {
    public static final int[] N = {R.attr.enabled};
    public final int A;
    public final int B;
    public int C;
    public e D;
    public Animation E;
    public Animation F;
    public Animation G;
    public Animation H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f8035J;
    public final Animation.AnimationListener K;
    public final Animation L;
    public final Animation M;

    /* renamed from: d, reason: collision with root package name */
    public View f8036d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8037e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8038f;

    /* renamed from: g, reason: collision with root package name */
    public float f8039g;

    /* renamed from: h, reason: collision with root package name */
    public float f8040h;

    /* renamed from: i, reason: collision with root package name */
    public final m0 f8041i;

    /* renamed from: m, reason: collision with root package name */
    public final i0 f8042m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f8043n;

    /* renamed from: o, reason: collision with root package name */
    public final int[] f8044o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8045p;

    /* renamed from: q, reason: collision with root package name */
    public final int f8046q;

    /* renamed from: r, reason: collision with root package name */
    public int f8047r;

    /* renamed from: s, reason: collision with root package name */
    public float f8048s;

    /* renamed from: t, reason: collision with root package name */
    public float f8049t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8050u;

    /* renamed from: v, reason: collision with root package name */
    public int f8051v;

    /* renamed from: w, reason: collision with root package name */
    public final DecelerateInterpolator f8052w;

    /* renamed from: x, reason: collision with root package name */
    public a f8053x;

    /* renamed from: y, reason: collision with root package name */
    public int f8054y;

    /* renamed from: z, reason: collision with root package name */
    public int f8055z;

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8037e = false;
        this.f8039g = -1.0f;
        this.f8043n = new int[2];
        this.f8044o = new int[2];
        this.f8051v = -1;
        this.f8054y = -1;
        this.K = new f(this);
        this.L = new k(this);
        this.M = new l(this);
        this.f8038f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f8046q = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f8052w = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f8035J = (int) (displayMetrics.density * 40.0f);
        this.f8053x = new a(getContext(), -328966);
        e eVar = new e(getContext());
        this.D = eVar;
        eVar.c(1);
        this.f8053x.setImageDrawable(this.D);
        this.f8053x.setVisibility(8);
        addView(this.f8053x);
        setChildrenDrawingOrderEnabled(true);
        int i16 = (int) (displayMetrics.density * 64.0f);
        this.B = i16;
        this.f8039g = i16;
        this.f8041i = new m0(this);
        this.f8042m = new i0(this);
        setNestedScrollingEnabled(true);
        int i17 = -this.f8035J;
        this.f8047r = i17;
        this.A = i17;
        f(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, N);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setColorViewAlpha(int i16) {
        this.f8053x.getBackground().setAlpha(i16);
        this.D.setAlpha(i16);
    }

    public boolean a() {
        View view = this.f8036d;
        return view instanceof ListView ? androidx.core.widget.l.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    public final void b() {
        if (this.f8036d == null) {
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                View childAt = getChildAt(i16);
                if (!childAt.equals(this.f8053x)) {
                    this.f8036d = childAt;
                    return;
                }
            }
        }
    }

    public final void c(float f16) {
        if (f16 > this.f8039g) {
            i(true, true);
            return;
        }
        this.f8037e = false;
        e eVar = this.D;
        d dVar = eVar.f295800d;
        dVar.f295780e = 0.0f;
        dVar.f295781f = 0.0f;
        eVar.invalidateSelf();
        j jVar = new j(this);
        this.f8055z = this.f8047r;
        Animation animation = this.M;
        animation.reset();
        animation.setDuration(200L);
        animation.setInterpolator(this.f8052w);
        a aVar = this.f8053x;
        aVar.f295771d = jVar;
        aVar.clearAnimation();
        this.f8053x.startAnimation(animation);
        e eVar2 = this.D;
        d dVar2 = eVar2.f295800d;
        if (dVar2.f295789n) {
            dVar2.f295789n = false;
        }
        eVar2.invalidateSelf();
    }

    public final void d(float f16) {
        e eVar = this.D;
        d dVar = eVar.f295800d;
        if (!dVar.f295789n) {
            dVar.f295789n = true;
        }
        eVar.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f16 / this.f8039g));
        float fMax = (((float) Math.max(fMin - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f16) - this.f8039g;
        int i16 = this.C;
        if (i16 <= 0) {
            i16 = this.B;
        }
        float f17 = i16;
        double dMax = Math.max(0.0f, Math.min(fAbs, f17 * 2.0f) / f17) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i17 = this.A + ((int) ((f17 * fMin) + (f17 * fPow * 2.0f)));
        if (this.f8053x.getVisibility() != 0) {
            this.f8053x.setVisibility(0);
        }
        this.f8053x.setScaleX(1.0f);
        this.f8053x.setScaleY(1.0f);
        if (f16 < this.f8039g) {
            if (this.D.f295800d.f295795t > 76) {
                Animation animation = this.G;
                if (!((animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true)) {
                    i iVar = new i(this, this.D.f295800d.f295795t, 76);
                    iVar.setDuration(300L);
                    a aVar = this.f8053x;
                    aVar.f295771d = null;
                    aVar.clearAnimation();
                    this.f8053x.startAnimation(iVar);
                    this.G = iVar;
                }
            }
        } else if (this.D.f295800d.f295795t < 255) {
            Animation animation2 = this.H;
            if (!((animation2 == null || !animation2.hasStarted() || animation2.hasEnded()) ? false : true)) {
                i iVar2 = new i(this, this.D.f295800d.f295795t, 255);
                iVar2.setDuration(300L);
                a aVar2 = this.f8053x;
                aVar2.f295771d = null;
                aVar2.clearAnimation();
                this.f8053x.startAnimation(iVar2);
                this.H = iVar2;
            }
        }
        e eVar2 = this.D;
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        d dVar2 = eVar2.f295800d;
        dVar2.f295780e = 0.0f;
        dVar2.f295781f = fMin2;
        eVar2.invalidateSelf();
        e eVar3 = this.D;
        float fMin3 = Math.min(1.0f, fMax);
        d dVar3 = eVar3.f295800d;
        if (fMin3 != dVar3.f295791p) {
            dVar3.f295791p = fMin3;
        }
        eVar3.invalidateSelf();
        e eVar4 = this.D;
        eVar4.f295800d.f295782g = (((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f;
        eVar4.invalidateSelf();
        setTargetOffsetTopAndBottom(i17 - this.f8047r);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f16, float f17, boolean z16) {
        return this.f8042m.a(f16, f17, z16);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f16, float f17) {
        return this.f8042m.b(f16, f17);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        return this.f8042m.c(i16, i17, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i16, int i17, int i18, int i19, int[] iArr) {
        return this.f8042m.e(i16, i17, i18, i19, iArr);
    }

    public void f(float f16) {
        setTargetOffsetTopAndBottom((this.f8055z + ((int) ((this.A - r0) * f16))) - this.f8053x.getTop());
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i16, int i17) {
        int i18 = this.f8054y;
        return i18 < 0 ? i17 : i17 == i16 + (-1) ? i18 : i17 >= i18 ? i17 + 1 : i17;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        m0 m0Var = this.f8041i;
        return m0Var.f235916b | m0Var.f235915a;
    }

    public int getProgressCircleDiameter() {
        return this.f8035J;
    }

    public int getProgressViewEndOffset() {
        return this.B;
    }

    public int getProgressViewStartOffset() {
        return this.A;
    }

    public void h() {
        this.f8053x.clearAnimation();
        this.D.stop();
        this.f8053x.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.A - this.f8047r);
        this.f8047r = this.f8053x.getTop();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f8042m.h(0);
    }

    public final void i(boolean z16, boolean z17) {
        if (this.f8037e != z16) {
            this.I = z17;
            b();
            this.f8037e = z16;
            Animation.AnimationListener animationListener = this.K;
            if (!z16) {
                h hVar = new h(this);
                this.F = hVar;
                hVar.setDuration(150L);
                a aVar = this.f8053x;
                aVar.f295771d = animationListener;
                aVar.clearAnimation();
                this.f8053x.startAnimation(this.F);
                return;
            }
            this.f8055z = this.f8047r;
            Animation animation = this.L;
            animation.reset();
            animation.setDuration(200L);
            animation.setInterpolator(this.f8052w);
            if (animationListener != null) {
                this.f8053x.f295771d = animationListener;
            }
            this.f8053x.clearAnimation();
            this.f8053x.startAnimation(animation);
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f8042m.f235894d;
    }

    public final void k(float f16) {
        float f17 = this.f8049t;
        float f18 = f16 - f17;
        int i16 = this.f8038f;
        if (f18 <= i16 || this.f8050u) {
            return;
        }
        this.f8048s = f17 + i16;
        this.f8050u = true;
        this.D.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            r5.b()
            int r0 = r6.getActionMasked()
            boolean r1 = r5.isEnabled()
            r2 = 0
            if (r1 == 0) goto L80
            boolean r1 = r5.a()
            if (r1 != 0) goto L80
            boolean r1 = r5.f8037e
            if (r1 != 0) goto L80
            boolean r1 = r5.f8045p
            if (r1 == 0) goto L1d
            goto L80
        L1d:
            if (r0 == 0) goto L5c
            r1 = 1
            r3 = -1
            if (r0 == r1) goto L57
            r4 = 2
            if (r0 == r4) goto L43
            r4 = 3
            if (r0 == r4) goto L57
            r3 = 6
            if (r0 == r3) goto L2d
            goto L7d
        L2d:
            int r0 = r6.getActionIndex()
            int r3 = r6.getPointerId(r0)
            int r4 = r5.f8051v
            if (r3 != r4) goto L7d
            if (r0 != 0) goto L3c
            r2 = r1
        L3c:
            int r6 = r6.getPointerId(r2)
            r5.f8051v = r6
            goto L7d
        L43:
            int r0 = r5.f8051v
            if (r0 != r3) goto L48
            return r2
        L48:
            int r0 = r6.findPointerIndex(r0)
            if (r0 >= 0) goto L4f
            return r2
        L4f:
            float r6 = r6.getY(r0)
            r5.k(r6)
            goto L7d
        L57:
            r5.f8050u = r2
            r5.f8051v = r3
            goto L7d
        L5c:
            l5.a r0 = r5.f8053x
            int r0 = r0.getTop()
            int r1 = r5.A
            int r1 = r1 - r0
            r5.setTargetOffsetTopAndBottom(r1)
            int r0 = r6.getPointerId(r2)
            r5.f8051v = r0
            r5.f8050u = r2
            int r0 = r6.findPointerIndex(r0)
            if (r0 >= 0) goto L77
            return r2
        L77:
            float r6 = r6.getY(r0)
            r5.f8049t = r6
        L7d:
            boolean r6 = r5.f8050u
            return r6
        L80:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f8036d == null) {
            b();
        }
        View view = this.f8036d;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f8053x.getMeasuredWidth();
        int measuredHeight2 = this.f8053x.getMeasuredHeight();
        int i26 = measuredWidth / 2;
        int i27 = measuredWidth2 / 2;
        int i28 = this.f8047r;
        this.f8053x.layout(i26 - i27, i28, i26 + i27, measuredHeight2 + i28);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f8036d == null) {
            b();
        }
        View view = this.f8036d;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f8053x.measure(View.MeasureSpec.makeMeasureSpec(this.f8035J, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f8035J, 1073741824));
        this.f8054y = -1;
        for (int i18 = 0; i18 < getChildCount(); i18++) {
            if (getChildAt(i18) == this.f8053x) {
                this.f8054y = i18;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f16, float f17, boolean z16) {
        return dispatchNestedFling(f16, f17, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f16, float f17) {
        return dispatchNestedPreFling(f16, f17);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i16, int i17, int[] iArr) {
        if (i17 > 0) {
            float f16 = this.f8040h;
            if (f16 > 0.0f) {
                float f17 = i17;
                if (f17 > f16) {
                    iArr[1] = i17 - ((int) f16);
                    this.f8040h = 0.0f;
                } else {
                    this.f8040h = f16 - f17;
                    iArr[1] = i17;
                }
                d(this.f8040h);
            }
        }
        int i18 = i16 - iArr[0];
        int i19 = i17 - iArr[1];
        int[] iArr2 = this.f8043n;
        if (dispatchNestedPreScroll(i18, i19, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i16, int i17, int i18, int i19) {
        dispatchNestedScroll(i16, i17, i18, i19, this.f8044o);
        if (i19 + this.f8044o[1] >= 0 || a()) {
            return;
        }
        float fAbs = this.f8040h + Math.abs(r11);
        this.f8040h = fAbs;
        d(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i16) {
        this.f8041i.a(view, view2, i16, 0);
        startNestedScroll(i16 & 2);
        this.f8040h = 0.0f;
        this.f8045p = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i16) {
        return (!isEnabled() || this.f8037e || (i16 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f8041i.b(view, 0);
        this.f8045p = false;
        float f16 = this.f8040h;
        if (f16 > 0.0f) {
            c(f16);
            this.f8040h = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || a() || this.f8037e || this.f8045p) {
            return false;
        }
        if (actionMasked == 0) {
            this.f8051v = motionEvent.getPointerId(0);
            this.f8050u = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f8051v);
                if (iFindPointerIndex < 0) {
                    return false;
                }
                if (this.f8050u) {
                    float y16 = (motionEvent.getY(iFindPointerIndex) - this.f8048s) * 0.5f;
                    this.f8050u = false;
                    c(y16);
                }
                this.f8051v = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f8051v);
                if (iFindPointerIndex2 < 0) {
                    return false;
                }
                float y17 = motionEvent.getY(iFindPointerIndex2);
                k(y17);
                if (this.f8050u) {
                    float f16 = (y17 - this.f8048s) * 0.5f;
                    if (f16 <= 0.0f) {
                        return false;
                    }
                    d(f16);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        return false;
                    }
                    this.f8051v = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    int actionIndex2 = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex2) == this.f8051v) {
                        this.f8051v = motionEvent.getPointerId(actionIndex2 == 0 ? 1 : 0);
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        View view = this.f8036d;
        if (view != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (!d1.p(view)) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z16);
    }

    public void setAnimationProgress(float f16) {
        this.f8053x.setScaleX(f16);
        this.f8053x.setScaleY(f16);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        b();
        e eVar = this.D;
        d dVar = eVar.f295800d;
        dVar.f295784i = iArr;
        dVar.a(0);
        dVar.a(0);
        eVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i16 = 0; i16 < iArr.length; i16++) {
            int i17 = iArr[i16];
            Object obj = u3.j.f369215a;
            iArr2[i16] = u3.f.a(context, i17);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i16) {
        this.f8039g = i16;
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        super.setEnabled(z16);
        if (z16) {
            return;
        }
        h();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z16) {
        this.f8042m.i(z16);
    }

    public void setOnChildScrollUpCallback(m mVar) {
    }

    public void setOnRefreshListener(n nVar) {
    }

    @Deprecated
    public void setProgressBackgroundColor(int i16) {
        setProgressBackgroundColorSchemeResource(i16);
    }

    public void setProgressBackgroundColorSchemeColor(int i16) {
        this.f8053x.setBackgroundColor(i16);
    }

    public void setProgressBackgroundColorSchemeResource(int i16) {
        Context context = getContext();
        Object obj = u3.j.f369215a;
        setProgressBackgroundColorSchemeColor(u3.f.a(context, i16));
    }

    public void setRefreshing(boolean z16) {
        if (!z16 || this.f8037e == z16) {
            i(z16, false);
            return;
        }
        this.f8037e = z16;
        setTargetOffsetTopAndBottom((this.B + this.A) - this.f8047r);
        this.I = false;
        Animation.AnimationListener animationListener = this.K;
        this.f8053x.setVisibility(0);
        this.D.setAlpha(255);
        g gVar = new g(this);
        this.E = gVar;
        gVar.setDuration(this.f8046q);
        if (animationListener != null) {
            this.f8053x.f295771d = animationListener;
        }
        this.f8053x.clearAnimation();
        this.f8053x.startAnimation(this.E);
    }

    public void setSize(int i16) {
        if (i16 == 0 || i16 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i16 == 0) {
                this.f8035J = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f8035J = (int) (displayMetrics.density * 40.0f);
            }
            this.f8053x.setImageDrawable(null);
            this.D.c(i16);
            this.f8053x.setImageDrawable(this.D);
        }
    }

    public void setSlingshotDistance(int i16) {
        this.C = i16;
    }

    public void setTargetOffsetTopAndBottom(int i16) {
        this.f8053x.bringToFront();
        a aVar = this.f8053x;
        WeakHashMap weakHashMap = o1.f235921a;
        aVar.offsetTopAndBottom(i16);
        this.f8047r = this.f8053x.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i16) {
        return this.f8042m.j(i16, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f8042m.k(0);
    }
}
