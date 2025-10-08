package ud2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public class c extends a {

    /* renamed from: d, reason: collision with root package name */
    public Drawable f372189d;

    /* renamed from: e, reason: collision with root package name */
    public vn.q1 f372190e;

    /* renamed from: f, reason: collision with root package name */
    public int f372191f;

    /* renamed from: g, reason: collision with root package name */
    public int f372192g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Drawable drawable) {
        super(drawable);
        kotlin.jvm.internal.o.g(drawable, "drawable");
        this.f372190e = new vn.q1(0, 0);
        c1.f372194a.j();
    }

    public static void b(c cVar, Drawable leftDrawable, vn.q1 size, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setLeftDrawable");
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        cVar.getClass();
        kotlin.jvm.internal.o.g(leftDrawable, "leftDrawable");
        kotlin.jvm.internal.o.g(size, "size");
        cVar.f372189d = leftDrawable;
        cVar.f372190e = size;
        cVar.f372191f = i16;
    }

    @Override // ud2.c2
    public int a() {
        return getDrawable().getMinimumWidth();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        int color = paint.getColor();
        float textSize = paint.getTextSize();
        int i27 = i26 - i18;
        float f17 = f16 + this.f372192g;
        Drawable drawable = this.f372189d;
        if (drawable != null) {
            if (this.f372191f != 0) {
                drawable.setColorFilter(new PorterDuffColorFilter(this.f372191f, PorterDuff.Mode.SRC_ATOP));
            }
            int i28 = i18 + ((i27 - this.f372190e.f384903b) / 2);
            drawable.setBounds(new Rect((int) f17, i28, (int) (f17 + r0.f384902a), this.f372190e.f384903b + i28));
            drawable.draw(canvas);
        }
        paint.setColor(color);
        paint.setTextSize(textSize);
    }
}
