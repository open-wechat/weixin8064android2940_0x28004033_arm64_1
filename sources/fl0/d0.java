package fl0;

/* loaded from: classes11.dex */
public final class d0 extends yg.d3 {

    /* renamed from: d, reason: collision with root package name */
    public final String f231035d;

    /* renamed from: e, reason: collision with root package name */
    public final yg.x2 f231036e;

    public d0(String name, long j16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f231035d = name;
        this.f231036e = yg.x2.b(Long.valueOf(j16));
    }

    @Override // yg.d3
    public yg.o2 a(yg.d3 d3Var) {
        d0 bgn = (d0) d3Var;
        kotlin.jvm.internal.o.g(bgn, "bgn");
        return new c0(bgn, this);
    }
}
