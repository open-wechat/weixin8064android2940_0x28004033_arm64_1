package com.tencent.mm.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.o3;
import androidx.recyclerview.widget.v1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.k3;
import s65.l3;
import s65.n3;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0006&B\u001b\b\u0016\u0012\u0006\u0010/\u001a\u00020.\u0012\b\u00101\u001a\u0004\u0018\u000100\u00a2\u0006\u0004\b2\u00103J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\"\u0010%\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/c2;", "adapter", "Loh5/f0;", "setAdapter", "Ls65/k3;", "U1", "Ls65/k3;", "getPageChangeListener", "()Ls65/k3;", "setPageChangeListener", "(Ls65/k3;)V", "pageChangeListener", "Landroidx/recyclerview/widget/o3;", "V1", "Landroidx/recyclerview/widget/o3;", "getSnapHelper", "()Landroidx/recyclerview/widget/o3;", "setSnapHelper", "(Landroidx/recyclerview/widget/o3;)V", "snapHelper", "", "W1", "Z", "getFrozeTouch", "()Z", "setFrozeTouch", "(Z)V", "frozeTouch", "X1", "getCanMakeCancelAsUp", "setCanMakeCancelAsUp", "canMakeCancelAsUp", "Y1", "getDisallowInterceptWhenHorizontalScroll", "setDisallowInterceptWhenHorizontalScroll", "disallowInterceptWhenHorizontalScroll", "Ls65/l3;", "Z1", "Ls65/l3;", "getOnInterceptTouchEvent", "()Ls65/l3;", "setOnInterceptTouchEvent", "(Ls65/l3;)V", "onInterceptTouchEvent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class RecyclerHorizontalViewPager extends RecyclerView {

    /* renamed from: U1, reason: from kotlin metadata */
    public k3 pageChangeListener;

    /* renamed from: V1, reason: from kotlin metadata */
    public o3 snapHelper;

    /* renamed from: W1, reason: from kotlin metadata */
    public boolean frozeTouch;

    /* renamed from: X1, reason: from kotlin metadata */
    public boolean canMakeCancelAsUp;

    /* renamed from: Y1, reason: from kotlin metadata */
    public boolean disallowInterceptWhenHorizontalScroll;

    /* renamed from: Z1, reason: from kotlin metadata */
    public l3 onInterceptTouchEvent;

    /* renamed from: a2, reason: collision with root package name */
    public float f200101a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerHorizontalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.canMakeCancelAsUp = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        if (ev5.getActionMasked() == 3 && this.canMakeCancelAsUp) {
            return super.dispatchTouchEvent(MotionEvent.obtain(ev5.getDownTime(), ev5.getEventTime(), 1, ev5.getX(), ev5.getY(), ev5.getMetaState()));
        }
        if (ev5.getAction() == 0 && this.disallowInterceptWhenHorizontalScroll) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        l3 l3Var = this.onInterceptTouchEvent;
        if (l3Var != null) {
            l3Var.a(ev5);
        }
        return super.dispatchTouchEvent(ev5);
    }

    public void f1(int i16, boolean z16, boolean z17) {
        k3 k3Var = this.pageChangeListener;
        if (k3Var != null) {
            k3Var.a(i16, z16, false);
        }
    }

    public final boolean getCanMakeCancelAsUp() {
        return this.canMakeCancelAsUp;
    }

    public final boolean getDisallowInterceptWhenHorizontalScroll() {
        return this.disallowInterceptWhenHorizontalScroll;
    }

    public final boolean getFrozeTouch() {
        return this.frozeTouch;
    }

    public final l3 getOnInterceptTouchEvent() {
        return this.onInterceptTouchEvent;
    }

    public final k3 getPageChangeListener() {
        return this.pageChangeListener;
    }

    public final o3 getSnapHelper() {
        return this.snapHelper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        o.g(event, "event");
        if (this.frozeTouch) {
            return false;
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(event);
        l3 l3Var = this.onInterceptTouchEvent;
        if (l3Var != null) {
            if (event.getAction() == 0) {
                this.f200101a2 = event.getX();
            }
            zOnInterceptTouchEvent = l3Var.b(-((int) (event.getX(0) - this.f200101a2)), event, zOnInterceptTouchEvent);
            if (!zOnInterceptTouchEvent) {
                MotionEvent motionEventObtain = MotionEvent.obtain(event);
                motionEventObtain.setAction(3);
                onTouchEvent(motionEventObtain);
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.frozeTouch) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(c2 c2Var) {
        if (this.snapHelper == null) {
            this.snapHelper = new v1();
        }
        o3 o3Var = this.snapHelper;
        if (o3Var != null) {
            o3Var.b(this);
        }
        super.setAdapter(c2Var);
        f(new n3(this));
    }

    public final void setCanMakeCancelAsUp(boolean z16) {
        this.canMakeCancelAsUp = z16;
    }

    public final void setDisallowInterceptWhenHorizontalScroll(boolean z16) {
        this.disallowInterceptWhenHorizontalScroll = z16;
    }

    public final void setFrozeTouch(boolean z16) {
        this.frozeTouch = z16;
    }

    public final void setOnInterceptTouchEvent(l3 l3Var) {
        this.onInterceptTouchEvent = l3Var;
    }

    public final void setPageChangeListener(k3 k3Var) {
        this.pageChangeListener = k3Var;
    }

    public final void setSnapHelper(o3 o3Var) {
        this.snapHelper = o3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerHorizontalViewPager(Context context) {
        super(context, null);
        o.g(context, "context");
        this.canMakeCancelAsUp = true;
    }
}
