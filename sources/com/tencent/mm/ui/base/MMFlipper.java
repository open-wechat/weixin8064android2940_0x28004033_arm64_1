package com.tencent.mm.ui.base;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.chat.AppPanel;
import com.tencent.mm.pluginsdk.ui.chat.h;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.a8;
import is4.a;
import pp2.i9;
import tw4.a2;
import tw4.x1;
import tw4.y1;
import tw4.z1;

/* loaded from: classes7.dex */
public class MMFlipper extends ViewGroup {

    /* renamed from: d */
    public Scroller f185740d;

    /* renamed from: e */
    public VelocityTracker f185741e;

    /* renamed from: f */
    public int f185742f;

    /* renamed from: g */
    public int f185743g;

    /* renamed from: h */
    public int f185744h;

    /* renamed from: i */
    public int f185745i;

    /* renamed from: m */
    public int f185746m;

    /* renamed from: n */
    public float f185747n;

    /* renamed from: o */
    public float f185748o;

    /* renamed from: p */
    public boolean f185749p;

    /* renamed from: q */
    public z1 f185750q;

    /* renamed from: r */
    public x1 f185751r;

    /* renamed from: s */
    public y1 f185752s;

    /* renamed from: t */
    public Interpolator f185753t;

    /* renamed from: u */
    public boolean f185754u;

    public MMFlipper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        b(context);
    }

    public void a(int i16) {
        int iMax = Math.max(0, Math.min(i16, getChildCount() - 1));
        this.f185749p = false;
        if (!this.f185740d.isFinished()) {
            this.f185740d.abortAnimation();
        }
        this.f185743g = this.f185742f;
        this.f185742f = iMax;
        scrollTo(iMax * getWidth(), 0);
    }

    public final void b(Context context) {
        this.f185753t = getInterpolator();
        this.f185740d = new Scroller(context, this.f185753t);
        this.f185743g = -1;
        this.f185742f = 0;
        this.f185744h = 0;
        this.f185746m = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public void c(int i16) {
        int iMax = Math.max(0, Math.min(i16, getChildCount() - 1));
        if (getScrollX() != getWidth() * iMax) {
            this.f185740d.startScroll(getScrollX(), 0, (getWidth() * iMax) - getScrollX(), 0, a.c(getContext(), (int) (Math.abs(r6) * 1.3f)));
            int i17 = this.f185742f;
            if (i17 != iMax) {
                this.f185749p = true;
                this.f185744h += iMax - i17;
            }
            this.f185743g = i17;
            this.f185742f = iMax;
            invalidate();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f185740d.getCurrX();
        if (this.f185740d.computeScrollOffset()) {
            scrollTo(this.f185740d.getCurrX(), this.f185740d.getCurrY());
            postInvalidate();
            return;
        }
        if (this.f185749p) {
            this.f185749p = false;
            z1 z1Var = this.f185750q;
            if (z1Var != null) {
                z1Var.a(this.f185743g, this.f185744h, true);
                return;
            }
            return;
        }
        x1 x1Var = this.f185751r;
        if (x1Var == null || this.f185747n != 0.0f || this.f185743g == this.f185742f) {
            return;
        }
        int i16 = this.f185744h;
        h hVar = (h) x1Var;
        hVar.getClass();
        m2.j("MicroMsg.AppPanel", "viewpage reshow %s", Integer.valueOf(i16));
        AppPanel appPanel = hVar.f180026a;
        int iK = appPanel.k(15);
        if (i16 == iK && appPanel.A.A.f180351a) {
            ((a8) ((i9) n0.c(i9.class))).ga(iK + 1);
        }
    }

    public int getCurScreen() {
        return this.f185742f;
    }

    public Interpolator getInterpolator() {
        return new a2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0055  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.f185754u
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
            int r3 = r5.f185745i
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
            float r0 = r5.f185747n
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            int r0 = (int) r0
            float r2 = r5.f185748o
            float r2 = r2 - r6
            float r6 = java.lang.Math.abs(r2)
            int r6 = (int) r6
            int r2 = r5.f185746m
            if (r0 <= r2) goto L4c
            if (r6 >= r2) goto L4c
            r6 = r1
            goto L4d
        L4c:
            r6 = r4
        L4d:
            if (r6 == 0) goto L52
            r5.f185745i = r1
            goto L65
        L52:
            r5.f185745i = r4
            goto L65
        L55:
            r5.f185745i = r4
            goto L65
        L58:
            r5.f185747n = r3
            r5.f185748o = r6
            android.widget.Scroller r6 = r5.f185740d
            boolean r6 = r6.isFinished()
            r6 = r6 ^ r1
            r5.f185745i = r6
        L65:
            int r6 = r5.f185745i
            if (r6 == 0) goto L6a
            goto L6b
        L6a:
            r1 = r4
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MMFlipper.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        boolean z17 = x8.f182599a;
        SystemClock.elapsedRealtime();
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
        SystemClock.elapsedRealtime();
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        super.onMeasure(i16, i17);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        y1 y1Var = this.f185752s;
        if (y1Var != null) {
            y1Var.a(size, size2);
        }
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            getChildAt(i18).measure(i16, i17);
        }
        scrollTo(this.f185742f * size, 0);
        m2.j("MicroMsg.MMFlipper", "flipper onMeasure:" + size + "," + View.MeasureSpec.getSize(i17) + " childCount:" + childCount + ", use " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x003c  */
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
            android.view.VelocityTracker r0 = r4.f185741e
            if (r0 != 0) goto L16
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r4.f185741e = r0
        L16:
            android.view.VelocityTracker r0 = r4.f185741e
            r0.addMovement(r5)
            int r0 = r5.getAction()
            float r2 = r5.getX()
            r5.getY()
            if (r0 == 0) goto L8a
            r5 = 0
            if (r0 == r1) goto L3c
            r3 = 2
            if (r0 == r3) goto L32
            r2 = 3
            if (r0 == r2) goto L3c
            goto L99
        L32:
            float r0 = r4.f185747n
            float r0 = r0 - r2
            int r0 = (int) r0
            r4.f185747n = r2
            r4.scrollBy(r0, r5)
            goto L99
        L3c:
            android.view.VelocityTracker r0 = r4.f185741e
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2)
            float r0 = r0.getXVelocity()
            int r0 = (int) r0
            r2 = 600(0x258, float:8.41E-43)
            if (r0 <= r2) goto L55
            int r2 = r4.f185742f
            if (r2 <= 0) goto L55
            int r2 = r2 - r1
            r4.c(r2)
            goto L78
        L55:
            r2 = -600(0xfffffffffffffda8, float:NaN)
            if (r0 >= r2) goto L69
            int r0 = r4.f185742f
            int r2 = r4.getChildCount()
            int r2 = r2 - r1
            if (r0 >= r2) goto L69
            int r0 = r4.f185742f
            int r0 = r0 + r1
            r4.c(r0)
            goto L78
        L69:
            int r0 = r4.getWidth()
            int r2 = r4.getScrollX()
            int r3 = r0 / 2
            int r2 = r2 + r3
            int r2 = r2 / r0
            r4.c(r2)
        L78:
            android.view.VelocityTracker r0 = r4.f185741e
            if (r0 == 0) goto L82
            r0.recycle()
            r0 = 0
            r4.f185741e = r0
        L82:
            r4.f185745i = r5
            r5 = 0
            r4.f185747n = r5
            r4.f185748o = r5
            goto L99
        L8a:
            android.widget.Scroller r5 = r4.f185740d
            boolean r5 = r5.isFinished()
            if (r5 != 0) goto L97
            android.widget.Scroller r5 = r4.f185740d
            r5.abortAnimation()
        L97:
            r4.f185747n = r2
        L99:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MMFlipper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setOnFlipperViewShowedListener(x1 x1Var) {
        this.f185751r = x1Var;
    }

    public void setOnMeasureListener(y1 y1Var) {
        this.f185752s = y1Var;
    }

    public void setOnScreenChangedListener(z1 z1Var) {
        this.f185750q = z1Var;
    }

    public void setScrollEnable(boolean z16) {
        this.f185754u = z16;
    }

    public void setToScreen(int i16) {
        int iMax = Math.max(0, Math.min(i16, getChildCount() - 1));
        this.f185749p = false;
        if (!this.f185740d.isFinished()) {
            this.f185740d.abortAnimation();
        }
        z1 z1Var = this.f185750q;
        if (z1Var != null) {
            z1Var.a(this.f185743g, iMax, false);
        }
        this.f185743g = this.f185742f;
        this.f185742f = iMax;
        this.f185744h = iMax;
        scrollTo(iMax * getWidth(), 0);
    }

    public MMFlipper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185745i = 0;
        this.f185749p = false;
        this.f185754u = true;
        b(context);
    }
}
