package np0;

/* loaded from: classes6.dex */
public final class p0 implements qr0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f313178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313179b;

    public p0(j2 j2Var, pq0.a0 a0Var) {
        this.f313178a = j2Var;
        this.f313179b = a0Var;
    }

    @Override // qr0.b
    public void a(double d16, qr0.s source) {
        kotlin.jvm.internal.o.g(source, "source");
        int iOrdinal = source.ordinal();
        j2 j2Var = this.f313178a;
        if (iOrdinal == 1 || iOrdinal == 2) {
            kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new n0(this.f313178a, d16, this.f313179b, null), 3, null);
        } else if (iOrdinal == 3) {
            kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new o0(d16, this.f313179b, this.f313178a, null), 3, null);
        }
        d dVar = (d) j2Var.f65158w;
        if (dVar != null) {
            dVar.C(d16);
        }
        j2Var.E4();
    }
}
