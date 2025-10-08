package xp1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;

/* loaded from: classes13.dex */
public class k implements LeadingMarginSpan, h, g {

    /* renamed from: h, reason: collision with root package name */
    public static float f425799h;

    /* renamed from: d, reason: collision with root package name */
    public final int f425800d;

    /* renamed from: e, reason: collision with root package name */
    public final int f425801e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f425802f;

    /* renamed from: g, reason: collision with root package name */
    public float f425803g;

    public k(int i16, int i17, boolean z16, boolean z17, boolean z18) {
        this.f425800d = i16;
        this.f425801e = i17;
        this.f425802f = z16 && z18 && !z17;
    }

    @Override // xp1.g
    public g a() {
        return new k(this.f425800d, this.f425801e, this.f425802f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i16, int i17, int i18, int i19, int i26, CharSequence charSequence, int i27, int i28, boolean z16, Layout layout) {
        Spanned spanned = (Spanned) charSequence;
        if (this.f425802f || spanned.getSpanStart(this) != i27) {
            return;
        }
        Paint.Style style = paint.getStyle();
        float textSize = paint.getTextSize();
        paint.setStyle(Paint.Style.FILL);
        StringBuilder sb6 = new StringBuilder();
        int i29 = this.f425800d;
        sb6.append(i29);
        sb6.append(".");
        this.f425803g = paint.measureText(sb6.toString());
        canvas.drawText(i29 + ".", i16, i19, paint);
        paint.setStyle(style);
        paint.setTextSize(textSize);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z16) {
        float f16 = this.f425803g;
        float f17 = f16 + 2.0f;
        float f18 = f425799h;
        if (f17 > f18) {
            f18 = f16 + 2.0f;
        }
        float fMax = Math.max(Math.round(f18), this.f425801e);
        f425799h = fMax;
        if (this.f425802f) {
            return 0;
        }
        return (int) fMax;
    }

    @Override // xp1.h
    public Object getValue() {
        return Boolean.TRUE;
    }

    public k(int i16, int i17, boolean z16) {
        this.f425800d = i16;
        this.f425801e = i17;
        this.f425802f = z16;
    }
}
