package rg;

/* loaded from: classes11.dex */
public final class r1 extends yg.d3 {

    /* renamed from: d, reason: collision with root package name */
    public final String f345383d;

    /* renamed from: e, reason: collision with root package name */
    public final yg.x2 f345384e;

    /* renamed from: f, reason: collision with root package name */
    public final yg.x2 f345385f;

    public r1(String name, int i16, long j16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f345383d = name;
        this.f345384e = yg.x2.b(Integer.valueOf(i16));
        this.f345385f = yg.x2.b(Long.valueOf(j16));
    }

    @Override // yg.d3
    public yg.o2 a(yg.d3 d3Var) {
        r1 bgn = (r1) d3Var;
        kotlin.jvm.internal.o.g(bgn, "bgn");
        return new q1(bgn, this);
    }
}
