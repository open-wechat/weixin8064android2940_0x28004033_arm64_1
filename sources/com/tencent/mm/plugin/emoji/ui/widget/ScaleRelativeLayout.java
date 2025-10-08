package com.tencent.mm.plugin.emoji.ui.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import qu1.a0;

/* loaded from: classes8.dex */
public class ScaleRelativeLayout extends RelativeLayout {

    /* renamed from: d */
    public final float f93010d;

    /* renamed from: e */
    public final float f93011e;

    /* renamed from: f */
    public float f93012f;

    /* renamed from: g */
    public float f93013g;

    /* renamed from: h */
    public float f93014h;

    /* renamed from: i */
    public float f93015i;

    /* renamed from: m */
    public final float f93016m;

    /* renamed from: n */
    public final float f93017n;

    /* renamed from: o */
    public View f93018o;

    /* renamed from: p */
    public boolean f93019p;

    /* renamed from: q */
    public ValueAnimator f93020q;

    /* renamed from: r */
    public boolean f93021r;

    public ScaleRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0096  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.widget.ScaleRelativeLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setScaleActionStatusCallback(a0 a0Var) {
    }

    public void setScaleChild(View view) {
        this.f93018o = view;
    }

    public ScaleRelativeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f93010d = 3.0f;
        this.f93011e = 0.5f;
        this.f93012f = 1.0f;
        this.f93013g = 1.0f;
        this.f93014h = 0.0f;
        this.f93015i = 0.0f;
        this.f93016m = 6.0f;
        this.f93017n = 0.3f;
        this.f93019p = false;
        this.f93021r = false;
    }
}
