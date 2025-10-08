package androidx.compose.ui.platform;

import android.graphics.Matrix;

/* loaded from: classes12.dex */
public final class l3 {

    /* renamed from: a, reason: collision with root package name */
    public final di5.p f6299a;

    /* renamed from: b, reason: collision with root package name */
    public Matrix f6300b;

    /* renamed from: c, reason: collision with root package name */
    public Matrix f6301c;

    /* renamed from: d, reason: collision with root package name */
    public float[] f6302d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f6303e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6304f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6305g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6306h;

    public l3(di5.p getMatrix) {
        kotlin.jvm.internal.o.g(getMatrix, "getMatrix");
        this.f6299a = getMatrix;
        this.f6304f = true;
        this.f6305g = true;
        this.f6306h = true;
    }

    public final float[] a(Object obj) {
        float[] fArrA = this.f6303e;
        if (fArrA == null) {
            fArrA = a2.j0.a(null, 1, null);
            this.f6303e = fArrA;
        }
        if (this.f6305g) {
            this.f6306h = j3.a(b(obj), fArrA);
            this.f6305g = false;
        }
        if (this.f6306h) {
            return fArrA;
        }
        return null;
    }

    public final float[] b(Object obj) {
        float[] fArrA = this.f6302d;
        if (fArrA == null) {
            fArrA = a2.j0.a(null, 1, null);
            this.f6302d = fArrA;
        }
        if (!this.f6304f) {
            return fArrA;
        }
        Matrix matrix = this.f6300b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f6300b = matrix;
        }
        this.f6299a.invoke(obj, matrix);
        Matrix matrix2 = this.f6301c;
        if (matrix2 == null || !kotlin.jvm.internal.o.b(matrix, matrix2)) {
            a2.f.a(fArrA, matrix);
            this.f6300b = matrix2;
            this.f6301c = matrix;
        }
        this.f6304f = false;
        return fArrA;
    }

    public final void c() {
        this.f6304f = true;
        this.f6305g = true;
    }
}
