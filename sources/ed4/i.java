package ed4;

import com.tencent.mm.modelbase.u0;
import nt0.w1;
import wq4.ep6;
import wq4.fp6;
import wq4.oh5;
import wq4.pq6;

/* loaded from: classes11.dex */
public class i extends e0 {

    /* renamed from: h */
    public final int f220552h;

    public i(int i16, long j16, String str, String str2, int i17, int i18, int i19, int i26) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ep6();
        lVar.f66575b = new fp6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipcancelinvite";
        lVar.f66577d = 171;
        lVar.f66578e = 64;
        lVar.f66579f = 1000000064;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        ep6 ep6Var = (ep6) oVarA.f66620a.f66594a;
        ep6Var.f398370e = i16;
        ep6Var.f398371f = j16;
        ep6Var.f398372g = str;
        ep6Var.f398376n = i17;
        ep6Var.f398369d = w1.s();
        ep6Var.f398374i = i26;
        pq6 pq6Var = new pq6();
        oh5 oh5Var = new oh5();
        oh5Var.c(str2);
        pq6Var.f407577d = oh5Var;
        ep6Var.f398373h = pq6Var;
        ep6Var.f398375m = System.currentTimeMillis();
        ep6Var.f398377o = i18;
        ep6Var.f398378p = i19;
        this.f220552h = i18;
    }

    @Override // ed4.e0
    public int K() {
        ep6 ep6Var = (ep6) this.f220545d.f66620a.f66594a;
        return (ep6Var.f398370e == 0 && ep6Var.f398376n == 0) ? -1 : 0;
    }

    @Override // ed4.e0
    public u0 M() {
        return new h(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 171;
    }
}
