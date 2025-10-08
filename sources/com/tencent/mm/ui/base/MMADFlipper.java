package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import is4.a;
import r75.a0;
import tw4.i0;

/* loaded from: classes4.dex */
public class MMADFlipper extends ViewGroup implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public int f185694d;

    /* renamed from: e, reason: collision with root package name */
    public int f185695e;

    /* renamed from: f, reason: collision with root package name */
    public Context f185696f;

    /* renamed from: g, reason: collision with root package name */
    public Scroller f185697g;

    /* renamed from: h, reason: collision with root package name */
    public Interpolator f185698h;

    /* renamed from: i, reason: collision with root package name */
    public VelocityTracker f185699i;

    /* renamed from: m, reason: collision with root package name */
    public int f185700m;

    /* renamed from: n, reason: collision with root package name */
    public View f185701n;

    /* renamed from: o, reason: collision with root package name */
    public View f185702o;

    /* renamed from: p, reason: collision with root package name */
    public float f185703p;

    /* renamed from: q, reason: collision with root package name */
    public float f185704q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f185705r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f185706s;

    public MMADFlipper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Interpolator getInterpolator() {
        return new LinearInterpolator();
    }

    public void a(int i16) {
        int iMax = Math.max(0, Math.min(i16, getChildCount() - 1));
        if (getScrollX() != getWidth() * iMax) {
            int width = (iMax * getWidth()) - getScrollX();
            this.f185697g.startScroll(getScrollX(), 0, width, 0, a.c(getContext(), Math.abs(width) * 2));
            invalidate();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f185697g.computeScrollOffset()) {
            scrollTo(this.f185697g.getCurrX(), this.f185697g.getCurrY());
            postInvalidate();
            return;
        }
        if (this.f185705r) {
            this.f185705r = false;
            int i16 = this.f185700m;
            if (i16 <= 0) {
                int realChildCount = getRealChildCount();
                this.f185700m = realChildCount;
                setScrollXOffest(realChildCount * getWidth());
            } else if (i16 >= getChildCount() - 1) {
                this.f185700m = 1;
                setScrollXOffest(1 * getWidth());
            }
        }
    }

    public int getCurScreen() {
        return this.f185700m;
    }

    public int getRealChildCount() {
        return getChildCount() > 1 ? getChildCount() - 2 : getChildCount();
    }

    public int getRealCurScreen() {
        return getChildCount() > 1 ? this.f185700m - 1 : this.f185700m;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.f185706s
            if (r0 != 0) goto L9
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        L9:
            int r0 = r5.getChildCount()
            r1 = 1
            if (r0 != r1) goto L15
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        L15:
            int r0 = r6.getAction()
            r2 = 2
            if (r0 != r2) goto L21
            int r3 = r5.f185694d
            if (r3 == 0) goto L21
            return r1
        L21:
            float r3 = r6.getX()
            float r6 = r6.getY()
            r4 = 0
            if (r0 == 0) goto L58
            if (r0 == r1) goto L55
            if (r0 == r2) goto L34
            r6 = 3
            if (r0 == r6) goto L55
            goto L65
        L34:
            float r0 = r5.f185703p
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            int r0 = (int) r0
            float r2 = r5.f185704q
            float r2 = r2 - r6
            float r6 = java.lang.Math.abs(r2)
            int r6 = (int) r6
            int r2 = r5.f185695e
            if (r0 <= r2) goto L4c
            if (r6 >= r2) goto L4c
            r6 = r1
            goto L4d
        L4c:
            r6 = r4
        L4d:
            if (r6 == 0) goto L52
            r5.f185694d = r1
            goto L65
        L52:
            r5.f185694d = r4
            goto L65
        L55:
            r5.f185694d = r4
            goto L65
        L58:
            r5.f185703p = r3
            r5.f185704q = r6
            android.widget.Scroller r6 = r5.f185697g
            boolean r6 = r6.isFinished()
            r6 = r6 ^ r1
            r5.f185694d = r6
        L65:
            int r6 = r5.f185694d
            if (r6 == 0) goto L6a
            goto L6b
        L6a:
            r1 = r4
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MMADFlipper.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int childCount = getChildCount();
        int i26 = 0;
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt = getChildAt(i27);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth() + i26;
                childAt.layout(i26, 0, measuredWidth, childAt.getMeasuredHeight());
                i26 = measuredWidth;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        View.MeasureSpec.getSize(i16);
        View.MeasureSpec.getSize(i17);
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            getChildAt(i18).measure(i16, i17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r4.getChildCount()
            r1 = 1
            if (r0 != r1) goto Lc
            boolean r5 = super.onTouchEvent(r5)
            return r5
        Lc:
            android.view.VelocityTracker r0 = r4.f185699i
            if (r0 != 0) goto L16
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r4.f185699i = r0
        L16:
            android.view.VelocityTracker r0 = r4.f185699i
            r0.addMovement(r5)
            int r0 = r5.getAction()
            float r5 = r5.getX()
            if (r0 == 0) goto L9c
            r2 = 0
            if (r0 == r1) goto L3b
            r3 = 2
            if (r0 == r3) goto L30
            r5 = 3
            if (r0 == r5) goto L3b
            goto Lab
        L30:
            float r0 = r4.f185703p
            float r0 = r0 - r5
            int r0 = (int) r0
            r4.f185703p = r5
            r4.scrollBy(r0, r2)
            goto Lab
        L3b:
            android.view.VelocityTracker r5 = r4.f185699i
            r0 = 1000(0x3e8, float:1.401E-42)
            r5.computeCurrentVelocity(r0)
            float r5 = r5.getXVelocity()
            int r5 = (int) r5
            r0 = 600(0x258, float:8.41E-43)
            if (r5 <= r0) goto L61
            int r5 = r4.getChildCount()
            if (r5 <= r1) goto L53
            r5 = r1
            goto L54
        L53:
            r5 = r2
        L54:
            if (r5 == 0) goto L5e
            int r5 = r4.f185700m
            int r5 = r5 - r1
            r4.f185700m = r5
            r4.a(r5)
        L5e:
            r4.f185705r = r1
            goto L8a
        L61:
            r0 = -600(0xfffffffffffffda8, float:NaN)
            if (r5 >= r0) goto L7b
            int r5 = r4.getChildCount()
            if (r5 <= r1) goto L6d
            r5 = r1
            goto L6e
        L6d:
            r5 = r2
        L6e:
            if (r5 == 0) goto L78
            int r5 = r4.f185700m
            int r5 = r5 + r1
            r4.f185700m = r5
            r4.a(r5)
        L78:
            r4.f185705r = r1
            goto L8a
        L7b:
            int r5 = r4.getWidth()
            int r0 = r4.getScrollX()
            int r3 = r5 / 2
            int r0 = r0 + r3
            int r0 = r0 / r5
            r4.a(r0)
        L8a:
            android.view.VelocityTracker r5 = r4.f185699i
            if (r5 == 0) goto L94
            r5.recycle()
            r5 = 0
            r4.f185699i = r5
        L94:
            r4.f185694d = r2
            r5 = 0
            r4.f185703p = r5
            r4.f185704q = r5
            goto Lab
        L9c:
            android.widget.Scroller r0 = r4.f185697g
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto La9
            android.widget.Scroller r0 = r4.f185697g
            r0.abortAnimation()
        La9:
            r4.f185703p = r5
        Lab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MMADFlipper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setFooterView(View view) {
        this.f185702o = view;
    }

    public void setHeaderView(View view) {
        this.f185701n = view;
    }

    public void setOnScreenChangedListener(i0 i0Var) {
    }

    public void setScrollEnable(boolean z16) {
        this.f185706s = z16;
    }

    public void setScrollXOffest(int i16) {
        setScrollX(i16);
    }

    public MMADFlipper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185694d = 0;
        this.f185705r = false;
        this.f185706s = true;
        this.f185696f = context;
        this.f185698h = getInterpolator();
        this.f185697g = new Scroller(this.f185696f, this.f185698h);
        this.f185695e = ViewConfiguration.get(this.f185696f).getScaledDoubleTapSlop();
    }
}
