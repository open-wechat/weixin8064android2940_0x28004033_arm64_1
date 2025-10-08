package ud2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class v extends ImageSpan {

    /* renamed from: f */
    public static final u f372356f = new u(null);

    /* renamed from: d */
    public final w f372357d;

    /* renamed from: e */
    public final String f372358e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Drawable drawable, w config) {
        super(drawable);
        kotlin.jvm.internal.o.g(drawable, "drawable");
        kotlin.jvm.internal.o.g(config, "config");
        this.f372357d = config;
        this.f372358e = "FinderLiveRoundImageSpan";
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        w wVar = this.f372357d;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        try {
            int color = paint.getColor();
            float textSize = paint.getTextSize();
            paint.setTextSize(wVar.f372370g);
            paint.setColor(wVar.f372367d);
            float f17 = i18;
            float f18 = i26;
            float f19 = wVar.f372371h;
            int i27 = wVar.f372368e;
            if (i27 > 0) {
                float f26 = f18 - f17;
                float f27 = 2;
                float f28 = f26 / f27;
                float f29 = i27 / f27;
                f17 = f28 - f29;
                f18 = f28 + f29;
                int i28 = w.f372360i;
                if (f19 == w.f372363l) {
                    f19 = f29;
                }
            }
            CharSequence charSequence2 = wVar.f372364a;
            canvas.drawRoundRect(new RectF(f16, f17, paint.measureText(charSequence2, i16, i16 + charSequence2.length()) + wVar.f372365b + wVar.f372366c + f16, f18), f19, f19, paint);
            paint.setColor(wVar.f372369f);
            float fAbs = (Math.abs(paint.ascent() + paint.descent()) / 2) + ((i26 - i18) / 2) + 1;
            oj.o0(paint, 0.8f);
            CharSequence charSequence3 = wVar.f372364a;
            canvas.drawText(charSequence3, i16, i16 + charSequence3.length(), f16 + wVar.f372365b, fAbs, paint);
            oj.q0(paint);
            paint.setColor(color);
            paint.setTextSize(textSize);
        } catch (Exception e16) {
            ah0.z.a(np2.b.f313277b, "liveInvalidBadgeTag", false, null, null, false, false, null, 124, null);
            j42.c.a(e16, this.f372358e + ".draw(config:" + wVar + ",draw text:" + ((Object) charSequence) + ",start:" + i16 + ",end:" + i17 + ')');
        }
    }
}
