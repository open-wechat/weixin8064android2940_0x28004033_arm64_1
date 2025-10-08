package i24;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;

/* loaded from: classes9.dex */
public final class f extends gy0.b {

    /* renamed from: J, reason: collision with root package name */
    public final Bitmap f266401J;
    public final int K;
    public final int L;

    public f(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        this.f266401J = bitmap;
        this.K = bitmap.getWidth() / 2;
        this.L = bitmap.getHeight() / 2;
    }

    @Override // gy0.b
    public void e(Canvas canvas, Matrix matrix, Paint paint, float f16, float f17, float f18, float f19) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        kotlin.jvm.internal.o.g(paint, "paint");
        float f26 = 1 - f19;
        float fMax = Math.max(f26, 0.5f);
        float f27 = f19 < 0.3f ? f19 / 0.3f : ((double) f19) > 0.7d ? f26 / 0.3f : 1.0f;
        int alpha = paint.getAlpha();
        matrix.preTranslate(f16, f17);
        matrix.preScale(fMax, fMax, this.K, this.L);
        paint.setAlpha((int) (f27 * 255));
        canvas.drawBitmap(this.f266401J, matrix, paint);
        paint.setAlpha(alpha);
    }

    @Override // gy0.b
    public int f() {
        return this.f266401J.getHeight();
    }

    @Override // gy0.b
    public int g() {
        return this.f266401J.getWidth();
    }
}
