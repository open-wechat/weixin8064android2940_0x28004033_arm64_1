package gw;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class m extends ReplacementSpan {

    /* renamed from: d, reason: collision with root package name */
    public final Context f256462d;

    /* renamed from: e, reason: collision with root package name */
    public final int f256463e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f256464f;

    /* renamed from: g, reason: collision with root package name */
    public final int f256465g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f256466h;

    public m(Context context, int i16, int i17, boolean z16) {
        o.g(context, "context");
        this.f256462d = context;
        this.f256463e = i16;
        this.f256464f = null;
        this.f256465g = i17;
        this.f256466h = z16;
    }

    public final Drawable a() {
        WeakReference weakReference = this.f256464f;
        Drawable drawable = null;
        Drawable drawable2 = weakReference != null ? (Drawable) weakReference.get() : null;
        if (drawable2 != null) {
            return drawable2;
        }
        int i16 = this.f256463e;
        try {
            Drawable drawableA = h0.a.a(this.f256462d, i16);
            if (drawableA != null) {
                drawableA.setBounds(0, 0, drawableA.getIntrinsicWidth(), drawableA.getIntrinsicHeight());
                drawable = drawableA;
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.ToggleImageSpan", th6, "Unable to find resource: " + i16, new Object[0]);
        }
        o.d(drawable);
        this.f256464f = new WeakReference(drawable);
        return drawable;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        if (this.f256466h) {
            Drawable drawableA = a();
            canvas.save();
            int iHeight = i26 - drawableA.getBounds().bottom;
            int i27 = this.f256465g;
            if (i27 == 1) {
                iHeight -= paint.getFontMetricsInt().descent;
            } else if (i27 == 2) {
                iHeight = (i18 + ((i26 - i18) / 2)) - (drawableA.getBounds().height() / 2);
            }
            canvas.translate(f16, iHeight);
            drawableA.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        o.g(paint, "paint");
        if (!this.f256466h) {
            return 0;
        }
        Rect bounds = a().getBounds();
        o.f(bounds, "getBounds(...)");
        if (fontMetricsInt != null) {
            int i18 = -bounds.bottom;
            fontMetricsInt.ascent = i18;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i18;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }
}
