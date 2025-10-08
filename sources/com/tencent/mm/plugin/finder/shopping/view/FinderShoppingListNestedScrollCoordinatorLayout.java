package com.tencent.mm.plugin.finder.shopping.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.sdk.platformtools.m2;
import g4.g0;
import g4.i0;
import g4.w1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zk2.q6;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB#\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderShoppingListNestedScrollCoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Lg4/g0;", "", "enabled", "Loh5/f0;", "setNestedScrollingEnabled", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderShoppingListNestedScrollCoordinatorLayout extends CoordinatorLayout implements g0 {
    public final String D;
    public final i0 E;
    public AppBarLayout F;
    public boolean G;
    public boolean H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderShoppingListNestedScrollCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.D = "NestedScrollCoordinatorLayout";
        this.E = new i0(this);
        this.G = true;
        setNestedScrollingEnabled(true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, g4.j0
    public boolean C(View child, View target, int i16, int i17) {
        o.g(child, "child");
        o.g(target, "target");
        return startNestedScroll(i16) || super.C(child, target, i16, i17);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f16, float f17, boolean z16) {
        return this.E.a(f16, f17, z16);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f16, float f17) {
        return this.E.b(f16, f17);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        return this.E.c(i16, i17, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i16, int i17, int i18, int i19, int[] iArr) {
        return this.E.e(i16, i17, i18, i19, iArr);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, g4.j0
    public void g(View target, int i16) {
        o.g(target, "target");
        super.g(target, i16);
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.E.h(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.E.f235894d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, g4.j0
    public void j(View target, int i16, int i17, int i18, int i19, int i26) {
        o.g(target, "target");
        super.j(target, i16, i17, i18, i19, i26);
        m2.j(this.D, "onNestedScroll, dyUnconsumed = " + i19, null);
        if (i19 < 0) {
            if (this.G) {
                dispatchNestedScroll(i16, i17, i18, i19, null);
            }
        } else if (this.H) {
            dispatchNestedScroll(i16, i17, i18, i19, null);
        }
    }

    @Override // g4.g0
    public void o(int i16) {
        this.E.k(i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    @Override // android.view.View
    public void onFinishInflate() {
        AppBarLayout next;
        super.onFinishInflate();
        m2.j(this.D, "on set appbarLayout", null);
        w1 w1Var = new w1(this);
        while (true) {
            if (!w1Var.hasNext()) {
                next = 0;
                break;
            } else {
                next = w1Var.next();
                if (((View) next) instanceof AppBarLayout) {
                    break;
                }
            }
        }
        AppBarLayout appBarLayout = next instanceof AppBarLayout ? next : null;
        this.F = appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.a(new q6(this));
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        return dispatchNestedFling(f16, f17, z16) || super.onNestedFling(target, f16, f17, z16);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        o.g(target, "target");
        return super.onNestedPreFling(target, f16, f17);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, g4.j0
    public void s(View target, int i16, int i17, int[] consumed, int i18) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        if (dispatchNestedPreScroll(i16, i17, consumed, null)) {
            return;
        }
        super.s(target, i16, i17, consumed, i18);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z16) {
        this.E.i(z16);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i16) {
        return this.E.j(i16, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.E.k(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderShoppingListNestedScrollCoordinatorLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.D = "NestedScrollCoordinatorLayout";
        this.E = new i0(this);
        this.G = true;
        setNestedScrollingEnabled(true);
    }
}
