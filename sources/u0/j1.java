package u0;

/* loaded from: classes12.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f368601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f368602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(m1 m1Var, long j16) {
        super(1);
        this.f368601d = m1Var;
        this.f368602e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l lVar;
        di5.l lVar2;
        d0 it = (d0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m1 m1Var = this.f368601d;
        m1Var.getClass();
        i1 i1Var = (i1) m1Var.f368625e.getValue();
        long j16 = this.f368602e;
        long j17 = (i1Var == null || (lVar2 = i1Var.f368596a) == null) ? i3.m.f266505b : ((i3.m) lVar2.invoke(new i3.q(j16))).f266507a;
        i1 i1Var2 = (i1) m1Var.f368626f.getValue();
        long j18 = (i1Var2 == null || (lVar = i1Var2.f368596a) == null) ? i3.m.f266505b : ((i3.m) lVar.invoke(new i3.q(j16))).f266507a;
        int iOrdinal = it.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                j17 = i3.m.f266505b;
            } else {
                if (iOrdinal != 2) {
                    throw new oh5.j();
                }
                j17 = j18;
            }
        }
        return new i3.m(j17);
    }
}
