package ej0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import gy0.b;
import hi5.e;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a extends b {

    /* renamed from: J, reason: collision with root package name */
    public final Bitmap f221741J;
    public final float K;
    public final int L;
    public final int M;
    public final int N;
    public final float O;
    public final float P;
    public final int Q;

    public a(Bitmap bitmap, float f16) {
        o.g(bitmap, "bitmap");
        this.f221741J = bitmap;
        this.K = f16;
        this.L = bitmap.getWidth() / 2;
        this.M = bitmap.getHeight() / 2;
        this.N = e.f262034d.e(0, 2);
        this.O = 0.685f;
        this.P = 1.4f;
        this.Q = 250;
    }

    @Override // gy0.b
    public void e(Canvas canvas, Matrix matrix, Paint paint, float f16, float f17, float f18, float f19) {
        float fMax;
        o.g(canvas, "canvas");
        o.g(matrix, "matrix");
        o.g(paint, "paint");
        float f26 = this.O;
        float f27 = this.P;
        if (f19 <= f26) {
            fMax = Math.max(f19 / (f26 / f27), 0.5f);
        } else {
            float f28 = 1;
            fMax = Math.max((f28 - f19) / ((f28 - f26) / f27), 0.5f);
        }
        int alpha = paint.getAlpha();
        float f29 = this.f257008f;
        int i16 = this.Q;
        matrix.preTranslate(f17 > f29 - ((float) i16) ? this.f257007e : this.f257007e - ((this.N * 0.5f) * ((f29 - i16) - f17)), f17);
        matrix.preScale(fMax, fMax, this.L, this.M);
        paint.setAlpha((int) (this.K * 255.0f));
        canvas.drawBitmap(this.f221741J, matrix, paint);
        paint.setAlpha(alpha);
    }

    @Override // gy0.b
    public int f() {
        return this.f221741J.getHeight();
    }

    @Override // gy0.b
    public int g() {
        return this.f221741J.getWidth();
    }
}
