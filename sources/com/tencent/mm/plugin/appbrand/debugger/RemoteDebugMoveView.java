package com.tencent.mm.plugin.appbrand.debugger;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public class RemoteDebugMoveView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f73162d;

    /* renamed from: e, reason: collision with root package name */
    public int f73163e;

    /* renamed from: f, reason: collision with root package name */
    public float f73164f;

    /* renamed from: g, reason: collision with root package name */
    public float f73165g;

    /* renamed from: h, reason: collision with root package name */
    public float f73166h;

    /* renamed from: i, reason: collision with root package name */
    public float f73167i;

    public RemoteDebugMoveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getViewTreeObserver().addOnGlobalLayoutListener(new l1(this));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f73164f = motionEvent.getRawX();
            this.f73165g = motionEvent.getRawY();
            return true;
        }
        if (action != 2) {
            return true;
        }
        this.f73166h = motionEvent.getRawX();
        this.f73167i = motionEvent.getRawY();
        float x16 = getX() + (this.f73166h - this.f73164f);
        if (0.0f < x16 && x16 < this.f73162d - getWidth()) {
            setX(x16);
        }
        float f16 = this.f73167i - this.f73165g;
        float height = this.f73163e - getHeight();
        float y16 = getY() + f16;
        if (0.0f < y16 && y16 < height) {
            setY(y16);
        } else if ((y16 <= 0.0f && f16 > 0.0f) || (y16 >= height && f16 < 0.0f)) {
            setY(y16);
        }
        this.f73164f = this.f73166h;
        this.f73165g = this.f73167i;
        return true;
    }

    public RemoteDebugMoveView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
