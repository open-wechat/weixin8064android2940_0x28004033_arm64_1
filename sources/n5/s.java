package n5;

import android.graphics.Matrix;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f308845a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    public final View f308846b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f308847c;

    /* renamed from: d, reason: collision with root package name */
    public float f308848d;

    /* renamed from: e, reason: collision with root package name */
    public float f308849e;

    public s(View view, float[] fArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f308846b = view;
        float[] fArr2 = (float[]) fArr.clone();
        this.f308847c = fArr2;
        this.f308848d = fArr2[2];
        this.f308849e = fArr2[5];
        a();
    }

    public final void a() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        float f16 = this.f308848d;
        float[] fArr = this.f308847c;
        fArr[2] = f16;
        fArr[5] = this.f308849e;
        Matrix matrix = this.f308845a;
        matrix.setValues(fArr);
        w1.a(this.f308846b, matrix);
    }
}
