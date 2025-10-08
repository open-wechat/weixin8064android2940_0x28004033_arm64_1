package v0;

/* loaded from: classes12.dex */
public final class b0 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final u3 f377376a;

    /* renamed from: b, reason: collision with root package name */
    public final v2 f377377b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f377378c;

    /* renamed from: d, reason: collision with root package name */
    public final v f377379d;

    /* renamed from: e, reason: collision with root package name */
    public final v f377380e;

    /* renamed from: f, reason: collision with root package name */
    public final v f377381f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f377382g;

    /* renamed from: h, reason: collision with root package name */
    public final long f377383h;

    public b0(c0 animationSpec, v2 typeConverter, Object obj, v initialVelocityVector) {
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        kotlin.jvm.internal.o.g(initialVelocityVector, "initialVelocityVector");
        z3 z3Var = new z3(((d0) animationSpec).f377412a);
        this.f377376a = z3Var;
        this.f377377b = typeConverter;
        this.f377378c = obj;
        w2 w2Var = (w2) typeConverter;
        v vVar = (v) w2Var.f377644a.invoke(obj);
        this.f377379d = vVar;
        this.f377380e = w.a(initialVelocityVector);
        this.f377382g = w2Var.f377645b.invoke(z3Var.a(vVar, initialVelocityVector));
        if (z3Var.f377672c == null) {
            z3Var.f377672c = vVar.c();
        }
        v vVar2 = z3Var.f377672c;
        if (vVar2 == null) {
            kotlin.jvm.internal.o.o("velocityVector");
            throw null;
        }
        int iB = vVar2.b();
        long jMax = 0;
        for (int i16 = 0; i16 < iB; i16++) {
            vVar.a(i16);
            jMax = Math.max(jMax, ((long) (Math.exp(((u0.n1) z3Var.f377670a).f368640a.b(initialVelocityVector.a(i16)) / (u0.e1.f368583a - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f377383h = jMax;
        v vVarA = w.a(((z3) this.f377376a).b(jMax, this.f377379d, initialVelocityVector));
        this.f377381f = vVarA;
        int iB2 = vVarA.b();
        for (int i17 = 0; i17 < iB2; i17++) {
            v vVar3 = this.f377381f;
            float fA = vVar3.a(i17);
            this.f377376a.getClass();
            this.f377376a.getClass();
            vVar3.e(i17, ji5.p.e(fA, -0.0f, 0.0f));
        }
    }

    @Override // v0.k
    public boolean a() {
        return false;
    }

    @Override // v0.k
    public boolean b(long j16) {
        return j.a(this, j16);
    }

    @Override // v0.k
    public long c() {
        return this.f377383h;
    }

    @Override // v0.k
    public v2 d() {
        return this.f377377b;
    }

    @Override // v0.k
    public Object e(long j16) {
        if (j.a(this, j16)) {
            return this.f377382g;
        }
        di5.l lVar = ((w2) this.f377377b).f377645b;
        z3 z3Var = (z3) this.f377376a;
        z3Var.getClass();
        v initialValue = this.f377379d;
        kotlin.jvm.internal.o.g(initialValue, "initialValue");
        v initialVelocity = this.f377380e;
        kotlin.jvm.internal.o.g(initialVelocity, "initialVelocity");
        if (z3Var.f377671b == null) {
            z3Var.f377671b = initialValue.c();
        }
        v vVar = z3Var.f377671b;
        String str = "valueVector";
        if (vVar == null) {
            kotlin.jvm.internal.o.o("valueVector");
            throw null;
        }
        int iB = vVar.b();
        int i16 = 0;
        while (i16 < iB) {
            v vVar2 = z3Var.f377671b;
            if (vVar2 == null) {
                kotlin.jvm.internal.o.o(str);
                throw null;
            }
            float fA = initialValue.a(i16);
            float fA2 = initialVelocity.a(i16);
            u0.n1 n1Var = (u0.n1) z3Var.f377670a;
            n1Var.getClass();
            long j17 = j16 / 1000000;
            u0.c1 c1VarA = n1Var.f368640a.a(fA2);
            String str2 = str;
            long j18 = c1VarA.f368573c;
            vVar2.e(i16, fA + (c1VarA.f368572b * Math.signum(c1VarA.f368571a) * u0.b.f368559a.a(j18 > 0 ? j17 / j18 : 1.0f).f368545a));
            i16++;
            str = str2;
        }
        String str3 = str;
        v vVar3 = z3Var.f377671b;
        if (vVar3 != null) {
            return lVar.invoke(vVar3);
        }
        kotlin.jvm.internal.o.o(str3);
        throw null;
    }

    @Override // v0.k
    public Object f() {
        return this.f377382g;
    }

    @Override // v0.k
    public v g(long j16) {
        if (j.a(this, j16)) {
            return this.f377381f;
        }
        return ((z3) this.f377376a).b(j16, this.f377379d, this.f377380e);
    }
}
