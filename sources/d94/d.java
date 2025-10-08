package d94;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public final class d extends FrameLayout {

    /* renamed from: d */
    public final ViewGroup f209263d;

    /* renamed from: e */
    public final di5.a f209264e;

    /* renamed from: f */
    public final di5.p f209265f;

    /* renamed from: g */
    public View f209266g;

    /* renamed from: h */
    public androidx.customview.widget.l f209267h;

    /* renamed from: i */
    public float f209268i;

    /* renamed from: m */
    public int f209269m;

    /* renamed from: n */
    public boolean f209270n;

    /* renamed from: o */
    public di5.a f209271o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, ViewGroup mDecorView, di5.a dragEnableBlock, di5.p pVar) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(mDecorView, "mDecorView");
        kotlin.jvm.internal.o.g(dragEnableBlock, "dragEnableBlock");
        this.f209263d = mDecorView;
        this.f209264e = dragEnableBlock;
        this.f209265f = pVar;
        this.f209267h = new androidx.customview.widget.l(getContext(), this, new b(this));
    }

    @Override // android.view.View
    public void computeScroll() {
        androidx.customview.widget.l lVar = this.f209267h;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("mViewDragHelper");
            throw null;
        }
        if (lVar.h(true)) {
            invalidate();
        }
    }

    public final di5.a getOnDragToClose() {
        return this.f209271o;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (!((Boolean) this.f209264e.invoke()).booleanValue()) {
            return false;
        }
        androidx.customview.widget.l lVar = this.f209267h;
        if (lVar != null) {
            return lVar.t(event);
        }
        kotlin.jvm.internal.o.o("mViewDragHelper");
        throw null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        androidx.customview.widget.l lVar = this.f209267h;
        if (lVar != null) {
            lVar.m(event);
            return true;
        }
        kotlin.jvm.internal.o.o("mViewDragHelper");
        throw null;
    }

    public final void setOnDragToClose(di5.a aVar) {
        this.f209271o = aVar;
    }
}
