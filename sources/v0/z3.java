package v0;

/* loaded from: classes12.dex */
public final class z3 implements u3 {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f377670a;

    /* renamed from: b, reason: collision with root package name */
    public v f377671b;

    /* renamed from: c, reason: collision with root package name */
    public v f377672c;

    /* renamed from: d, reason: collision with root package name */
    public v f377673d;

    public z3(l0 floatDecaySpec) {
        kotlin.jvm.internal.o.g(floatDecaySpec, "floatDecaySpec");
        this.f377670a = floatDecaySpec;
    }

    public v a(v vVar, v vVar2) {
        v initialValue = vVar;
        v initialVelocity = vVar2;
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        if (this.f377673d == null) {
            this.f377673d = vVar.c();
        }
        v vVar3 = this.f377673d;
        if (vVar3 == null) {
            kotlin.jvm.internal.o.o("targetVector");
            throw null;
        }
        int iB = vVar3.b();
        int i16 = 0;
        while (i16 < iB) {
            v vVar4 = this.f377673d;
            if (vVar4 == null) {
                kotlin.jvm.internal.o.o("targetVector");
                throw null;
            }
            float fA = initialValue.a(i16);
            float fA2 = initialVelocity.a(i16);
            double dB = ((u0.n1) this.f377670a).f368640a.b(fA2);
            double d16 = u0.e1.f368583a;
            vVar4.e(i16, fA + (((float) (r10.f368579a * r10.f368580b * Math.exp((d16 / (d16 - 1.0d)) * dB))) * Math.signum(fA2)));
            i16++;
            initialValue = vVar;
            initialVelocity = vVar2;
        }
        v vVar5 = this.f377673d;
        if (vVar5 != null) {
            return vVar5;
        }
        kotlin.jvm.internal.o.o("targetVector");
        throw null;
    }

    public v b(long j16, v initialValue, v initialVelocity) {
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        if (this.f377672c == null) {
            this.f377672c = initialValue.c();
        }
        v vVar = this.f377672c;
        if (vVar == null) {
            kotlin.jvm.internal.o.o("velocityVector");
            throw null;
        }
        int iB = vVar.b();
        for (int i16 = 0; i16 < iB; i16++) {
            v vVar2 = this.f377672c;
            if (vVar2 == null) {
                kotlin.jvm.internal.o.o("velocityVector");
                throw null;
            }
            initialValue.a(i16);
            float fA = initialVelocity.a(i16);
            u0.n1 n1Var = (u0.n1) this.f377670a;
            n1Var.getClass();
            long j17 = j16 / 1000000;
            u0.c1 c1VarA = n1Var.f368640a.a(fA);
            long j18 = c1VarA.f368573c;
            vVar2.e(i16, (((u0.b.f368559a.a(j18 > 0 ? j17 / j18 : 1.0f).f368546b * Math.signum(c1VarA.f368571a)) * c1VarA.f368572b) / j18) * 1000.0f);
        }
        v vVar3 = this.f377672c;
        if (vVar3 != null) {
            return vVar3;
        }
        kotlin.jvm.internal.o.o("velocityVector");
        throw null;
    }
}
