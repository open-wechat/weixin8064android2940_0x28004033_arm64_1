package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0019B\u001d\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0016R\u0017\u0010\t\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/SpringBackLayout;", "Landroid/widget/LinearLayout;", "Lg4/l0;", "", "getNestedScrollAxes", "h", "I", "getMaxWidth", "()I", "maxWidth", "Lkotlin/Function0;", "Loh5/f0;", "i", "Ldi5/a;", "getMoveToEdgeCallback", "()Ldi5/a;", "setMoveToEdgeCallback", "(Ldi5/a;)V", "moveToEdgeCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/finder/view/yq", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SpringBackLayout extends LinearLayout implements g4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final View f123765d;

    /* renamed from: e, reason: collision with root package name */
    public final View f123766e;

    /* renamed from: f, reason: collision with root package name */
    public View f123767f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f123768g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final int maxWidth;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public di5.a moveToEdgeCallback;

    /* renamed from: m, reason: collision with root package name */
    public final int f123771m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpringBackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        setOrientation(0);
        this.f123765d = new View(context);
        this.f123766e = new View(context);
        this.maxWidth = is4.a.h(context, R.dimen.f36535df);
        this.f123771m = is4.a.h(context, R.dimen.f36550dv);
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final di5.a getMoveToEdgeCallback() {
        return this.moveToEdgeCallback;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return 0;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f123767f = getChildAt(0);
        int i16 = this.maxWidth;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i16, 0);
        addView(this.f123765d, 0, layoutParams);
        addView(this.f123766e, getChildCount(), layoutParams);
        scrollBy(i16, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        View view = this.f123767f;
        kotlin.jvm.internal.o.d(view);
        view.getLayoutParams().width = getMeasuredWidth();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        kotlin.jvm.internal.o.g(target, "target");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        kotlin.jvm.internal.o.g(target, "target");
        return getScrollX() != this.maxWidth;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(consumed, "consumed");
        getParent().requestDisallowInterceptTouchEvent(true);
        int i18 = this.maxWidth;
        boolean z16 = i16 < 0 && getScrollX() > i18 && !target.canScrollHorizontally(1);
        boolean z17 = i16 > 0 && !target.canScrollHorizontally(1);
        if (z16 || z17) {
            scrollBy(i16 / 2, 0);
            consumed[0] = i16;
        }
        if (i16 > 0 && getScrollX() > i18 && !target.canScrollHorizontally(-1)) {
            scrollTo(i18, 0);
        }
        if (i16 >= 0 || getScrollX() >= i18 || target.canScrollHorizontally(1)) {
            return;
        }
        scrollTo(i18, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View target, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(target, "target");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View child, View target, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        kotlin.jvm.internal.o.g(target, "target");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        kotlin.jvm.internal.o.g(target, "target");
        return (target instanceof RecyclerView) && !this.f123768g;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View target) {
        kotlin.jvm.internal.o.g(target, "target");
        startAnimation(new yq(this));
        int i16 = this.maxWidth;
        int scrollX = (i16 * 2) - getScrollX();
        int i17 = this.f123771m;
        if (scrollX < i17) {
            com.tencent.mm.sdk.platformtools.m2.j("SpringBackLayout", "moveToEdgeCallback scrollX " + getScrollX() + " maxWidth " + i16, null);
            di5.a aVar = this.moveToEdgeCallback;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("SpringBackLayout", "scrollX " + getScrollX() + " maxWidth " + i16 + ' ' + i17, null);
    }

    @Override // android.view.View
    public void scrollTo(int i16, int i17) {
        if (i16 < 0) {
            i16 = 0;
        } else {
            int i18 = this.maxWidth;
            if (i16 > i18 * 2) {
                i16 = i18 * 2;
            }
        }
        super.scrollTo(i16, i17);
    }

    public final void setMoveToEdgeCallback(di5.a aVar) {
        this.moveToEdgeCallback = aVar;
    }
}
