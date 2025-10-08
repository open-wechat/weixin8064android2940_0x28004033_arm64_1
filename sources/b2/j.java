package b2;

import java.util.Arrays;

/* loaded from: classes12.dex */
public final class j extends k {

    /* renamed from: d, reason: collision with root package name */
    public final y f11178d;

    /* renamed from: e, reason: collision with root package name */
    public final y f11179e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f11180f;

    public j(y yVar, y yVar2, int i16, kotlin.jvm.internal.i iVar) {
        float[] fArrF;
        super(yVar, yVar2, yVar, yVar2, i16, null, null);
        this.f11178d = yVar;
        this.f11179e = yVar2;
        boolean zC = e.c(yVar.f11203d, yVar2.f11203d);
        float[] fArrF2 = yVar.f11208i;
        float[] fArrE = yVar2.f11209j;
        if (zC) {
            fArrF = e.f(fArrE, fArrF2);
        } else {
            a0 a0Var = yVar.f11203d;
            float[] fArrA = a0Var.a();
            a0 a0Var2 = yVar2.f11203d;
            float[] fArrA2 = a0Var2.a();
            a0 a0Var3 = l.f11185b;
            boolean zC2 = e.c(a0Var, a0Var3);
            float[] fArr = l.f11188e;
            float[] fArr2 = b.f11144b.f11145a;
            if (!zC2) {
                float[] fArrCopyOf = Arrays.copyOf(fArr, 3);
                kotlin.jvm.internal.o.f(fArrCopyOf, "copyOf(this, size)");
                fArrF2 = e.f(e.b(fArr2, fArrA, fArrCopyOf), fArrF2);
            }
            if (!e.c(a0Var2, a0Var3)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, 3);
                kotlin.jvm.internal.o.f(fArrCopyOf2, "copyOf(this, size)");
                fArrE = e.e(e.f(e.b(fArr2, fArrA2, fArrCopyOf2), yVar2.f11208i));
            }
            fArrF = e.f(fArrE, i16 == 3 ? e.g(new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]}, fArrF2) : fArrF2);
        }
        this.f11180f = fArrF;
    }

    @Override // b2.k
    public float[] a(float[] v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        y yVar = this.f11178d;
        v16[0] = (float) ((Number) ((w) yVar.f11213n).invoke(Double.valueOf(v16[0]))).doubleValue();
        v16[1] = (float) ((Number) ((w) yVar.f11213n).invoke(Double.valueOf(v16[1]))).doubleValue();
        v16[2] = (float) ((Number) ((w) yVar.f11213n).invoke(Double.valueOf(v16[2]))).doubleValue();
        e.h(this.f11180f, v16);
        y yVar2 = this.f11179e;
        v16[0] = (float) ((Number) ((x) yVar2.f11211l).invoke(Double.valueOf(v16[0]))).doubleValue();
        v16[1] = (float) ((Number) ((x) yVar2.f11211l).invoke(Double.valueOf(v16[1]))).doubleValue();
        v16[2] = (float) ((Number) ((x) yVar2.f11211l).invoke(Double.valueOf(v16[2]))).doubleValue();
        return v16;
    }
}
