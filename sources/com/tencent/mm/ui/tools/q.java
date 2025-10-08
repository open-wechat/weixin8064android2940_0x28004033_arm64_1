package com.tencent.mm.ui.tools;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class q extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f197345a;

    /* renamed from: b, reason: collision with root package name */
    public final String f197346b;

    /* renamed from: c, reason: collision with root package name */
    public final int f197347c;

    /* renamed from: d, reason: collision with root package name */
    public RectF f197348d;

    public q(ActionBarSearchView actionBarSearchView, EditText editText, String str) {
        int iD = com.tencent.mm.sdk.platformtools.j.d(com.tencent.mm.sdk.platformtools.a3.f181960a, 2.0f);
        this.f197347c = iD;
        Paint paint = new Paint(editText.getPaint());
        this.f197345a = paint;
        this.f197346b = str;
        paint.setColor(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.f35572fp));
        float fMeasureText = paint.measureText(str);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f16 = iD * 2;
        setBounds(0, 0, (int) (fMeasureText + f16 + f16 + 2.0f), (int) Math.ceil(fontMetrics.bottom - fontMetrics.top));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f197345a;
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        Rect bounds = getBounds();
        int i16 = bounds.right;
        int i17 = bounds.left;
        RectF rectF = this.f197348d;
        float f16 = rectF.right;
        float f17 = rectF.left;
        int i18 = (bounds.bottom - bounds.top) - fontMetricsInt.bottom;
        int i19 = fontMetricsInt.top;
        canvas.drawText(this.f197346b, i17 + 2, (r4 + ((i18 + i19) / 2)) - i19, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i16, int i17, int i18, int i19) {
        super.setBounds(i16, i17, i18, i19);
        Paint.FontMetrics fontMetrics = this.f197345a.getFontMetrics();
        int i26 = this.f197347c;
        this.f197348d = new RectF(i16 + i26, i17 + (fontMetrics.ascent - fontMetrics.top), i18 - i26, i19);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
