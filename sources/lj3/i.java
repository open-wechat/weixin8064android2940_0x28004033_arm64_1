package lj3;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class i extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Matrix matrix) {
        super(matrix);
        o.g(matrix, "matrix");
    }

    @Override // lj3.a
    public void b() {
    }

    @Override // lj3.a
    public void c(Canvas canvas, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
    }

    @Override // lj3.a
    public void d() {
    }

    @Override // lj3.a
    public long e() {
        return 0L;
    }
}
