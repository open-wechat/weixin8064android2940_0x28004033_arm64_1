package v0;

/* loaded from: classes12.dex */
public final class z1 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final q3 f377660a;

    /* renamed from: b, reason: collision with root package name */
    public final v2 f377661b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f377662c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f377663d;

    /* renamed from: e, reason: collision with root package name */
    public final v f377664e;

    /* renamed from: f, reason: collision with root package name */
    public final v f377665f;

    /* renamed from: g, reason: collision with root package name */
    public final v f377666g;

    /* renamed from: h, reason: collision with root package name */
    public final long f377667h;

    /* renamed from: i, reason: collision with root package name */
    public final v f377668i;

    public /* synthetic */ z1(o oVar, v2 v2Var, Object obj, Object obj2, v vVar, int i16, kotlin.jvm.internal.i iVar) {
        this(oVar, v2Var, obj, obj2, (i16 & 16) != 0 ? null : vVar);
    }

    @Override // v0.k
    public boolean a() {
        return this.f377660a.a();
    }

    @Override // v0.k
    public boolean b(long j16) {
        return j.a(this, j16);
    }

    @Override // v0.k
    public long c() {
        return this.f377667h;
    }

    @Override // v0.k
    public v2 d() {
        return this.f377661b;
    }

    @Override // v0.k
    public Object e(long j16) {
        return !j.a(this, j16) ? ((w2) this.f377661b).f377645b.invoke(this.f377660a.g(j16, this.f377664e, this.f377665f, this.f377666g)) : this.f377663d;
    }

    @Override // v0.k
    public Object f() {
        return this.f377663d;
    }

    @Override // v0.k
    public v g(long j16) {
        return !j.a(this, j16) ? this.f377660a.e(j16, this.f377664e, this.f377665f, this.f377666g) : this.f377668i;
    }

    public String toString() {
        return "TargetBasedAnimation: " + this.f377662c + " -> " + this.f377663d + ",initial velocity: " + this.f377666g + ", duration: " + (c() / 1000000) + " ms";
    }

    public z1(o animationSpec, v2 typeConverter, Object obj, Object obj2, v vVar) {
        v vVarC;
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        q3 animationSpec2 = animationSpec.a(typeConverter);
        kotlin.jvm.internal.o.g(animationSpec2, "animationSpec");
        this.f377660a = animationSpec2;
        this.f377661b = typeConverter;
        this.f377662c = obj;
        this.f377663d = obj2;
        di5.l lVar = ((w2) typeConverter).f377644a;
        v vVar2 = (v) lVar.invoke(obj);
        this.f377664e = vVar2;
        v vVar3 = (v) lVar.invoke(obj2);
        this.f377665f = vVar3;
        if (vVar != null) {
            vVarC = w.a(vVar);
        } else {
            v vVar4 = (v) lVar.invoke(obj);
            kotlin.jvm.internal.o.g(vVar4, "<this>");
            vVarC = vVar4.c();
        }
        this.f377666g = vVarC;
        this.f377667h = animationSpec2.f(vVar2, vVar3, vVarC);
        this.f377668i = animationSpec2.b(vVar2, vVar3, vVarC);
    }
}
