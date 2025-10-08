package com.tencent.mm.transvoice.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import s55.a;

/* loaded from: classes3.dex */
public class RingView extends View {

    /* renamed from: d, reason: collision with root package name */
    public Paint f184841d;

    /* renamed from: e, reason: collision with root package name */
    public int f184842e;

    /* renamed from: f, reason: collision with root package name */
    public float f184843f;

    /* renamed from: g, reason: collision with root package name */
    public float f184844g;

    /* renamed from: h, reason: collision with root package name */
    public float f184845h;

    /* renamed from: i, reason: collision with root package name */
    public int f184846i;

    public RingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        this.f184841d = new Paint();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352116r, i16, 0);
            this.f184842e = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.f35393an));
            this.f184843f = typedArrayObtainStyledAttributes.getFloat(1, 100.0f);
            this.f184845h = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
            this.f184844g = typedArrayObtainStyledAttributes.getFloat(2, -90.0f);
            this.f184846i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public float getProgress() {
        return this.f184845h;
    }

    public float getStartAngle() {
        return this.f184844g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        int i16 = (width - (this.f184846i / 2)) - 1;
        getResources().getColor(R.color.f35383ad);
        this.f184841d.setStrokeWidth(this.f184846i);
        this.f184841d.setColor(this.f184842e);
        this.f184841d.setAlpha(0);
        this.f184841d.setAntiAlias(true);
        this.f184841d.setStyle(Paint.Style.STROKE);
        float f16 = width;
        canvas.drawCircle(f16, f16, i16, this.f184841d);
        this.f184841d.setStrokeWidth(this.f184846i);
        this.f184841d.setStrokeCap(Paint.Cap.ROUND);
        this.f184841d.setColor(this.f184842e);
        float f17 = width - i16;
        float f18 = width + i16;
        canvas.drawArc(new RectF(f17, f17, f18, f18), this.f184844g, (this.f184845h * 360.0f) / this.f184843f, false, this.f184841d);
    }

    public void setProgress(float f16) {
        this.f184845h = Math.max(0.0f, f16);
        this.f184845h = Math.min(f16, this.f184843f);
        invalidate();
    }

    public void setProgressColor(int i16) {
        this.f184842e = i16;
        invalidate();
    }

    public void setStartAngle(float f16) {
        this.f184844g = f16;
        invalidate();
    }

    public RingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context, attributeSet, i16);
    }
}
