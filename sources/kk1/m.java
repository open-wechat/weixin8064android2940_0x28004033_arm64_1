package kk1;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class m extends FrameLayout {

    /* renamed from: d */
    public final ViewGroup f290843d;

    /* renamed from: e */
    public final di5.a f290844e;

    /* renamed from: f */
    public final p f290845f;

    /* renamed from: g */
    public View f290846g;

    /* renamed from: h */
    public androidx.customview.widget.l f290847h;

    /* renamed from: i */
    public float f290848i;

    /* renamed from: m */
    public int f290849m;

    /* renamed from: n */
    public boolean f290850n;

    /* renamed from: o */
    public di5.a f290851o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, ViewGroup mDecorView, di5.a dragEnableBlock, p pVar) {
        super(context);
        o.g(context, "context");
        o.g(mDecorView, "mDecorView");
        o.g(dragEnableBlock, "dragEnableBlock");
        this.f290843d = mDecorView;
        this.f290844e = dragEnableBlock;
        this.f290845f = pVar;
        this.f290847h = new androidx.customview.widget.l(getContext(), this, new l(this));
    }

    @Override // android.view.View
    public void computeScroll() {
        androidx.customview.widget.l lVar = this.f290847h;
        if (lVar == null) {
            o.o("mViewDragHelper");
            throw null;
        }
        if (lVar.h(true)) {
            invalidate();
        }
    }

    public final di5.a getOnDragToClose() {
        return this.f290851o;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        o.g(event, "event");
        if (!((Boolean) this.f290844e.invoke()).booleanValue()) {
            return false;
        }
        androidx.customview.widget.l lVar = this.f290847h;
        if (lVar != null) {
            return lVar.t(event);
        }
        o.o("mViewDragHelper");
        throw null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        androidx.customview.widget.l lVar = this.f290847h;
        if (lVar != null) {
            lVar.m(event);
            return true;
        }
        o.o("mViewDragHelper");
        throw null;
    }

    public final void setOnDragToClose(di5.a aVar) {
        this.f290851o = aVar;
    }
}
