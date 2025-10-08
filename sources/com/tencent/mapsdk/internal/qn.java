package com.tencent.mapsdk.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* loaded from: classes10.dex */
public final class qn extends Drawable {

    /* renamed from: c, reason: collision with root package name */
    private static final int f32444c = -2829100;

    /* renamed from: d, reason: collision with root package name */
    private static final int f32445d = -10066330;

    /* renamed from: e, reason: collision with root package name */
    private static final int f32446e = 16777215;

    /* renamed from: a, reason: collision with root package name */
    boolean f32447a = false;

    /* renamed from: b, reason: collision with root package name */
    boolean f32448b;

    /* renamed from: f, reason: collision with root package name */
    private Paint f32449f;

    public qn() {
        Paint paint = new Paint();
        this.f32449f = paint;
        paint.setAntiAlias(true);
        this.f32449f.setStrokeJoin(Paint.Join.BEVEL);
    }

    private void b(boolean z16) {
        this.f32448b = z16;
    }

    public final void a(float f16) {
        this.f32449f.setStrokeWidth(f16);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f32447a) {
            this.f32449f.setColor(this.f32448b ? f32445d : f32444c);
        } else {
            this.f32449f.setColor(f32446e);
        }
        canvas.drawLines(new float[]{0.0f, getBounds().height(), getBounds().width() / 2.0f, 0.0f, getBounds().width() / 2.0f, 0.0f, getBounds().width(), getBounds().height()}, this.f32449f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return getBounds().width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i16) {
        this.f32449f.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f32449f.setColorFilter(colorFilter);
    }

    private void a(boolean z16) {
        this.f32447a = z16;
    }
}
