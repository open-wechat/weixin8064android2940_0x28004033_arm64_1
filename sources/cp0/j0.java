package cp0;

/* loaded from: classes6.dex */
public final class j0 implements qr0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f204860a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204861b;

    public j0(i1 i1Var, pq0.a0 a0Var) {
        this.f204860a = i1Var;
        this.f204861b = a0Var;
    }

    @Override // qr0.b
    public void a(double d16, qr0.s source) {
        kotlin.jvm.internal.o.g(source, "source");
        source.toString();
        int iOrdinal = source.ordinal();
        i1 i1Var = this.f204860a;
        if (iOrdinal == 1 || iOrdinal == 2) {
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new h0(this.f204860a, d16, this.f204861b, null), 3, null);
        } else if (iOrdinal == 3) {
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new i0(d16, this.f204861b, this.f204860a, null), 3, null);
        }
        j jVar = (j) i1Var.f65158w;
        if (jVar != null) {
            jVar.B((int) i1Var.j4().getButtonScroll());
        }
    }
}
