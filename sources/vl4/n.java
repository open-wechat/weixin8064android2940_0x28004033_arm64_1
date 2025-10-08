package vl4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;

/* loaded from: classes13.dex */
public class n implements LeadingMarginSpan, h, g {

    /* renamed from: h, reason: collision with root package name */
    public static float f384380h;

    /* renamed from: d, reason: collision with root package name */
    public final int f384381d;

    /* renamed from: e, reason: collision with root package name */
    public final int f384382e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f384383f;

    /* renamed from: g, reason: collision with root package name */
    public float f384384g;

    public n(int i16, int i17, boolean z16, boolean z17, boolean z18) {
        this.f384381d = i16;
        this.f384382e = i17;
        this.f384383f = z16 && z18 && !z17;
    }

    @Override // vl4.g
    public g a() {
        return new n(this.f384381d, this.f384382e, this.f384383f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i16, int i17, int i18, int i19, int i26, CharSequence charSequence, int i27, int i28, boolean z16, Layout layout) {
        Spanned spanned = (Spanned) charSequence;
        if (this.f384383f || spanned.getSpanStart(this) != i27) {
            return;
        }
        Paint.Style style = paint.getStyle();
        float textSize = paint.getTextSize();
        paint.setStyle(Paint.Style.FILL);
        StringBuilder sb6 = new StringBuilder();
        int i29 = this.f384381d;
        sb6.append(i29);
        sb6.append(".");
        this.f384384g = paint.measureText(sb6.toString());
        canvas.drawText(i29 + ".", i16, i19, paint);
        paint.setStyle(style);
        paint.setTextSize(textSize);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z16) {
        float f16 = this.f384384g;
        float f17 = f16 + 2.0f;
        float f18 = f384380h;
        if (f17 > f18) {
            f18 = f16 + 2.0f;
        }
        float fMax = Math.max(Math.round(f18), this.f384382e);
        f384380h = fMax;
        if (this.f384383f) {
            return 0;
        }
        return (int) fMax;
    }

    @Override // vl4.h
    public Object getValue() {
        return Boolean.TRUE;
    }

    public n(int i16, int i17, boolean z16) {
        this.f384381d = i16;
        this.f384382e = i17;
        this.f384383f = z16;
    }
}
