package com.tencent.mm.ui.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public class xb extends Drawable {

    /* renamed from: h, reason: collision with root package name */
    public static int f197513h;

    /* renamed from: a, reason: collision with root package name */
    public final Paint f197514a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f197515b;

    /* renamed from: c, reason: collision with root package name */
    public String f197516c;

    /* renamed from: d, reason: collision with root package name */
    public final float f197517d;

    /* renamed from: e, reason: collision with root package name */
    public final float f197518e;

    /* renamed from: f, reason: collision with root package name */
    public float f197519f;

    /* renamed from: g, reason: collision with root package name */
    public RectF f197520g;

    public xb(Context context, String str, Paint paint) {
        Paint paint2 = new Paint(1);
        this.f197514a = paint2;
        paint2.setColor(-7829368);
        this.f197515b = paint;
        int iD = com.tencent.mm.sdk.platformtools.j.d(context, 2.0f);
        f197513h = iD;
        float f16 = iD;
        this.f197517d = f16;
        this.f197518e = f16;
        this.f197516c = str;
        this.f197519f = paint.measureText(str);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float fCeil = (float) Math.ceil(fontMetrics.bottom - fontMetrics.top);
        float f17 = this.f197519f;
        float f18 = f197513h * 2;
        setBounds(0, 0, (int) (f17 + f18 + f18), (int) fCeil);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextDrawable", "setText(%s).", str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawRoundRect(this.f197520g, this.f197517d, this.f197518e, this.f197514a);
        Rect bounds = getBounds();
        float f16 = bounds.right - bounds.left;
        RectF rectF = this.f197520g;
        int i16 = (int) (((f16 - (rectF.right - rectF.left)) + (f197513h * 2)) / 2.0f);
        Paint paint = this.f197515b;
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i17 = (bounds.bottom - bounds.top) - fontMetricsInt.bottom;
        int i18 = fontMetricsInt.top;
        canvas.drawText(this.f197516c, i16, (r4 + ((i17 + i18) / 2)) - i18, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f197514a.getAlpha() < 255 ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        Paint paint = this.f197514a;
        if (i16 != paint.getAlpha()) {
            paint.setAlpha(i16);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i16, int i17, int i18, int i19) {
        super.setBounds(i16, i17, i18, i19);
        Paint.FontMetrics fontMetrics = this.f197515b.getFontMetrics();
        int i26 = f197513h;
        this.f197520g = new RectF(i16 + i26, i17 + (fontMetrics.ascent - fontMetrics.top), i18 - i26, i19);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f197514a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
