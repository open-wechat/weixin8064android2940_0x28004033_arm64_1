package fk2;

/* loaded from: classes13.dex */
public final class i4 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public static final i4 f230364a = new i4();

    @Override // fk2.y4
    public a5 a() {
        return h4.f230354a;
    }

    @Override // fk2.y4
    public z4 b() {
        return f4.f230324a;
    }

    @Override // fk2.y4
    public b5 c() {
        return g4.f230341a;
    }

    public final void d(long j16, long j17, long j18, boolean z16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(j16, j17, j18);
        if (z16) {
            if ((j16 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(j16 == 1253 ? 1523L : 0L, j17, j18);
            }
        }
    }
}
