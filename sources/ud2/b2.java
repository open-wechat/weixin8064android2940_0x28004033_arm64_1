package ud2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes3.dex */
public final class b2 extends q {

    /* renamed from: g, reason: collision with root package name */
    public y1 f372183g;

    /* renamed from: h, reason: collision with root package name */
    public z1 f372184h;

    /* renamed from: i, reason: collision with root package name */
    public float f372185i;

    /* renamed from: m, reason: collision with root package name */
    public long f372186m;

    /* renamed from: n, reason: collision with root package name */
    public long f372187n;

    /* renamed from: o, reason: collision with root package name */
    public View f372188o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(Drawable drawable) {
        super(drawable);
        kotlin.jvm.internal.o.g(drawable, "drawable");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    @Override // ud2.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.graphics.Canvas r26, float r27, int r28, int r29, int r30, android.graphics.Paint r31) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ud2.b2.b(android.graphics.Canvas, float, int, int, int, android.graphics.Paint):void");
    }

    @Override // ud2.q
    public void c(Canvas canvas, float f16, int i16, int i17, int i18, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        if (h().f372409f == null) {
            return;
        }
        float fMeasureText = paint.measureText(this.f372341d.f372324j.toString());
        float f17 = r2.f372315a + f16;
        float f18 = r2.f372317c + f17 + r2.f372329o + r2.f372319e + fMeasureText + r2.f372318d;
        int i19 = i18 - i16;
        int i26 = this.f372341d.f372322h;
        boolean z16 = false;
        float f19 = (i19 > i26 ? (i19 - i26) / 2 : 0) + i16;
        float f26 = f19 + i26;
        float f27 = f18 - f17;
        g();
        float f28 = 2;
        g();
        new Matrix();
        kotlin.jvm.internal.o.d(h().f372409f);
        float width = f17 - (r2.getWidth() / 2);
        kotlin.jvm.internal.o.d(h().f372409f);
        float height = r2.getHeight() / 2.0f;
        float f29 = (i16 + ((f26 - f19) / f28)) - height;
        int i27 = h().f372410g;
        if (80 <= i27 && i27 < 90) {
            f(canvas, paint, width + (g().f372396a * 0.35f), ((g().f372396a * 0.25f) + f19) - height, 0.9f, 0L);
            f(canvas, paint, width + (g().f372396a * 0.1f), ((g().f372396a * 0.55f) + f19) - height, 0.9f, 266L);
            float f36 = f26 - height;
            f(canvas, paint, g().f372396a + width + 20, f36, 1.2f, 532L);
            float f37 = width + f27;
            f(canvas, paint, (f37 - g().f372396a) - 18, (f19 - height) + f28, 1.0f, 798L);
            f(canvas, paint, (f37 - g().f372396a) - 5, f36, 1.2f, 1064L);
            return;
        }
        if (90 <= i27 && i27 < 100) {
            float f38 = f19 - height;
            f(canvas, paint, g().f372396a + width + 30, f38, 1.2f, 0L);
            float f39 = f27 + width;
            f(canvas, paint, (f39 - g().f372396a) - 15, f38, 1.2f, 266L);
            f(canvas, paint, width + (g().f372396a * 0.1f), f29 + 10, 1.2f, 532L);
            float f46 = f26 - height;
            f(canvas, paint, g().f372396a + width + 20, f46, 1.2f, 798L);
            float f47 = 5;
            f(canvas, paint, (f39 - g().f372396a) - f47, f46, 1.2f, 1064L);
            f(canvas, paint, (g().f372396a + width) - f47, f38 + (g().f372396a * 0.3f), 0.9f, 1330L);
            float f48 = 6;
            f(canvas, paint, width + g().f372396a + f48, (f38 + g().f372396a) - f48, 1.2f, 1596L);
            return;
        }
        if (100 <= i27 && i27 <= Integer.MAX_VALUE) {
            z16 = true;
        }
        if (z16) {
            float f49 = 5;
            float f56 = f29 - f49;
            f(canvas, paint, width + 3, f56, 0.9f, 0L);
            f(canvas, paint, width, f29, 1.2f, 266L);
            float f57 = f26 - height;
            f(canvas, paint, g().f372396a + width + f49, f57, 1.2f, 532L);
            float f58 = 15;
            f(canvas, paint, g().f372396a + width + f58, f57, 0.9f, 798L);
            float f59 = width + f27;
            f(canvas, paint, f59 - g().f372396a, f57, 1.2f, 1064L);
            float f66 = f19 - height;
            f(canvas, paint, f59 - g().f372396a, f66, 1.2f, 1330L);
            f(canvas, paint, (f59 - g().f372396a) - f58, f66, 1.2f, 1596L);
            float f67 = 10;
            f(canvas, paint, g().f372396a + width + f67, f29 - 8, 0.9f, 1862L);
            f(canvas, paint, g().f372396a + width + f67, f29, 1.2f, 2128L);
            f(canvas, paint, g().f372396a + width + 25, f29 + f49, 0.9f, 2394L);
            f(canvas, paint, width + (f27 / f28), f56, 0.8f, 2660L);
        }
    }

    public final void f(Canvas canvas, Paint paint, float f16, float f17, float f18, long j16) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(f16, f17);
        long j17 = (this.f372186m - j16) % h().f372404a;
        if (j17 < 0) {
            j17 = 0;
        }
        float f19 = j17 / h().f372404a;
        if (f19 > 0.0f) {
            canvas.save();
            if (f19 < 0.5f) {
                float f26 = f18 * (f19 / 0.5f);
                kotlin.jvm.internal.o.d(h().f372409f);
                kotlin.jvm.internal.o.d(h().f372409f);
                matrix.preScale(f26, f26, r5.getWidth() / 2.0f, r6.getHeight() / 2.0f);
            } else {
                float f27 = f18 - ((int) (((f19 - 0.5f) / 0.5f) * f18));
                kotlin.jvm.internal.o.d(h().f372409f);
                kotlin.jvm.internal.o.d(h().f372409f);
                matrix.preScale(f27, f27, r5.getWidth() / 2.0f, r6.getHeight() / 2.0f);
            }
            Bitmap bitmap = h().f372409f;
            kotlin.jvm.internal.o.d(bitmap);
            canvas.drawBitmap(bitmap, matrix, paint);
            canvas.restore();
        }
    }

    public final y1 g() {
        y1 y1Var = this.f372183g;
        if (y1Var != null) {
            return y1Var;
        }
        kotlin.jvm.internal.o.o("bgParams");
        throw null;
    }

    public final z1 h() {
        z1 z1Var = this.f372184h;
        if (z1Var != null) {
            return z1Var;
        }
        kotlin.jvm.internal.o.o("fgParams");
        throw null;
    }
}
