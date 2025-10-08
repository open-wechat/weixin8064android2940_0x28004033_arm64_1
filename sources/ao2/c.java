package ao2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public final class c extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8240a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f8241b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8242c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8243d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8244e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f8245f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f8246g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f8247h;

    public c(Context context, int[] gradientStrokeColorArray, int i16, int i17) {
        o.g(context, "context");
        o.g(gradientStrokeColorArray, "gradientStrokeColorArray");
        this.f8240a = context;
        this.f8241b = gradientStrokeColorArray;
        this.f8242c = i16;
        this.f8243d = i17;
        this.f8244e = true;
        this.f8245f = new RectF();
        this.f8246g = oh5.h.a(new a(this));
        this.f8247h = oh5.h.a(new b(this));
    }

    public final Paint a() {
        return (Paint) ((n) this.f8247h).getValue();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (a().getShader() == null && this.f8241b.length > 2) {
            o.f(getBounds(), "getBounds(...)");
            a().setShader(new LinearGradient(0.0f, 0.0f, r0.width(), 0.0f, this.f8241b, (float[]) null, Shader.TileMode.CLAMP));
        }
        boolean z16 = this.f8244e;
        RectF rectF = this.f8245f;
        if (z16) {
            this.f8244e = true;
            if (a().getStrokeWidth() > 0.0f) {
                float strokeWidth = a().getStrokeWidth() * 0.5f;
                rectF.set(getBounds().left + strokeWidth, getBounds().top + strokeWidth, getBounds().right - strokeWidth, getBounds().bottom - strokeWidth);
            } else {
                rectF.set(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
            }
        }
        if (!rectF.isEmpty()) {
            float fMin = Math.min(this.f8242c, Math.min(rectF.width(), rectF.height()) * 0.5f);
            canvas.drawRoundRect(rectF, fMin, fMin, (Paint) ((n) this.f8246g).getValue());
            if (a().getShader() != null) {
                canvas.drawRoundRect(rectF, fMin, fMin, a());
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        o.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.f8244e = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
