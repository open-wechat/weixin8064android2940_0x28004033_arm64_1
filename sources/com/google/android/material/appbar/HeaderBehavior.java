package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes12.dex */
public abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* renamed from: f, reason: collision with root package name */
    public Runnable f25953f;

    /* renamed from: g, reason: collision with root package name */
    public OverScroller f25954g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f25955h;

    /* renamed from: i, reason: collision with root package name */
    public int f25956i;

    /* renamed from: m, reason: collision with root package name */
    public int f25957m;

    /* renamed from: n, reason: collision with root package name */
    public int f25958n;

    /* renamed from: o, reason: collision with root package name */
    public VelocityTracker f25959o;

    public HeaderBehavior() {
        this.f25956i = -1;
        this.f25958n = -1;
    }

    public boolean A(View view) {
        return false;
    }

    public int B(View view) {
        return -view.getHeight();
    }

    public int C(View view) {
        return view.getHeight();
    }

    public void D(CoordinatorLayout coordinatorLayout, View view) {
    }

    public int E(CoordinatorLayout coordinatorLayout, View view, int i16) {
        return F(coordinatorLayout, view, i16, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int F(CoordinatorLayout coordinatorLayout, View view, int i16, int i17, int i18) {
        int iB;
        int iW = w();
        if (i17 == 0 || iW < i17 || iW > i18 || iW == (iB = a4.a.b(i16, i17, i18))) {
            return 0;
        }
        z(iB);
        return iW - iB;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(androidx.coordinatorlayout.widget.CoordinatorLayout r5, android.view.View r6, android.view.MotionEvent r7) {
        /*
            r4 = this;
            int r0 = r4.f25958n
            if (r0 >= 0) goto L12
            android.content.Context r0 = r5.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r4.f25958n = r0
        L12:
            int r0 = r7.getAction()
            r1 = 2
            r2 = 1
            if (r0 != r1) goto L1f
            boolean r0 = r4.f25955h
            if (r0 == 0) goto L1f
            return r2
        L1f:
            int r0 = r7.getActionMasked()
            r3 = 0
            if (r0 == 0) goto L60
            r5 = -1
            if (r0 == r2) goto L51
            if (r0 == r1) goto L2f
            r6 = 3
            if (r0 == r6) goto L51
            goto L8a
        L2f:
            int r6 = r4.f25956i
            if (r6 != r5) goto L34
            goto L8a
        L34:
            int r6 = r7.findPointerIndex(r6)
            if (r6 != r5) goto L3b
            goto L8a
        L3b:
            float r5 = r7.getY(r6)
            int r5 = (int) r5
            int r6 = r4.f25957m
            int r6 = r5 - r6
            int r6 = java.lang.Math.abs(r6)
            int r0 = r4.f25958n
            if (r6 <= r0) goto L8a
            r4.f25955h = r2
            r4.f25957m = r5
            goto L8a
        L51:
            r4.f25955h = r3
            r4.f25956i = r5
            android.view.VelocityTracker r5 = r4.f25959o
            if (r5 == 0) goto L8a
            r5.recycle()
            r5 = 0
            r4.f25959o = r5
            goto L8a
        L60:
            r4.f25955h = r3
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            boolean r2 = r4.A(r6)
            if (r2 == 0) goto L8a
            boolean r5 = r5.q(r6, r0, r1)
            if (r5 == 0) goto L8a
            r4.f25957m = r1
            int r5 = r7.getPointerId(r3)
            r4.f25956i = r5
            android.view.VelocityTracker r5 = r4.f25959o
            if (r5 != 0) goto L8a
            android.view.VelocityTracker r5 = android.view.VelocityTracker.obtain()
            r4.f25959o = r5
        L8a:
            android.view.VelocityTracker r5 = r4.f25959o
            if (r5 == 0) goto L91
            r5.addMovement(r7)
        L91:
            boolean r5 = r4.f25955h
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.HeaderBehavior.e(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f25958n < 0) {
            this.f25958n = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f25959o;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    this.f25959o.computeCurrentVelocity(1000);
                    float yVelocity = this.f25959o.getYVelocity(this.f25956i);
                    int i16 = -C(view);
                    Runnable runnable = this.f25953f;
                    if (runnable != null) {
                        view.removeCallbacks(runnable);
                        this.f25953f = null;
                    }
                    if (this.f25954g == null) {
                        this.f25954g = new OverScroller(view.getContext());
                    }
                    this.f25954g.fling(0, w(), 0, Math.round(yVelocity), 0, 0, i16, 0);
                    if (this.f25954g.computeScrollOffset()) {
                        k kVar = new k(this, coordinatorLayout, view);
                        this.f25953f = kVar;
                        WeakHashMap weakHashMap = o1.f235921a;
                        x0.m(view, kVar);
                    } else {
                        D(coordinatorLayout, view);
                    }
                }
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f25956i);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                int y16 = (int) motionEvent.getY(iFindPointerIndex);
                int i17 = this.f25957m - y16;
                if (!this.f25955h) {
                    int iAbs = Math.abs(i17);
                    int i18 = this.f25958n;
                    if (iAbs > i18) {
                        this.f25955h = true;
                        i17 = i17 > 0 ? i17 - i18 : i17 + i18;
                    }
                }
                if (this.f25955h) {
                    this.f25957m = y16;
                    F(coordinatorLayout, view, x() - i17, B(view), 0);
                }
            } else if (actionMasked == 3) {
            }
            this.f25955h = false;
            this.f25956i = -1;
            VelocityTracker velocityTracker2 = this.f25959o;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f25959o = null;
            }
        } else {
            int x16 = (int) motionEvent.getX();
            int y17 = (int) motionEvent.getY();
            if (!coordinatorLayout.q(view, x16, y17) || !A(view)) {
                return false;
            }
            this.f25957m = y17;
            this.f25956i = motionEvent.getPointerId(0);
            if (this.f25959o == null) {
                this.f25959o = VelocityTracker.obtain();
            }
        }
        VelocityTracker velocityTracker3 = this.f25959o;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
        }
        return true;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25956i = -1;
        this.f25958n = -1;
    }
}
