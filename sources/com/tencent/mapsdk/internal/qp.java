package com.tencent.mapsdk.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* loaded from: classes10.dex */
public final class qp extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private static final int f32451a = -12028419;

    /* renamed from: b, reason: collision with root package name */
    private Paint f32452b;

    public qp() {
        Paint paint = new Paint();
        this.f32452b = paint;
        paint.setAntiAlias(true);
        if (tf.f33002c.equals("wechat")) {
            this.f32452b.setColor(-16531104);
        } else {
            this.f32452b.setColor(f32451a);
        }
    }

    private void a(int i16) {
        this.f32452b.setColor(i16);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawCircle(getBounds().width() / 2.0f, getBounds().height() / 2.0f, getBounds().width() / 2.0f, this.f32452b);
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
        this.f32452b.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f32452b.setColorFilter(colorFilter);
    }
}
