package gv1;

import android.graphics.Canvas;
import android.graphics.Paint;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f256380a;

    @Override // gv1.e
    public void a() {
    }

    @Override // gv1.e
    public void b(String fontName) {
        o.g(fontName, "fontName");
    }

    @Override // gv1.e
    public void c(Canvas canvas, int i16, int i17, float f16, float f17, Paint paint, boolean z16) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        CharSequence charSequence = this.f256380a;
        if (charSequence == null) {
            return;
        }
        o.d(charSequence);
        canvas.drawText(charSequence, i16, i17, f16, f17, paint);
        if (z16) {
            canvas.drawText("...", paint.measureText(this.f256380a, i16, i17) + f16, f17, paint);
        }
    }

    @Override // gv1.e
    public void setText(CharSequence text) {
        o.g(text, "text");
        this.f256380a = text;
    }
}
