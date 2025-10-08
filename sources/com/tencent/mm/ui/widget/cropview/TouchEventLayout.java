package com.tencent.mm.ui.widget.cropview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import ie0.a;
import j55.j0;
import j55.k0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import w71.m;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001b\b\u0016\u0012\u0006\u0010%\u001a\u00020$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u00a2\u0006\u0004\b(\u0010)B#\b\u0016\u0012\u0006\u0010%\u001a\u00020$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\u0006\u0010+\u001a\u00020*\u00a2\u0006\u0004\b(\u0010,R\"\u0010\t\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\"\u0010\u0011\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\"\u0010\u0014\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\"\u0010\u0017\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"\u00a8\u0006-"}, d2 = {"Lcom/tencent/mm/ui/widget/cropview/TouchEventLayout;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnTouchListener;", "Landroid/view/ScaleGestureDetector$OnScaleGestureListener;", "Landroid/view/GestureDetector$OnGestureListener;", "Landroid/view/GestureDetector$OnDoubleTapListener;", "", "d", "Z", "isEnableTouch", "()Z", "setEnableTouch", "(Z)V", "e", "isEnableScale", "setEnableScale", "f", "isEnableFling", "setEnableFling", "g", "isEnableOverScroll", "setEnableOverScroll", "h", "isEnableScroll", "setEnableScroll", "Landroid/view/ScaleGestureDetector;", "i", "Loh5/g;", "getScaleDetector", "()Landroid/view/ScaleGestureDetector;", "scaleDetector", "Landroid/view/GestureDetector;", "m", "getTouchDetector", "()Landroid/view/GestureDetector;", "touchDetector", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class TouchEventLayout extends FrameLayout implements View.OnTouchListener, ScaleGestureDetector.OnScaleGestureListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean isEnableTouch;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean isEnableScale;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean isEnableFling;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean isEnableOverScroll;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isEnableScroll;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g scaleDetector;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g touchDetector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchEventLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.isEnableTouch = true;
        this.isEnableScale = true;
        this.isEnableFling = true;
        this.isEnableOverScroll = true;
        this.isEnableScroll = true;
        this.scaleDetector = h.a(new j0(this));
        this.touchDetector = h.a(new k0(this));
    }

    private final ScaleGestureDetector getScaleDetector() {
        return (ScaleGestureDetector) this.scaleDetector.getValue();
    }

    public void c(MotionEvent e16) {
        o.g(e16, "e1");
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        return true;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i16) {
        return true;
    }

    public final GestureDetector getTouchDetector() {
        return (GestureDetector) this.touchDetector.getValue();
    }

    public boolean onDoubleTap(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/widget/cropview/TouchEventLayout", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        a.i(true, this, "com/tencent/mm/ui/widget/cropview/TouchEventLayout", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e16) {
        o.g(e16, "e");
        return true;
    }

    public boolean onDown(MotionEvent e16) {
        o.g(e16, "e");
        return true;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        return this.isEnableFling;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/widget/cropview/TouchEventLayout", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        o.g(e16, "e");
        a.h(this, "com/tencent/mm/ui/widget/cropview/TouchEventLayout", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    public boolean onScale(ScaleGestureDetector detector) {
        o.g(detector, "detector");
        return this.isEnableScale;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        o.g(detector, "detector");
        return this.isEnableScale;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
        o.g(detector, "detector");
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        o.g(e16, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        o.g(e16, "e");
        return true;
    }

    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/widget/cropview/TouchEventLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        a.i(true, this, "com/tencent/mm/ui/widget/cropview/TouchEventLayout", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    public boolean onTouch(View v16, MotionEvent event) {
        o.g(v16, "v");
        o.g(event, "event");
        if (!this.isEnableTouch) {
            return false;
        }
        if (this.isEnableScale) {
            getScaleDetector().onTouchEvent(event);
        }
        GestureDetector touchDetector = getTouchDetector();
        ArrayList arrayList = new ArrayList();
        arrayList.add(event);
        Collections.reverse(arrayList);
        a.d(touchDetector, arrayList.toArray(), "com/tencent/mm/ui/widget/cropview/TouchEventLayout", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        a.g(touchDetector, touchDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/ui/widget/cropview/TouchEventLayout", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (event.getAction() == 3 || event.getAction() == 1) {
            c(event);
        }
        return true;
    }

    public void setEnableFling(boolean z16) {
        this.isEnableFling = z16;
    }

    public void setEnableOverScroll(boolean z16) {
        this.isEnableOverScroll = z16;
    }

    public void setEnableScale(boolean z16) {
        this.isEnableScale = z16;
    }

    public void setEnableScroll(boolean z16) {
        this.isEnableScroll = z16;
    }

    public void setEnableTouch(boolean z16) {
        this.isEnableTouch = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchEventLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.isEnableTouch = true;
        this.isEnableScale = true;
        this.isEnableFling = true;
        this.isEnableOverScroll = true;
        this.isEnableScroll = true;
        this.scaleDetector = h.a(new j0(this));
        this.touchDetector = h.a(new k0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchEventLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.isEnableTouch = true;
        this.isEnableScale = true;
        this.isEnableFling = true;
        this.isEnableOverScroll = true;
        this.isEnableScroll = true;
        this.scaleDetector = h.a(new j0(this));
        this.touchDetector = h.a(new k0(this));
    }
}
