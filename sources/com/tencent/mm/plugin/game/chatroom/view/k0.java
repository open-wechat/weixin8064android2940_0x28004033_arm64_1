package com.tencent.mm.plugin.game.chatroom.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.style.ImageSpan;

/* loaded from: classes3.dex */
public class k0 extends ImageSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f130785d;

    /* renamed from: e, reason: collision with root package name */
    public final int f130786e;

    /* renamed from: f, reason: collision with root package name */
    public final int f130787f;

    /* renamed from: g, reason: collision with root package name */
    public final int f130788g;

    /* renamed from: h, reason: collision with root package name */
    public final int f130789h;

    /* renamed from: i, reason: collision with root package name */
    public final int f130790i;

    /* renamed from: m, reason: collision with root package name */
    public final int f130791m;

    /* renamed from: n, reason: collision with root package name */
    public final int f130792n;

    /* renamed from: o, reason: collision with root package name */
    public final int f130793o;

    public k0(String str, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        Paint paint = new Paint();
        paint.setTextSize(i18);
        int iMeasureText = ((int) paint.measureText(str, 0, str.length())) + i26 + i27;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setBounds(0, 0, iMeasureText, 1);
        super(gradientDrawable, 1);
        this.f130785d = str;
        this.f130786e = i16;
        this.f130787f = i17;
        this.f130788g = i18;
        this.f130789h = i19;
        this.f130790i = i26;
        this.f130791m = i27;
        this.f130792n = i28;
        this.f130793o = i29;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        int i27 = this.f130790i;
        try {
            int color = paint.getColor();
            float textSize = paint.getTextSize();
            paint.setTextSize(this.f130788g);
            paint.setAntiAlias(true);
            paint.setColor(this.f130786e);
            RectF rectF = new RectF();
            rectF.left = f16;
            float f17 = i19;
            rectF.top = (paint.ascent() + f17) - this.f130792n;
            rectF.right = paint.measureText(this.f130785d, i16, i17) + f16 + i27 + this.f130791m;
            rectF.bottom = paint.descent() + f17 + this.f130793o;
            int i28 = this.f130789h;
            canvas.drawRoundRect(rectF, i28, i28, paint);
            paint.setColor(this.f130787f);
            canvas.drawText(this.f130785d, i16, i17, f16 + i27, f17, paint);
            paint.setColor(color);
            paint.setTextSize(textSize);
        } catch (Exception unused) {
        }
    }
}
