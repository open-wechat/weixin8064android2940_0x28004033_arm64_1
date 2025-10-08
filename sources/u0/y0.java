package u0;

import j1.d5;

/* loaded from: classes12.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a1 f368678d;

    /* renamed from: e */
    public final /* synthetic */ long f368679e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(a1 a1Var, long j16) {
        super(1);
        this.f368678d = a1Var;
        this.f368679e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iOrdinal;
        long jA;
        d0 it = (d0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        long j16 = this.f368679e;
        a1 a1Var = this.f368678d;
        a1Var.getClass();
        if (a1Var.f368557i == null) {
            jA = i3.m.f266505b;
        } else {
            d5 d5Var = a1Var.f368556h;
            if (d5Var.getValue() == null || kotlin.jvm.internal.o.b(a1Var.f368557i, d5Var.getValue()) || (iOrdinal = it.ordinal()) == 0 || iOrdinal == 1) {
                jA = i3.m.f266505b;
            } else {
                if (iOrdinal != 2) {
                    throw new oh5.j();
                }
                r rVar = (r) a1Var.f368555g.getValue();
                if (rVar != null) {
                    long j17 = ((i3.q) rVar.f368654b.invoke(new i3.q(j16))).f266512a;
                    Object value = d5Var.getValue();
                    kotlin.jvm.internal.o.d(value);
                    i3.s sVar = i3.s.Ltr;
                    long jA2 = ((v1.g) ((v1.d) value)).a(j16, j17, sVar);
                    v1.d dVar = a1Var.f368557i;
                    kotlin.jvm.internal.o.d(dVar);
                    long jA3 = ((v1.g) dVar).a(j16, j17, sVar);
                    jA = i3.n.a(((int) (jA2 >> 32)) - ((int) (jA3 >> 32)), i3.m.b(jA2) - i3.m.b(jA3));
                } else {
                    jA = i3.m.f266505b;
                }
            }
        }
        return new i3.m(jA);
    }
}
