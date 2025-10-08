package pe1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* loaded from: classes9.dex */
public final class c extends ReplacementSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f326742d;

    /* renamed from: e, reason: collision with root package name */
    public final float f326743e;

    /* renamed from: f, reason: collision with root package name */
    public final int f326744f;

    /* renamed from: g, reason: collision with root package name */
    public final int f326745g;

    /* renamed from: h, reason: collision with root package name */
    public final int f326746h;

    /* renamed from: i, reason: collision with root package name */
    public final int f326747i;

    /* renamed from: m, reason: collision with root package name */
    public final int f326748m;

    public c(String str, int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f326743e = i18;
        this.f326742d = str;
        this.f326744f = i19;
        this.f326745g = i26;
        this.f326746h = i27;
        this.f326747i = i16;
        this.f326748m = i17;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        paint.setTextSize(this.f326743e);
        paint.setAntiAlias(true);
        RectF rectF = new RectF();
        rectF.left = ((int) f16) + this.f326747i;
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i27 = (((i26 - i18) - fontMetricsInt.descent) + fontMetricsInt.top) / 2;
        int i28 = this.f326746h;
        int iMax = Math.max(0, i27 - i28);
        rectF.top = i18 + iMax;
        rectF.bottom = i26 - iMax;
        float f17 = rectF.left;
        String str = this.f326742d;
        rectF.right = f17 + ((int) paint.measureText(str)) + (i28 * 2);
        paint.setColor(this.f326745g);
        canvas.drawRoundRect(rectF, i28, i28, paint);
        paint.setColor(this.f326744f);
        canvas.drawText(str, rectF.left + i28, (rectF.top + i28) - fontMetricsInt.top, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        if (paint == null) {
            paint = new Paint();
        }
        paint.setTextSize(this.f326743e);
        return ((int) paint.measureText(this.f326742d)) + this.f326747i + this.f326748m + (this.f326746h * 2);
    }
}
