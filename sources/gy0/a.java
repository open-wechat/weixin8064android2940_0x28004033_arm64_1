package gy0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;

/* loaded from: classes10.dex */
public class a extends b {

    /* renamed from: J, reason: collision with root package name */
    public final Bitmap f257002J;
    public final float K;
    public final float L;

    public a(Bitmap bitmap) {
        this.f257002J = bitmap;
        this.K = bitmap.getWidth() / 2.0f;
        this.L = bitmap.getHeight() / 2.0f;
    }

    @Override // gy0.b
    public void e(Canvas canvas, Matrix matrix, Paint paint, float f16, float f17, float f18, float f19) {
        matrix.preTranslate(f16, f17);
        matrix.preRotate(f18, this.K, this.L);
        canvas.drawBitmap(this.f257002J, matrix, paint);
    }

    @Override // gy0.b
    public int f() {
        return this.f257002J.getHeight();
    }

    @Override // gy0.b
    public int g() {
        return this.f257002J.getWidth();
    }
}
