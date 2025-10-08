package ba;

import android.graphics.Matrix;
import android.graphics.Path;

/* loaded from: classes12.dex */
public class e extends f {

    /* renamed from: b, reason: collision with root package name */
    public float f13689b;

    /* renamed from: c, reason: collision with root package name */
    public float f13690c;

    @Override // ba.f
    public void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f13691a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f13689b, this.f13690c);
        path.transform(matrix);
    }
}
