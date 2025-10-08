package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* loaded from: classes12.dex */
public class a extends GradientDrawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f26227a;

    /* renamed from: b, reason: collision with root package name */
    public final RectF f26228b;

    /* renamed from: c, reason: collision with root package name */
    public int f26229c;

    public a() {
        Paint paint = new Paint(1);
        this.f26227a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f26228b = new RectF();
    }

    public void a(float f16, float f17, float f18, float f19) {
        RectF rectF = this.f26228b;
        if (f16 == rectF.left && f17 == rectF.top && f18 == rectF.right && f19 == rectF.bottom) {
            return;
        }
        rectF.set(f16, f17, f18, f19);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ((View) callback).setLayerType(2, null);
        } else {
            this.f26229c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }
        super.draw(canvas);
        canvas.drawRect(this.f26228b, this.f26227a);
        if (getCallback() instanceof View) {
            return;
        }
        canvas.restoreToCount(this.f26229c);
    }
}
