package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.HorizontalScrollView;
import r75.a0;

/* loaded from: classes3.dex */
public class MMSmoothHorizontalScrollView extends HorizontalScrollView implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public View f185976d;

    /* renamed from: e, reason: collision with root package name */
    public float f185977e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f185978f;

    /* renamed from: g, reason: collision with root package name */
    public TranslateAnimation f185979g;

    /* renamed from: h, reason: collision with root package name */
    public final Interpolator f185980h;

    public MMSmoothHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185978f = new Rect();
        this.f185980h = new DecelerateInterpolator();
        setFadingEdgeLength(a());
    }

    public int a() {
        return 0;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        if (getChildCount() > 0) {
            this.f185976d = getChildAt(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // android.widget.HorizontalScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MMSmoothHorizontalScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
