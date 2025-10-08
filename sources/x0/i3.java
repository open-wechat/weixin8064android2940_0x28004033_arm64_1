package x0;

/* loaded from: classes12.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m3 f418785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f418786e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(m3 m3Var, p2 p2Var) {
        super(1);
        this.f418785d = m3Var;
        this.f418786e = p2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((z1.e) obj).f441011a;
        p2 p2Var = this.f418786e;
        m3 m3Var = this.f418785d;
        long jA = m3Var.a(p2Var, m3Var.f418868b ? z1.e.g(j16, -1.0f) : j16, null, 2);
        if (m3Var.f418868b) {
            jA = z1.e.g(jA, -1.0f);
        }
        return new z1.e(z1.e.e(j16, jA));
    }
}
