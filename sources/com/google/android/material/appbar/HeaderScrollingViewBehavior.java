package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g4.o1;
import g4.v;
import g4.v2;
import g4.x0;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* renamed from: f, reason: collision with root package name */
    public final Rect f25960f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f25961g;

    /* renamed from: h, reason: collision with root package name */
    public int f25962h;

    /* renamed from: i, reason: collision with root package name */
    public int f25963i;

    public HeaderScrollingViewBehavior() {
        this.f25960f = new Rect();
        this.f25961g = new Rect();
        this.f25962h = 0;
    }

    public abstract View A(List list);

    public float B(View view) {
        return 1.0f;
    }

    public int C(View view) {
        return view.getMeasuredHeight();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i16, int i17, int i18, int i19) {
        View viewA;
        int i26 = view.getLayoutParams().height;
        if ((i26 != -1 && i26 != -2) || (viewA = A(coordinatorLayout.l(view))) == null) {
            return false;
        }
        WeakHashMap weakHashMap = o1.f235921a;
        if (x0.b(viewA) && !x0.b(view)) {
            view.setFitsSystemWindows(true);
            if (x0.b(view)) {
                view.requestLayout();
                return true;
            }
        }
        int size = View.MeasureSpec.getSize(i18);
        if (size == 0) {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.u(view, i16, i17, View.MeasureSpec.makeMeasureSpec((size - viewA.getMeasuredHeight()) + C(viewA), i26 == -1 ? 1073741824 : Integer.MIN_VALUE), i19);
        return true;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    public void y(CoordinatorLayout coordinatorLayout, View view, int i16) {
        View viewA = A(coordinatorLayout.l(view));
        int iB = 0;
        if (viewA == null) {
            coordinatorLayout.t(view, i16);
            this.f25962h = 0;
            return;
        }
        androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        int bottom = viewA.getBottom() + ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
        int height = ((coordinatorLayout.getHeight() + viewA.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
        Rect rect = this.f25960f;
        rect.set(paddingLeft, bottom, width, height);
        v2 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (x0.b(coordinatorLayout) && !x0.b(view)) {
                rect.left += lastWindowInsets.c();
                rect.right -= lastWindowInsets.d();
            }
        }
        Rect rect2 = this.f25961g;
        int i17 = cVar.f6683c;
        if (i17 == 0) {
            i17 = 8388659;
        }
        v.b(i17, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i16);
        if (this.f25963i != 0) {
            float fB = B(viewA);
            int i18 = this.f25963i;
            iB = a4.a.b((int) (fB * i18), 0, i18);
        }
        view.layout(rect2.left, rect2.top - iB, rect2.right, rect2.bottom - iB);
        this.f25962h = rect2.top - viewA.getBottom();
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25960f = new Rect();
        this.f25961g = new Rect();
        this.f25962h = 0;
    }
}
