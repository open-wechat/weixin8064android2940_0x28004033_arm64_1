package ud2;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* loaded from: classes3.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public static Drawable a(u uVar, String spanStr, float f16, float f17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            int i17 = w.f372360i;
            f16 = w.f372361j;
        }
        if ((i16 & 4) != 0) {
            int i18 = w.f372360i;
            f17 = w.f372362k;
        }
        uVar.getClass();
        kotlin.jvm.internal.o.g(spanStr, "spanStr");
        Paint paint = new Paint();
        paint.setTextSize(f16);
        float fMeasureText = paint.measureText(spanStr, 0, spanStr.length()) + (2 * f17) + f17;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setBounds(0, 0, (int) fMeasureText, 1);
        return gradientDrawable;
    }
}
