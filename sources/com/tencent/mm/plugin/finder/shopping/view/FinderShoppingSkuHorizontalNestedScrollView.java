package com.tencent.mm.plugin.finder.shopping.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.HorizontalScrollView;
import com.tencent.mm.sdk.platformtools.m2;
import g4.g0;
import g4.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB%\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderShoppingSkuHorizontalNestedScrollView;", "Landroid/widget/HorizontalScrollView;", "Lg4/g0;", "", "enabled", "Loh5/f0;", "setNestedScrollingEnabled", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderShoppingSkuHorizontalNestedScrollView extends HorizontalScrollView implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f118920d;

    /* renamed from: e, reason: collision with root package name */
    public final i0 f118921e;

    /* renamed from: f, reason: collision with root package name */
    public float f118922f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f118923g;

    public FinderShoppingSkuHorizontalNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f118920d = "FinderShoppingSkuHorizontalNestedScrollView";
        this.f118921e = new i0(this);
        this.f118923g = new int[2];
        ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f16, float f17, boolean z16) {
        return this.f118921e.a(f16, f17, z16);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f16, float f17) {
        return this.f118921e.b(f16, f17);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        return this.f118921e.c(i16, i17, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i16, int i17, int i18, int i19, int[] iArr) {
        return this.f118921e.e(i16, i17, i18, i19, iArr);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f118921e.h(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f118921e.f235894d;
    }

    @Override // g4.g0
    public void o(int i16) {
        this.f118921e.k(i16);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        int actionMasked = ev5.getActionMasked();
        if (actionMasked == 0) {
            this.f118922f = ev5.getX();
            this.f118921e.j(1, 0);
        } else if (actionMasked == 1) {
            o(0);
        }
        return super.onInterceptTouchEvent(ev5);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        int scrollX = getScrollX();
        boolean zOnTouchEvent = super.onTouchEvent(ev5);
        int actionMasked = ev5.getActionMasked();
        if (actionMasked == 0) {
            this.f118922f = ev5.getX();
            this.f118921e.j(1, 0);
        } else if (actionMasked == 1) {
            o(0);
        } else if (actionMasked == 2) {
            float x16 = this.f118922f - ev5.getX();
            m2.j(this.f118920d, "on move lastX = " + this.f118922f + ", curX = " + ev5.getX() + ", oldX = " + scrollX + ", scrollX = " + getScrollX(), null);
            this.f118922f = ev5.getX();
            int scrollX2 = getScrollX() - scrollX;
            this.f118921e.f(scrollX2, 0, (int) (x16 - ((float) scrollX2)), 0, this.f118923g, 0, null);
        }
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z16) {
        this.f118921e.i(z16);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i16) {
        return this.f118921e.j(i16, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f118921e.k(0);
    }

    public FinderShoppingSkuHorizontalNestedScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f118920d = "FinderShoppingSkuHorizontalNestedScrollView";
        this.f118921e = new i0(this);
        this.f118923g = new int[2];
        ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setNestedScrollingEnabled(true);
    }
}
