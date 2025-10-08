package com.tencent.mm.plugin.finder.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class i7 extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f124338a;

    public i7(int i16, float f16, float f17, int i17, float f18) {
        Paint paint = new Paint(1);
        this.f124338a = paint;
        paint.setColor(i16);
        paint.setStyle(Paint.Style.FILL);
        paint.setShadowLayer(f18, f16, f17, i17);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        float fHeight = getBounds().height();
        float f16 = getBounds().left;
        float f17 = getBounds().top;
        float f18 = getBounds().right;
        float f19 = getBounds().bottom;
        float f26 = fHeight / 2.0f;
        float f27 = f16 + f26;
        Path path = new Path();
        path.moveTo(f27, f17);
        path.arcTo(f16, f17, f16 + (2 * f26), f19, 90.0f, 180.0f, false);
        path.lineTo(f18, f17);
        path.lineTo(f18, f19);
        path.lineTo(f27, f19);
        path.close();
        canvas.drawPath(path, this.f124338a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f124338a.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f124338a.setColorFilter(colorFilter);
    }
}
