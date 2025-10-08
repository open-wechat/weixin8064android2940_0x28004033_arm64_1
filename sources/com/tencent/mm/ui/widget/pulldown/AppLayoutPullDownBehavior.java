package com.tencent.mm.ui.widget.pulldown;

import a4.a;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import g4.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/ui/widget/pulldown/AppLayoutPullDownBehavior;", "Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class AppLayoutPullDownBehavior extends AppBarLayout.ScrollingViewBehavior {

    /* renamed from: m, reason: collision with root package name */
    public OverScroller f198992m;

    /* renamed from: n, reason: collision with root package name */
    public int f198993n;

    /* renamed from: o, reason: collision with root package name */
    public int f198994o;

    /* renamed from: p, reason: collision with root package name */
    public int f198995p;

    /* renamed from: q, reason: collision with root package name */
    public ValueAnimator f198996q;

    /* renamed from: r, reason: collision with root package name */
    public final Interpolator f198997r;

    public AppLayoutPullDownBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198997r = new DecelerateInterpolator(0.8f);
    }

    public final int D(View child, int i16) {
        o.g(child, "child");
        return (i16 == 2 || i16 == 8) ? child.getHeight() / 3 : (-child.getHeight()) / 3;
    }

    public final int E(View child) {
        o.g(child, "child");
        return (int) child.getTranslationY();
    }

    public final int F(View view, int i16, int i17, int i18) {
        int iB;
        float fAbs = 1 + (4 * ((Math.abs(E(view)) * 1.0f) / view.getHeight()));
        int iE = E(view) - ((int) ((i16 / (fAbs == 0.0f ? 1.0f : fAbs)) + 0.5f));
        int iE2 = E(view);
        if (iE2 < i17 || iE2 > i18 || iE2 == (iB = a.b(iE, i17, i18))) {
            return 0;
        }
        view.setTranslationY(iB);
        return iE2 - iB;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(android.view.View r6) {
        /*
            r5 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.o.g(r6, r0)
            int r0 = r5.E(r6)
            if (r0 != 0) goto Lc
            return
        Lc:
            android.animation.ValueAnimator r1 = r5.f198996q
            r2 = 0
            if (r1 != 0) goto L23
            int[] r1 = new int[r2]
            android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofInt(r1)
            r5.f198996q = r1
            if (r1 == 0) goto L23
            p55.a r3 = new p55.a
            r3.<init>(r5, r6)
            r1.addUpdateListener(r3)
        L23:
            android.animation.ValueAnimator r1 = r5.f198996q
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStarted()
            r3 = 1
            if (r1 != r3) goto L2f
            goto L30
        L2f:
            r3 = r2
        L30:
            if (r3 == 0) goto L33
            return
        L33:
            int r1 = java.lang.Math.abs(r0)
            float r1 = (float) r1
            r3 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r3
            int r6 = r6.getHeight()
            float r6 = (float) r6
            float r1 = r1 / r6
            r6 = 300(0x12c, float:4.2E-43)
            float r6 = (float) r6
            float r1 = r1 * r6
            android.animation.ValueAnimator r6 = r5.f198996q
            if (r6 == 0) goto L54
            int r1 = (int) r1
            r3 = 150(0x96, float:2.1E-43)
            int r1 = java.lang.Math.max(r1, r3)
            long r3 = (long) r1
            r6.setDuration(r3)
        L54:
            android.animation.ValueAnimator r6 = r5.f198996q
            if (r6 == 0) goto L5d
            android.view.animation.Interpolator r1 = r5.f198997r
            r6.setInterpolator(r1)
        L5d:
            android.animation.ValueAnimator r6 = r5.f198996q
            if (r6 == 0) goto L68
            int[] r0 = new int[]{r0, r2}
            r6.setIntValues(r0)
        L68:
            android.animation.ValueAnimator r6 = r5.f198996q
            if (r6 == 0) goto L6f
            r6.start()
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.pulldown.AppLayoutPullDownBehavior.G(android.view.View):void");
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout parent, View child, View dependency) {
        o.g(parent, "parent");
        o.g(child, "child");
        o.g(dependency, "dependency");
        return dependency instanceof AppBarLayout;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean d(CoordinatorLayout parent, View child, View dependency) {
        o.g(parent, "parent");
        o.g(child, "child");
        o.g(dependency, "dependency");
        super.d(parent, child, dependency);
        return false;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean f(CoordinatorLayout parent, View child, int i16) {
        o.g(parent, "parent");
        o.g(child, "child");
        Integer.TYPE.getName();
        super.f(parent, child, i16);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean h(CoordinatorLayout coordinatorLayout, View child, View target, float f16, float f17, boolean z16) {
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(target, "target");
        target.toString();
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean i(CoordinatorLayout coordinatorLayout, View child, View target, float f16, float f17) {
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(target, "target");
        if (this.f198992m == null) {
            this.f198992m = new OverScroller(coordinatorLayout.getContext());
        }
        OverScroller overScroller = this.f198992m;
        if (overScroller == null) {
            return false;
        }
        overScroller.fling(0, 0, 0, (int) f17, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void k(CoordinatorLayout coordinatorLayout, View child, View target, int i16, int i17, int[] consumed, int i18) {
        int iE;
        int iE2;
        int iB;
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(target, "target");
        o.g(consumed, "consumed");
        child.getClass().toString();
        target.getClass().toString();
        int i19 = 0;
        if (i17 != 0) {
            if (i17 < 0) {
                iE2 = E(coordinatorLayout);
                iE = 0;
            } else {
                iE = E(coordinatorLayout);
                iE2 = 0;
            }
            if (iE2 != iE) {
                int iE3 = E(coordinatorLayout) - i17;
                int iE4 = E(coordinatorLayout);
                if (iE4 >= iE2 && iE4 <= iE && iE4 != (iB = a.b(iE3, iE2, iE))) {
                    coordinatorLayout.setTranslationY(iB);
                    i19 = iE4 - iB;
                }
            }
        }
        consumed[1] = i19;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void m(CoordinatorLayout coordinatorLayout, View child, View target, int i16, int i17, int i18, int i19, int i26) {
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(target, "target");
        if (i17 != 0 || i19 == 0) {
            super.m(coordinatorLayout, child, target, i16, i17, i18, i19, i26);
            return;
        }
        if (i19 < 0) {
            if (i26 == 0) {
                F(coordinatorLayout, i19, 0, coordinatorLayout.getHeight());
                return;
            }
            OverScroller overScroller = this.f198992m;
            if (overScroller != null && overScroller.computeScrollOffset()) {
                float fAbs = Math.abs(overScroller.getCurrVelocity());
                if (this.f198995p <= 0) {
                    this.f198995p = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledMinimumFlingVelocity() * 15;
                }
                if (fAbs >= Math.abs(this.f198995p) && E(coordinatorLayout) < D(coordinatorLayout, this.f198993n)) {
                    F(coordinatorLayout, i19, E(coordinatorLayout), D(coordinatorLayout, this.f198993n));
                    return;
                }
            }
            o1.o(target, 1);
            return;
        }
        if (i19 > 0) {
            if (i26 == 0) {
                F(coordinatorLayout, i19, -coordinatorLayout.getHeight(), 0);
                return;
            }
            OverScroller overScroller2 = this.f198992m;
            if (overScroller2 != null && overScroller2.computeScrollOffset()) {
                float fAbs2 = Math.abs(overScroller2.getCurrVelocity());
                if (this.f198995p <= 0) {
                    this.f198995p = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledMinimumFlingVelocity() * 15;
                }
                if (fAbs2 >= Math.abs(this.f198995p) && E(coordinatorLayout) > D(coordinatorLayout, this.f198994o)) {
                    F(coordinatorLayout, i19, D(coordinatorLayout, this.f198994o), E(coordinatorLayout));
                    return;
                }
            }
            o1.o(target, 1);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void n(CoordinatorLayout coordinatorLayout, View child, View directTargetChild, View target, int i16, int i17) {
        OverScroller overScroller;
        ValueAnimator valueAnimator;
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(directTargetChild, "directTargetChild");
        o.g(target, "target");
        directTargetChild.toString();
        if (i17 == 0 && (valueAnimator = this.f198996q) != null && valueAnimator.isRunning()) {
            ValueAnimator valueAnimator2 = this.f198996q;
            o.d(valueAnimator2);
            valueAnimator2.cancel();
        }
        if (i17 == 0 && (overScroller = this.f198992m) != null) {
            overScroller.forceFinished(true);
        }
        if ((i16 & 2) != 0) {
            this.f198993n = 2;
            this.f198994o = 1;
        } else {
            this.f198993n = 8;
            this.f198994o = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean s(CoordinatorLayout coordinatorLayout, View child, View directTargetChild, View target, int i16, int i17) {
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(directTargetChild, "directTargetChild");
        o.g(target, "target");
        return (i16 & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void u(CoordinatorLayout coordinatorLayout, View child, View target, int i16) {
        o.g(coordinatorLayout, "coordinatorLayout");
        o.g(child, "child");
        o.g(target, "target");
        child.getClass().toString();
        target.toString();
        if (i16 != 0) {
            if (E(coordinatorLayout) != 0) {
                G(coordinatorLayout);
            }
        } else if (E(coordinatorLayout) != 0) {
            OverScroller overScroller = this.f198992m;
            if (overScroller == null || !overScroller.computeScrollOffset()) {
                G(coordinatorLayout);
            }
        }
    }
}
