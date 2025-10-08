package fl0;

/* loaded from: classes11.dex */
public final class w2 extends yg.d3 {

    /* renamed from: d, reason: collision with root package name */
    public final String f231228d;

    /* renamed from: e, reason: collision with root package name */
    public final yg.x2 f231229e;

    /* renamed from: f, reason: collision with root package name */
    public final yg.x2 f231230f;

    public w2(String name, int i16, long j16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f231228d = name;
        this.f231229e = yg.x2.b(Integer.valueOf(i16));
        this.f231230f = yg.x2.b(Long.valueOf(j16));
    }

    @Override // yg.d3
    public yg.o2 a(yg.d3 d3Var) {
        w2 bgn = (w2) d3Var;
        kotlin.jvm.internal.o.g(bgn, "bgn");
        return new v2(bgn, this);
    }
}
