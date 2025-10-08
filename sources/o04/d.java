package o04;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import y45.n;

/* loaded from: classes3.dex */
public final class d extends n {

    /* renamed from: e, reason: collision with root package name */
    public boolean f315874e;

    /* renamed from: f, reason: collision with root package name */
    public RectF f315875f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Drawable drawable, int i16) {
        super(drawable, i16);
        o.g(drawable, "drawable");
    }

    @Override // y45.n, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        SnsMethodCalculate.markStartTimeMs("draw", "com.tencent.mm.plugin.sns.ui.view.VerticalAlignAlphaImageSpan");
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f17 = ((((i19 * 2) + fontMetrics.ascent) + fontMetrics.descent) / 2) - ((getDrawable().getBounds().bottom + getDrawable().getBounds().top) / 2);
        canvas.save();
        canvas.translate(f16, f17);
        getDrawable().draw(canvas);
        canvas.restore();
        this.f315875f = new RectF(f16, f17, getDrawable().getBounds().width() + f16, getDrawable().getBounds().height() + f17);
        SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.ui.view.VerticalAlignAlphaImageSpan");
    }
}
