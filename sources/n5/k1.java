package n5;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* loaded from: classes12.dex */
public class k1 implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f308811a = new float[9];

    /* renamed from: b, reason: collision with root package name */
    public final float[] f308812b = new float[9];

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f308813c = new Matrix();

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f16, Object obj, Object obj2) {
        float[] fArr = this.f308811a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f308812b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i16 = 0; i16 < 9; i16++) {
            float f17 = fArr2[i16];
            float f18 = fArr[i16];
            fArr2[i16] = f18 + ((f17 - f18) * f16);
        }
        Matrix matrix = this.f308813c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
