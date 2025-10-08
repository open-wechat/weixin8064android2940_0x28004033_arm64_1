package w0;

/* loaded from: classes12.dex */
public final class a extends androidx.compose.ui.platform.i3 implements x1.h {

    /* renamed from: d, reason: collision with root package name */
    public final a2.y f387806d;

    /* renamed from: e, reason: collision with root package name */
    public final a2.r f387807e;

    /* renamed from: f, reason: collision with root package name */
    public final float f387808f;

    /* renamed from: g, reason: collision with root package name */
    public final a2.a1 f387809g;

    /* renamed from: h, reason: collision with root package name */
    public z1.k f387810h;

    /* renamed from: i, reason: collision with root package name */
    public a2.m0 f387811i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(a2.y yVar, a2.r rVar, float f16, a2.a1 a1Var, di5.l lVar, int i16, kotlin.jvm.internal.i iVar) {
        super(lVar);
        yVar = (i16 & 1) != 0 ? null : yVar;
        rVar = (i16 & 2) != 0 ? null : rVar;
        f16 = (i16 & 4) != 0 ? 1.0f : f16;
        this.f387806d = yVar;
        this.f387807e = rVar;
        this.f387808f = f16;
        this.f387809g = a1Var;
    }

    public boolean equals(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null && kotlin.jvm.internal.o.b(this.f387806d, aVar.f387806d) && kotlin.jvm.internal.o.b(this.f387807e, aVar.f387807e)) {
            return ((this.f387808f > aVar.f387808f ? 1 : (this.f387808f == aVar.f387808f ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(this.f387809g, aVar.f387809g);
        }
        return false;
    }

    public int hashCode() {
        a2.y yVar = this.f387806d;
        int iHashCode = (yVar != null ? Long.hashCode(yVar.f779a) : 0) * 31;
        a2.r rVar = this.f387807e;
        return ((((iHashCode + (rVar != null ? rVar.hashCode() : 0)) * 31) + Float.hashCode(this.f387808f)) * 31) + this.f387809g.hashCode();
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    public String toString() {
        return "Background(color=" + this.f387806d + ", brush=" + this.f387807e + ", alpha = " + this.f387808f + ", shape=" + this.f387809g + ')';
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a7  */
    @Override // x1.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(c2.f r33) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.a.y(c2.f):void");
    }
}
