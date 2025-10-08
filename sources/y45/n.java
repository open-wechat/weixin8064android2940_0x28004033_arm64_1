package y45;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.view.View;

/* loaded from: classes3.dex */
public class n extends ImageSpan implements ww4.a {

    /* renamed from: d, reason: collision with root package name */
    public int f429887d;

    public n(Drawable drawable, int i16) {
        super(drawable, i16);
        this.f429887d = 0;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        Drawable drawable = getDrawable();
        canvas.save();
        int i27 = paint.getFontMetricsInt().descent;
        canvas.translate(f16 + this.f429887d, ((i19 + i27) - ((i27 - r3.ascent) / 2)) - ((drawable.getBounds().bottom - drawable.getBounds().top) / 2));
        int alpha = paint.getAlpha();
        int alpha2 = drawable.getAlpha();
        if (alpha == 0 && alpha2 != alpha) {
            drawable.setAlpha(alpha);
        }
        drawable.draw(canvas);
        drawable.setAlpha(alpha2);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i18 = fontMetricsInt2.descent;
            int i19 = fontMetricsInt2.ascent;
            int i26 = i19 + ((i18 - i19) / 2);
            int i27 = (bounds.bottom - bounds.top) / 2;
            int i28 = i26 - i27;
            fontMetricsInt.ascent = i28;
            fontMetricsInt.top = i28;
            int i29 = i26 + i27;
            fontMetricsInt.bottom = i29;
            fontMetricsInt.descent = i29;
        }
        return bounds.right + this.f429887d;
    }

    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FixImageSpan", "onClick view:%d", Integer.valueOf(view.hashCode()));
    }
}
