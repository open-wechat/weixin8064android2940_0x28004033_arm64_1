package com.tencent.mm.plugin.scanner.ui.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import di5.l;
import fo3.a1;
import fo3.b1;
import fo3.c1;
import fo3.x0;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r75.a0;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0011B\u001d\b\u0016\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u00a2\u0006\u0004\b0\u00101B%\b\u0016\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\u0006\u00102\u001a\u00020\u0003\u00a2\u0006\u0004\b0\u00103J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0002J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0014J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010#\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\"\u0010%\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\u0014\u0010)\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00038BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010(\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/widget/ScanProductListLayout;", "Landroid/widget/RelativeLayout;", "", "", "height", "Loh5/f0;", "setRecyclerViewOriginalStatus", "topMargin", "setRecyclerViewMarginTop", "Landroid/view/ViewGroup$MarginLayoutParams;", "getRecyclerViewMarginLayoutParams", "", "getBottomFadingEdgeStrength", "getTopFadingEdgeStrength", "", "disallowIntercept", "setDisallowInterceptTouchEvent", "Lfo3/x0;", "d", "Lfo3/x0;", "getProductListCallBack", "()Lfo3/x0;", "setProductListCallBack", "(Lfo3/x0;)V", "productListCallBack", "y", "Z", "getAdjustPaddingTop", "()Z", "setAdjustPaddingTop", "(Z)V", "adjustPaddingTop", "z", "getAdjustPaddingBottom", "setAdjustPaddingBottom", "adjustPaddingBottom", "B", "isAnimating", "setAnimating", "getRecyclerViewItemCount", "()I", "recyclerViewItemCount", "getCloseStateTopMargin", "closeStateTopMargin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-scan_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ScanProductListLayout extends RelativeLayout implements a0 {
    public static final /* synthetic */ int C = 0;
    public int A;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean isAnimating;

    /* renamed from: d, reason: from kotlin metadata */
    public x0 productListCallBack;

    /* renamed from: e */
    public ViewConfiguration f150388e;

    /* renamed from: f */
    public RecyclerView f150389f;

    /* renamed from: g */
    public float f150390g;

    /* renamed from: h */
    public float f150391h;

    /* renamed from: i */
    public int f150392i;

    /* renamed from: m */
    public boolean f150393m;

    /* renamed from: n */
    public boolean f150394n;

    /* renamed from: o */
    public boolean f150395o;

    /* renamed from: p */
    public boolean f150396p;

    /* renamed from: q */
    public boolean f150397q;

    /* renamed from: r */
    public boolean f150398r;

    /* renamed from: s */
    public int f150399s;

    /* renamed from: t */
    public int f150400t;

    /* renamed from: u */
    public int f150401u;

    /* renamed from: v */
    public float f150402v;

    /* renamed from: w */
    public float f150403w;

    /* renamed from: x */
    public VelocityTracker f150404x;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean adjustPaddingTop;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean adjustPaddingBottom;

    public ScanProductListLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f();
    }

    public final int getCloseStateTopMargin() {
        return getHeight() - this.f150400t;
    }

    private final int getRecyclerViewItemCount() {
        RecyclerView recyclerView = this.f150389f;
        if (recyclerView == null) {
            return 0;
        }
        o.d(recyclerView);
        c2 adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return 0;
        }
        return adapter.getItemCount();
    }

    private final ViewGroup.MarginLayoutParams getRecyclerViewMarginLayoutParams() {
        RecyclerView recyclerView = this.f150389f;
        if (recyclerView == null) {
            return null;
        }
        o.d(recyclerView);
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    public final void setRecyclerViewMarginTop(int i16) {
        ViewGroup.MarginLayoutParams recyclerViewMarginLayoutParams;
        getHeight();
        if (this.f150389f == null || (recyclerViewMarginLayoutParams = getRecyclerViewMarginLayoutParams()) == null) {
            return;
        }
        recyclerViewMarginLayoutParams.topMargin = i16;
        RecyclerView recyclerView = this.f150389f;
        o.d(recyclerView);
        recyclerView.setLayoutParams(recyclerViewMarginLayoutParams);
    }

    private final void setRecyclerViewOriginalStatus(int i16) {
        this.f150398r = false;
        g((i16 - this.f150400t) - 0, 0);
    }

    public final boolean c() {
        RecyclerView recyclerView = this.f150389f;
        if (recyclerView == null) {
            return false;
        }
        o.d(recyclerView);
        boolean zCanScrollVertically = recyclerView.canScrollVertically(1);
        m2.j("MicroMsg.ScanProductListLayout", "canChildScrollDown:" + zCanScrollVertically, null);
        return zCanScrollVertically;
    }

    public final boolean d() {
        RecyclerView recyclerView = this.f150389f;
        if (recyclerView == null) {
            return false;
        }
        o.d(recyclerView);
        boolean zCanScrollVertically = recyclerView.canScrollVertically(-1);
        m2.j("MicroMsg.ScanProductListLayout", "canChildScrollUp:" + zCanScrollVertically, null);
        return zCanScrollVertically;
    }

    public final void e(int i16, boolean z16, boolean z17) {
        if (this.isAnimating) {
            m2.e("MicroMsg.ScanProductListLayout", "doRecyclerViewScrollBy isAnimating, return", null);
            return;
        }
        this.f150396p = true;
        ViewGroup.MarginLayoutParams recyclerViewMarginLayoutParams = getRecyclerViewMarginLayoutParams();
        if (recyclerViewMarginLayoutParams == null) {
            return;
        }
        int i17 = recyclerViewMarginLayoutParams.topMargin;
        int i18 = recyclerViewMarginLayoutParams.bottomMargin;
        if (z16) {
            i17 += i16;
        }
        if (z17) {
            i18 += -i16;
        }
        m2.e("MicroMsg.ScanProductListLayout", "doRecyclerViewScrollBy deltaY:" + i16 + ", currentPaddingTop:" + i17 + ", currentPaddingBottom:" + i18 + ", adjustPaddingTop:" + z16 + ", adjustPaddingBottom:" + z17, null);
        g(i17, i18);
    }

    public final void f() {
        this.f150388e = ViewConfiguration.get(getContext());
        this.f150400t = a.b(getContext(), 112);
        this.f150401u = a.b(getContext(), 56);
        this.f150399s = lk.a(getContext(), 20);
    }

    public final void g(int i16, int i17) {
        ViewGroup.MarginLayoutParams recyclerViewMarginLayoutParams;
        getHeight();
        if (this.f150389f == null || (recyclerViewMarginLayoutParams = getRecyclerViewMarginLayoutParams()) == null) {
            return;
        }
        recyclerViewMarginLayoutParams.topMargin = i16;
        recyclerViewMarginLayoutParams.bottomMargin = i17;
        RecyclerView recyclerView = this.f150389f;
        o.d(recyclerView);
        recyclerView.setLayoutParams(recyclerViewMarginLayoutParams);
    }

    public final boolean getAdjustPaddingBottom() {
        return this.adjustPaddingBottom;
    }

    public final boolean getAdjustPaddingTop() {
        return this.adjustPaddingTop;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return 1.0f;
    }

    public final x0 getProductListCallBack() {
        return this.productListCallBack;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return 1.0f;
    }

    public final void h(int i16, int i17, boolean z16, l lVar) {
        if (this.f150389f == null) {
            return;
        }
        if (this.isAnimating) {
            m2.e("MicroMsg.ScanProductListLayout", "smoothScrollTo  startY:" + i16 + ", endY:" + i17 + "   isAnimating", null);
            return;
        }
        m2.j("MicroMsg.ScanProductListLayout", "smoothScrollTo  startY:" + i16 + ", endY:" + i17 + ",  adjustPaddingBottom:" + z16, null);
        lVar.invoke(0);
        if (i16 == i17) {
            m2.s("MicroMsg.ScanProductListLayout", "smoothScrollTo  startPaddingTop == endPaddingTop", null);
            lVar.invoke(1);
            return;
        }
        this.isAnimating = true;
        ViewGroup.MarginLayoutParams recyclerViewMarginLayoutParams = getRecyclerViewMarginLayoutParams();
        if (recyclerViewMarginLayoutParams == null) {
            return;
        }
        int i18 = recyclerViewMarginLayoutParams.bottomMargin;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addListener(new a1(this, i17, i16, i18, z16, lVar));
        valueAnimatorOfInt.addUpdateListener(new b1(i16, i18, z16, this));
        valueAnimatorOfInt.start();
    }

    public final void i() {
        m2.s("MicroMsg.ScanProductListLayout", "smoothScrollToCloseStatus", null);
        ViewGroup.MarginLayoutParams recyclerViewMarginLayoutParams = getRecyclerViewMarginLayoutParams();
        if (recyclerViewMarginLayoutParams == null) {
            return;
        }
        h(recyclerViewMarginLayoutParams.topMargin, getCloseStateTopMargin(), false, new c1(this));
    }

    public final void j() {
        int recyclerViewItemCount = getRecyclerViewItemCount();
        int height = getHeight();
        if (recyclerViewItemCount < 4) {
            this.A = height - this.f150400t;
        } else {
            int i16 = this.f150401u;
            int i17 = (height - (recyclerViewItemCount * i16)) + i16;
            this.A = i17;
            if (i17 < 0) {
                this.A = 0;
            }
        }
        m2.j("MicroMsg.ScanProductListLayout", "updateRecyclerViewExpandStatusPaddingTop:" + this.A, null);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        int childCount = getChildCount();
        if (!(childCount <= 1)) {
            throw new IllegalStateException("ScanProductListLayout only can host a RecyclerView element".toString());
        }
        if (childCount == 1) {
            View childAt = getChildAt(0);
            if (!(childAt instanceof RecyclerView)) {
                throw new IllegalStateException("ScanProductListLayout only can host a RecyclerView element".toString());
            }
            o.d(childAt);
            RecyclerView recyclerView = (RecyclerView) childAt;
            this.f150389f = recyclerView;
            recyclerView.setOverScrollMode(2);
        }
        super.onFinishInflate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (zOnInterceptTouchEvent) {
            return zOnInterceptTouchEvent;
        }
        boolean z16 = false;
        if (motionEvent == null) {
            return false;
        }
        if (this.f150404x == null) {
            this.f150404x = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f150404x;
        o.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        VelocityTracker velocityTracker2 = this.f150404x;
        o.d(velocityTracker2);
        velocityTracker2.computeCurrentVelocity(1000);
        VelocityTracker velocityTracker3 = this.f150404x;
        o.d(velocityTracker3);
        int xVelocity = (int) velocityTracker3.getXVelocity();
        VelocityTracker velocityTracker4 = this.f150404x;
        o.d(velocityTracker4);
        int yVelocity = (int) velocityTracker4.getYVelocity();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f150402v = motionEvent.getRawX();
            this.f150403w = motionEvent.getRawY();
            this.f150390g = motionEvent.getRawY();
            this.f150391h = 0.0f;
            this.f150392i = 0;
            this.f150393m = false;
            this.adjustPaddingTop = false;
            this.adjustPaddingBottom = false;
            this.f150394n = false;
            this.f150395o = false;
            this.f150396p = false;
            j();
        } else if (action != 1 && action == 2) {
            float rawX = motionEvent.getRawX() - this.f150402v;
            float rawY = motionEvent.getRawY() - this.f150403w;
            if (Math.abs(rawY) >= 5.0f && Math.abs(rawX) <= 250.0f && Math.abs(yVelocity) > Math.abs(xVelocity) && Math.abs(yVelocity) > 0 && Math.abs(rawY) > Math.abs(rawX)) {
                m2.j("MicroMsg.ScanProductListLayout", "onInterceptTouchEvent scroll vertical, scrollDown: %s, scrollUp: %s, ty: %s", Boolean.valueOf(c()), Boolean.valueOf(d()), Float.valueOf(rawY));
                z16 = ((rawY <= 0.0f || d()) && (rawY >= 0.0f || c())) ? !this.f150398r : true;
            }
        }
        motionEvent.getAction();
        return z16;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        m2.j("MicroMsg.ScanProductListLayout", "onSizeChanged:" + i17, null);
        setRecyclerViewOriginalStatus(i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x0248  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.widget.ScanProductListLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setAdjustPaddingBottom(boolean z16) {
        this.adjustPaddingBottom = z16;
    }

    public final void setAdjustPaddingTop(boolean z16) {
        this.adjustPaddingTop = z16;
    }

    public final void setAnimating(boolean z16) {
        this.isAnimating = z16;
    }

    public final void setDisallowInterceptTouchEvent(boolean z16) {
        this.f150397q = z16;
    }

    public final void setProductListCallBack(x0 x0Var) {
        this.productListCallBack = x0Var;
    }

    public ScanProductListLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        f();
    }
}
