package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

/* loaded from: classes3.dex */
public class CustomerScrollView extends ScrollView {

    /* renamed from: d, reason: collision with root package name */
    public float f200709d;

    /* renamed from: e, reason: collision with root package name */
    public float f200710e;

    /* renamed from: f, reason: collision with root package name */
    public float f200711f;

    /* renamed from: g, reason: collision with root package name */
    public float f200712g;

    public CustomerScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f200710e = 0.0f;
            this.f200709d = 0.0f;
            this.f200711f = motionEvent.getX();
            this.f200712g = motionEvent.getY();
        } else if (action == 2) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            this.f200709d += Math.abs(x16 - this.f200711f);
            float fAbs = this.f200710e + Math.abs(y16 - this.f200712g);
            this.f200710e = fAbs;
            this.f200711f = x16;
            this.f200712g = y16;
            if (this.f200709d > fAbs) {
                return false;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public CustomerScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
