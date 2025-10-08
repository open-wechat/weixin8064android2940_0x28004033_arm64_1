package kj3;

import android.graphics.Matrix;
import java.util.LinkedList;
import wq4.ne0;
import wq4.om6;

/* loaded from: classes10.dex */
public abstract class a implements o {

    /* renamed from: a */
    public e f290585a;

    /* renamed from: b */
    public mj3.d f290586b;

    /* renamed from: c */
    public final mj3.d f290587c;

    /* renamed from: d */
    public String f290588d;

    /* renamed from: e */
    public boolean f290589e;

    /* renamed from: f */
    public Matrix f290590f;

    public a(e dataType) {
        kotlin.jvm.internal.o.g(dataType, "dataType");
        this.f290585a = dataType;
        this.f290587c = new mj3.d(2147483647L, false, 2, null);
        this.f290589e = true;
        this.f290590f = new Matrix();
    }

    public final mj3.d d() {
        return this.f290587c;
    }

    public final ne0 e() {
        ne0 ne0Var = new ne0();
        mj3.d dVar = this.f290587c;
        ne0Var.f405607d = dVar.c();
        ne0Var.f405608e = dVar.b();
        return ne0Var;
    }

    public final om6 f(Matrix matrix) {
        kotlin.jvm.internal.o.g(matrix, "matrix");
        float[] fArr = new float[9];
        om6 om6Var = new om6();
        matrix.getValues(fArr);
        for (int i16 = 0; i16 < 9; i16++) {
            om6Var.f406680d.add(Float.valueOf(fArr[i16]));
        }
        return om6Var;
    }

    public final float[] g(om6 viewMatrix) {
        kotlin.jvm.internal.o.g(viewMatrix, "viewMatrix");
        float[] fArr = new float[9];
        LinkedList<Float> value = viewMatrix.f406680d;
        kotlin.jvm.internal.o.f(value, "value");
        int i16 = 0;
        for (Float f16 : value) {
            kotlin.jvm.internal.o.d(f16);
            fArr[i16] = f16.floatValue();
            i16++;
        }
        return fArr;
    }

    public final void h(boolean z16) {
        this.f290589e = z16;
    }
}
