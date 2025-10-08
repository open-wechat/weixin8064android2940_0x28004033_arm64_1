package com.tencent.mm.plugin.taskbar.api;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes3.dex */
public class GyroView extends View {

    /* renamed from: d, reason: collision with root package name */
    public float f162579d;

    /* renamed from: e, reason: collision with root package name */
    public float f162580e;

    /* renamed from: f, reason: collision with root package name */
    public float f162581f;

    /* renamed from: g, reason: collision with root package name */
    public float f162582g;

    /* renamed from: h, reason: collision with root package name */
    public float f162583h;

    /* renamed from: i, reason: collision with root package name */
    public float f162584i;

    /* renamed from: m, reason: collision with root package name */
    public float f162585m;

    /* renamed from: n, reason: collision with root package name */
    public Paint f162586n;

    public GyroView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f162579d = 0.0f;
        this.f162580e = 0.0f;
        this.f162582g = getResources().getDisplayMetrics().density * 40.0f;
        this.f162581f = getResources().getDisplayMetrics().density * 100.0f;
        this.f162583h = getResources().getDisplayMetrics().density * 20.0f;
        this.f162584i = getResources().getDisplayMetrics().density * 10.0f;
        this.f162585m = getResources().getDisplayMetrics().density * 6.0f;
        Paint paint = new Paint(1);
        this.f162586n = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f162586n.setColor(-9934744);
    }

    public void a(float f16, int i16) {
        float f17 = this.f162582g;
        this.f162580e = Math.max(0.0f, Math.min((f16 - f17) / (i16 - f17), 1.0f));
        this.f162579d = Math.max(0.0f, Math.min(f16 / this.f162582g, 1.0f));
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f16 = this.f162580e;
        if (f16 <= 0.0f) {
            canvas.drawCircle(measuredWidth, measuredHeight, (this.f162579d * this.f162584i) / 2.0f, this.f162586n);
            return;
        }
        float f17 = this.f162584i;
        canvas.drawCircle(measuredWidth, measuredHeight, (f17 / 2.0f) - ((f16 * (f17 - this.f162585m)) / 2.0f), this.f162586n);
        canvas.drawCircle(measuredWidth - (this.f162580e * this.f162583h), measuredHeight, this.f162585m / 2.0f, this.f162586n);
        canvas.drawCircle(measuredWidth + (this.f162580e * this.f162583h), measuredHeight, this.f162585m / 2.0f, this.f162586n);
    }

    public void setVerticalScroll(float f16) {
        float f17 = this.f162582g;
        this.f162580e = Math.max(0.0f, Math.min((f16 - f17) / (this.f162581f - f17), 1.0f));
        this.f162579d = Math.max(0.0f, Math.min(f16 / this.f162582g, 1.0f));
        postInvalidate();
    }
}
