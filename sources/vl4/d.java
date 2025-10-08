package vl4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;

/* loaded from: classes13.dex */
public class d implements LeadingMarginSpan, h, g {

    /* renamed from: f, reason: collision with root package name */
    public static Path f384368f;

    /* renamed from: d, reason: collision with root package name */
    public final int f384369d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f384370e;

    public d(int i16, boolean z16, boolean z17, boolean z18) {
        this.f384369d = i16;
        this.f384370e = z16 && z18 && !z17;
        if (f384368f == null) {
            f384368f = new Path();
        }
    }

    @Override // vl4.g
    public g a() {
        return new d(this.f384369d, this.f384370e);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i16, int i17, int i18, int i19, int i26, CharSequence charSequence, int i27, int i28, boolean z16, Layout layout) {
        Spanned spanned = (Spanned) charSequence;
        if (this.f384370e || spanned.getSpanStart(this) != i27) {
            return;
        }
        Paint.Style style = paint.getStyle();
        paint.setStyle(Paint.Style.FILL);
        f384368f.reset();
        f384368f.addCircle(0.0f, 0.0f, 6, Path.Direction.CW);
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i29 = (((fontMetricsInt.descent + i19) + i19) + fontMetricsInt.ascent) / 2;
        canvas.save();
        canvas.translate(i16 + (i17 * 6), i29);
        canvas.drawPath(f384368f, paint);
        canvas.restore();
        paint.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z16) {
        if (this.f384370e) {
            return 0;
        }
        return this.f384369d;
    }

    @Override // vl4.h
    public Object getValue() {
        return Boolean.TRUE;
    }

    public d(int i16, boolean z16) {
        this.f384369d = i16;
        this.f384370e = z16;
    }
}
