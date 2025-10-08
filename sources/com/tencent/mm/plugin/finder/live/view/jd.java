package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class jd extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final ld2.n2 f110056a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f110057b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f110058c;

    public jd(ld2.n2 gradientOrientation, int[] colorArray) {
        kotlin.jvm.internal.o.g(gradientOrientation, "gradientOrientation");
        kotlin.jvm.internal.o.g(colorArray, "colorArray");
        this.f110056a = gradientOrientation;
        this.f110057b = colorArray;
        this.f110058c = new Paint();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f16;
        float f17;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        int iOrdinal = this.f110056a.ordinal();
        if (iOrdinal != 0) {
            f17 = 0.0f;
            if (iOrdinal == 1) {
                f16 = iWidth;
            } else if (iOrdinal != 2) {
                f16 = 0.0f;
            } else {
                f16 = 0.0f;
                f17 = iHeight;
            }
        } else {
            f16 = iWidth;
            f17 = iHeight;
        }
        Paint paint = this.f110058c;
        paint.setShader(new LinearGradient(0.0f, 0.0f, f16, f17, this.f110057b, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawRect(new Rect(0, 0, getBounds().width(), getBounds().height()), paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
