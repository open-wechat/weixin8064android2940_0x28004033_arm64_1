package com.tencent.mm.plugin.finder.widget.record;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import android.widget.TextView;
import f12.q2;
import kp2.a;

/* loaded from: classes12.dex */
public class MarqueeTextView extends TextView {

    /* renamed from: d */
    public Scroller f128772d;

    /* renamed from: e */
    public int f128773e;

    /* renamed from: f */
    public int f128774f;

    /* renamed from: g */
    public boolean f128775g;

    /* renamed from: h */
    public boolean f128776h;

    /* renamed from: i */
    public int f128777i;

    /* renamed from: m */
    public int f128778m;

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.f128772d;
        if (scroller == null || !scroller.isFinished() || this.f128775g) {
            return;
        }
        if (this.f128777i == 101) {
            Scroller scroller2 = this.f128772d;
            if (scroller2 == null) {
                return;
            }
            this.f128774f = 0;
            this.f128775g = true;
            this.f128776h = true;
            scroller2.startScroll(0, 0, 0, 0, 0);
            invalidate();
            return;
        }
        this.f128775g = true;
        this.f128774f = getWidth() * (-1);
        this.f128776h = false;
        if (this.f128775g) {
            setHorizontallyScrolling(true);
            if (this.f128772d == null) {
                Scroller scroller3 = new Scroller(getContext(), new LinearInterpolator());
                this.f128772d = scroller3;
                setScroller(scroller3);
            }
            TextPaint paint = getPaint();
            Rect rect = new Rect();
            String string = getText().toString();
            paint.getTextBounds(string, 0, string.length(), rect);
            int iWidth = rect.width();
            int i16 = iWidth - this.f128774f;
            int iIntValue = Double.valueOf(((this.f128773e * i16) * 1.0d) / iWidth).intValue();
            if (this.f128776h) {
                new Handler(Looper.getMainLooper()).postDelayed(new a(this, i16, iIntValue), this.f128778m);
                return;
            }
            this.f128772d.startScroll(this.f128774f, 0, i16, 0, iIntValue);
            invalidate();
            this.f128775g = false;
        }
    }

    public int getRndDuration() {
        return this.f128773e;
    }

    public int getScrollFirstDelay() {
        return this.f128778m;
    }

    public int getScrollMode() {
        return this.f128777i;
    }

    public void setRndDuration(int i16) {
        this.f128773e = i16;
    }

    public void setScrollFirstDelay(int i16) {
        this.f128778m = i16;
    }

    public void setScrollMode(int i16) {
        this.f128777i = i16;
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f128774f = 0;
        this.f128775g = true;
        this.f128776h = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q2.f225571i);
        this.f128773e = typedArrayObtainStyledAttributes.getInt(1, 10000);
        this.f128777i = typedArrayObtainStyledAttributes.getInt(2, 100);
        this.f128778m = typedArrayObtainStyledAttributes.getInt(0, 1000);
        typedArrayObtainStyledAttributes.recycle();
        setSingleLine();
        setEllipsize(null);
    }
}
