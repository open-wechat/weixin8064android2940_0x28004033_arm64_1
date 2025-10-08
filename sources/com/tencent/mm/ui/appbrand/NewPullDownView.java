package com.tencent.mm.ui.appbrand;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class NewPullDownView extends View {

    /* renamed from: d, reason: collision with root package name */
    public float f185591d;

    /* renamed from: e, reason: collision with root package name */
    public float f185592e;

    /* renamed from: f, reason: collision with root package name */
    public float f185593f;

    /* renamed from: g, reason: collision with root package name */
    public Paint f185594g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f185595h;

    public NewPullDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185591d = 0.0f;
        this.f185592e = getResources().getDisplayMetrics().density * 20.0f;
        this.f185593f = (getResources().getDisplayMetrics().density * 14.0f) - (getResources().getDisplayMetrics().density * 4.0f);
        Paint paint = new Paint(1);
        this.f185594g = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f185594g.setColor(-4408132);
        Paint paint2 = new Paint(1);
        this.f185595h = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f185595h.setColor(0);
        this.f185595h.setStrokeWidth(getResources().getDisplayMetrics().density * 4.0f);
        this.f185595h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth() / 2;
        float measuredHeight = getMeasuredHeight() / 2;
        canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        canvas.drawCircle(measuredWidth, measuredHeight, (this.f185591d * this.f185592e) / 2.0f, this.f185594g);
        float f16 = this.f185591d;
        if (f16 >= 0.4f) {
            canvas.drawCircle(measuredWidth, measuredHeight, (((f16 - 0.4f) / 0.6f) * this.f185593f) / 2.0f, this.f185595h);
        }
        canvas.restore();
    }

    public void setVerticalScrollPercent(float f16) {
        m2.j("MicroMsg.PullDownView", "[setVerticalScrollPercent] percent:%s", Float.valueOf(f16));
        this.f185591d = Math.max(0.0f, Math.min(f16, 1.0f));
        postInvalidate();
    }
}
