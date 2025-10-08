package m9;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* loaded from: classes12.dex */
public class f extends Property {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f303596a;

    public f() {
        super(Matrix.class, "imageMatrixProperty");
        this.f303596a = new Matrix();
    }

    @Override // android.util.Property
    public Object get(Object obj) {
        Matrix matrix = this.f303596a;
        matrix.set(((ImageView) obj).getImageMatrix());
        return matrix;
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) {
        ((ImageView) obj).setImageMatrix((Matrix) obj2);
    }
}
