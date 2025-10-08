package v0;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class m0 implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f377518a;

    /* renamed from: b, reason: collision with root package name */
    public final n1 f377519b;

    public m0(float f16, float f17, float f18) {
        this.f377518a = f18;
        n1 n1Var = new n1(1.0f);
        if (f16 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        n1Var.f377545g = f16;
        n1Var.f377541c = false;
        double d16 = n1Var.f377540b;
        if (((float) (d16 * d16)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        n1Var.f377540b = Math.sqrt(f17);
        n1Var.f377541c = false;
        this.f377519b = n1Var;
    }

    @Override // v0.o
    public q3 a(v2 converter) {
        kotlin.jvm.internal.o.g(converter, "converter");
        return new y3(this);
    }

    @Override // v0.k0
    public float b(long j16, float f16, float f17, float f18) {
        n1 n1Var = this.f377519b;
        n1Var.f377539a = f17;
        return Float.intBitsToFloat((int) (n1Var.a(f16, f18, j16 / 1000000) & KeyboardMap.kValueMask));
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0119  */
    @Override // v0.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long c(float r44, float r45, float r46) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.m0.c(float, float, float):long");
    }

    @Override // v0.k0
    public float d(float f16, float f17, float f18) {
        return 0.0f;
    }

    @Override // v0.k0
    public float e(long j16, float f16, float f17, float f18) {
        n1 n1Var = this.f377519b;
        n1Var.f377539a = f17;
        return Float.intBitsToFloat((int) (n1Var.a(f16, f18, j16 / 1000000) >> 32));
    }
}
