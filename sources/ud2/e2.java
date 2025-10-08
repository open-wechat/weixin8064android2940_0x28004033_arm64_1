package ud2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* loaded from: classes2.dex */
public final class e2 extends ImageSpan {

    /* renamed from: d, reason: collision with root package name */
    public final int f372225d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(Drawable drawable, int i16) {
        super(drawable);
        kotlin.jvm.internal.o.g(drawable, "drawable");
        this.f372225d = i16;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(paint, "paint");
        super.draw(canvas, text, i16, i17, f16 + this.f372225d, i18, i19, i26, paint);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        kotlin.jvm.internal.o.g(paint, "paint");
        return getDrawable().getBounds().width() + this.f372225d;
    }
}
