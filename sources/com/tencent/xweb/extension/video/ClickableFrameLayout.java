package com.tencent.xweb.extension.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class ClickableFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View.OnClickListener f204252d;

    public ClickableFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f204252d != null;
    }

    public void setGestureDetector(GestureDetector gestureDetector) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f204252d = onClickListener;
    }

    public ClickableFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
