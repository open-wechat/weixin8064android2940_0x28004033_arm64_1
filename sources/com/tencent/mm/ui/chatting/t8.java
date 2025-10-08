package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes7.dex */
public final class t8 extends FrameLayout {

    /* renamed from: d */
    public final di5.l f190201d;

    /* renamed from: e */
    public ViewGroup f190202e;

    /* renamed from: f */
    public View f190203f;

    /* renamed from: g */
    public Activity f190204g;

    /* renamed from: h */
    public androidx.customview.widget.l f190205h;

    /* renamed from: i */
    public float f190206i;

    /* renamed from: m */
    public int f190207m;

    /* renamed from: n */
    public boolean f190208n;

    /* renamed from: o */
    public r8 f190209o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(Activity context, di5.l dragEnableBlock) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dragEnableBlock, "dragEnableBlock");
        this.f190201d = dragEnableBlock;
        this.f190204g = context;
        this.f190205h = new androidx.customview.widget.l(getContext(), this, new s8(this));
    }

    public final void a(int i16) {
        Activity activity = this.f190204g;
        if (activity == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        this.f190202e = viewGroup;
        this.f190203f = viewGroup.getChildAt(0);
        ViewGroup viewGroup2 = this.f190202e;
        kotlin.jvm.internal.o.d(viewGroup2);
        viewGroup2.removeView(this.f190203f);
        addView(this.f190203f);
        ViewGroup viewGroup3 = this.f190202e;
        kotlin.jvm.internal.o.d(viewGroup3);
        viewGroup3.addView(this);
        yi1.e.f437041a.g(this.f190203f, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12), true, false);
        this.f190207m = i16;
        this.f190206i = i16 * 0.3f;
    }

    @Override // android.view.View
    public void computeScroll() {
        androidx.customview.widget.l lVar = this.f190205h;
        boolean z16 = false;
        if (lVar != null && lVar.h(true)) {
            z16 = true;
        }
        if (z16) {
            invalidate();
        }
    }

    public final r8 getDialogActivityPullDownCallback() {
        return this.f190209o;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        androidx.customview.widget.l lVar;
        kotlin.jvm.internal.o.g(event, "event");
        if (!((Boolean) this.f190201d.invoke(event)).booleanValue() || (lVar = this.f190205h) == null) {
            return false;
        }
        return lVar.t(event);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        androidx.customview.widget.l lVar = this.f190205h;
        if (lVar == null) {
            return true;
        }
        lVar.m(event);
        return true;
    }

    public final void setDialogActivityPullDownCallback(r8 r8Var) {
        this.f190209o = r8Var;
    }
}
