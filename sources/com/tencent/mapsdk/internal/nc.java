package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class nc extends TextView {

    /* renamed from: a, reason: collision with root package name */
    private int f31927a;

    /* renamed from: b, reason: collision with root package name */
    private float f31928b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f31929c;

    public nc(Context context) {
        super(context);
        setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        getPaint().setFakeBoldText(true);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f31929c) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f31928b <= 0.0f) {
            super.onDraw(canvas);
            return;
        }
        this.f31929c = true;
        int currentTextColor = getCurrentTextColor();
        TextPaint paint = getPaint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f31928b);
        setTextColor(this.f31927a);
        super.onDraw(canvas);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(0.0f);
        setTextColor(currentTextColor);
        super.onDraw(canvas);
        setTextColor(currentTextColor);
        this.f31929c = false;
    }

    public final void setStrokeColor(int i16) {
        this.f31927a = i16;
    }

    public final void setStrokeWidth(float f16) {
        this.f31928b = f16;
    }
}
