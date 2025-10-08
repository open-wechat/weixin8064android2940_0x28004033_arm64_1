package g1;

import f1.c5;
import f1.d5;
import f1.u1;
import j1.p4;
import j1.u2;

/* loaded from: classes12.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f234805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f234806e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(y0 y0Var, u2 u2Var) {
        super(0);
        this.f234805d = y0Var;
        this.f234806e = u2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        long jP0;
        int iIntValue;
        d5 d5Var;
        w2.k1 k1Var;
        o2.z zVar;
        d5 d5Var2;
        o2.z zVar2;
        z1.e eVar;
        long j16 = ((i3.q) this.f234806e.getValue()).f266512a;
        y0 manager = this.f234805d;
        kotlin.jvm.internal.o.g(manager, "manager");
        if (manager.j().f19282a.f388478d.length() == 0) {
            jP0 = z1.e.f441009d;
        } else {
            u1 u1Var = (u1) ((p4) manager.f234908n).getValue();
            int i16 = u1Var == null ? -1 : b1.f234792a[u1Var.ordinal()];
            if (i16 != -1) {
                if (i16 == 1 || i16 == 2) {
                    long j17 = manager.j().f19283b;
                    int i17 = w2.m1.f388579c;
                    iIntValue = (int) (j17 >> 32);
                } else {
                    if (i16 != 3) {
                        throw new oh5.j();
                    }
                    iIntValue = w2.m1.c(manager.j().f19283b);
                }
                ((c3.t) manager.f234896b).getClass();
                ji5.k kVarD = wk5.n0.D(manager.j().f19282a.f388478d);
                if (kVarD instanceof ji5.f) {
                    iIntValue = ((Number) ji5.p.h(Integer.valueOf(iIntValue), (ji5.f) kVarD)).intValue();
                } else {
                    if (kVarD.isEmpty()) {
                        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + kVarD + '.');
                    }
                    if (iIntValue < kVarD.h().intValue()) {
                        iIntValue = kVarD.h().intValue();
                    } else if (iIntValue > kVarD.g().intValue()) {
                        iIntValue = kVarD.g().intValue();
                    }
                }
                c5 c5Var = manager.f234898d;
                if (c5Var == null || (d5Var = c5Var.f224979g) == null || (k1Var = d5Var.f225005a) == null) {
                    jP0 = z1.e.f441009d;
                } else {
                    long jA = k1Var.b(iIntValue).a();
                    c5 c5Var2 = manager.f234898d;
                    if (c5Var2 == null || (zVar = c5Var2.f224978f) == null || (d5Var2 = c5Var2.f224979g) == null || (zVar2 = d5Var2.f225006b) == null || (eVar = (z1.e) ((p4) manager.f234909o).getValue()) == null) {
                        jP0 = z1.e.f441009d;
                    } else {
                        float fC = z1.e.c(((q2.c1) zVar2).p0(zVar, eVar.f441011a));
                        int iF = k1Var.f(iIntValue);
                        int iJ = k1Var.j(iF);
                        int iE = k1Var.e(iF, true);
                        boolean z16 = ((int) (manager.j().f19283b >> 32)) > w2.m1.c(manager.j().f19283b);
                        float fA = m1.a(k1Var, iJ, true, z16);
                        float fA2 = m1.a(k1Var, iE, false, z16);
                        float fE = ji5.p.e(fC, Math.min(fA, fA2), Math.max(fA, fA2));
                        jP0 = Math.abs(fC - fE) > ((float) (((int) (j16 >> 32)) / 2)) ? z1.e.f441009d : ((q2.c1) zVar).p0(zVar2, z1.f.a(fE, z1.e.d(jA)));
                    }
                }
            } else {
                jP0 = z1.e.f441009d;
            }
        }
        return new z1.e(jP0);
    }
}
