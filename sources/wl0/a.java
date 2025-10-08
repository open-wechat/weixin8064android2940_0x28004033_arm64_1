package wl0;

import android.graphics.Matrix;
import android.graphics.RectF;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final RectF f393316b = new RectF(-1000.0f, -1000.0f, 1000.0f, 1000.0f);

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f393317a;

    public a(boolean z16, int i16, RectF previewRect) {
        kotlin.jvm.internal.o.g(previewRect, "previewRect");
        Matrix matrix = new Matrix();
        matrix.setScale(z16 ? -1.0f : 1.0f, 1.0f);
        matrix.postRotate(i16);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(f393316b, previewRect, Matrix.ScaleToFit.FILL);
        matrix.setConcat(matrix2, matrix);
        Matrix matrix3 = new Matrix();
        matrix.invert(matrix3);
        this.f393317a = matrix3;
    }
}
