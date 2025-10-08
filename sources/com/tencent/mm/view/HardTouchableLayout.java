package com.tencent.mm.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.tencent.mm.ui.widget.cropview.TouchEventLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.d1;
import s65.e1;
import s65.f1;
import s65.g1;
import s65.h1;
import s65.i1;
import s65.j1;
import s65.k1;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0006\u0017-\b&\u001f\u000fB\u001b\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\b\u00107\u001a\u0004\u0018\u000106\u00a2\u0006\u0004\b8\u00109B#\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\u0006\u0010;\u001a\u00020:\u00a2\u0006\u0004\b8\u0010<J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0016R$\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\u0005\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/view/HardTouchableLayout;", "Lcom/tencent/mm/ui/widget/cropview/TouchEventLayout;", "Landroid/view/View$OnLongClickListener;", "l", "Loh5/f0;", "setOnLongClickListener", "Landroid/view/View$OnClickListener;", "setOnClickListener", "Ls65/f1;", "n", "Ls65/f1;", "getOnLongClickListener", "()Ls65/f1;", "(Ls65/f1;)V", "onLongClickListener", "Ls65/i1;", "o", "Ls65/i1;", "getOnSingleClickListener", "()Ls65/i1;", "setOnSingleClickListener", "(Ls65/i1;)V", "onSingleClickListener", "Ls65/d1;", "p", "Ls65/d1;", "getOnDoubleClickListener", "()Ls65/d1;", "setOnDoubleClickListener", "(Ls65/d1;)V", "onDoubleClickListener", "Ls65/h1;", "onScrollListener", "Ls65/h1;", "getOnScrollListener", "()Ls65/h1;", "setOnScrollListener", "(Ls65/h1;)V", "Ls65/g1;", "onScaleListener", "Ls65/g1;", "getOnScaleListener", "()Ls65/g1;", "setOnScaleListener", "(Ls65/g1;)V", "Ls65/e1;", "onInterceptTouchEventCallback", "Ls65/e1;", "getOnInterceptTouchEventCallback", "()Ls65/e1;", "setOnInterceptTouchEventCallback", "(Ls65/e1;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class HardTouchableLayout extends TouchEventLayout {

    /* renamed from: q */
    public static int f199991q;

    /* renamed from: r */
    public static int f199992r;

    /* renamed from: n, reason: from kotlin metadata */
    public f1 onLongClickListener;

    /* renamed from: o, reason: from kotlin metadata */
    public i1 onSingleClickListener;

    /* renamed from: p, reason: from kotlin metadata */
    public d1 onDoubleClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HardTouchableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setEnableFling(false);
        setEnableOverScroll(false);
        setEnableScale(false);
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.View
    public boolean canScrollHorizontally(int i16) {
        return this.isEnableTouch;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.View
    public boolean canScrollVertically(int i16) {
        return this.isEnableTouch;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        o.g(event, "event");
        if (event.getAction() == 0) {
            f199991q = (int) event.getRawX();
            f199992r = (int) event.getRawY();
        }
        super.onTouch(this, event);
        if (event.getAction() != 3 && event.getAction() != 1) {
            event.getAction();
        }
        return super.dispatchTouchEvent(event);
    }

    public final d1 getOnDoubleClickListener() {
        return this.onDoubleClickListener;
    }

    public final e1 getOnInterceptTouchEventCallback() {
        return null;
    }

    public final f1 getOnLongClickListener() {
        return this.onLongClickListener;
    }

    public final g1 getOnScaleListener() {
        return null;
    }

    public final h1 getOnScrollListener() {
        return null;
    }

    public final i1 getOnSingleClickListener() {
        return this.onSingleClickListener;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        o.g(e16, "e");
        d1 d1Var = this.onDoubleClickListener;
        if (d1Var != null) {
            d1Var.a(this, e16);
        }
        super.onDoubleTap(e16);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev5) {
        o.g(ev5, "ev");
        return super.onInterceptTouchEvent(ev5);
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        View.OnLongClickListener onLongClickListener;
        o.g(e16, "e");
        super.onLongPress(e16);
        f1 f1Var = this.onLongClickListener;
        if (f1Var == null || (onLongClickListener = ((k1) f1Var).f352542a) == null) {
            return;
        }
        onLongClickListener.onLongClick(this);
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        o.g(detector, "detector");
        return this.isEnableScale;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        o.g(detector, "detector");
        return this.isEnableScale;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
        o.g(detector, "detector");
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        o.g(e16, "e");
        i1 i1Var = this.onSingleClickListener;
        if (i1Var == null) {
            return true;
        }
        i1Var.a(this, e16);
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cropview.TouchEventLayout, android.view.View.OnTouchListener
    public boolean onTouch(View v16, MotionEvent event) {
        o.g(v16, "v");
        o.g(event, "event");
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onSingleClickListener = new j1(onClickListener);
    }

    public final void setOnDoubleClickListener(d1 d1Var) {
        this.onDoubleClickListener = d1Var;
    }

    public final void setOnInterceptTouchEventCallback(e1 e1Var) {
    }

    public final void setOnLongClickListener(f1 f1Var) {
        this.onLongClickListener = f1Var;
    }

    public final void setOnScaleListener(g1 g1Var) {
    }

    public final void setOnScrollListener(h1 h1Var) {
    }

    public final void setOnSingleClickListener(i1 i1Var) {
        this.onSingleClickListener = i1Var;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.onLongClickListener = new k1(onLongClickListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HardTouchableLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        setEnableFling(false);
        setEnableOverScroll(false);
        setEnableScale(false);
    }
}
