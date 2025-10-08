package se2;

import com.tencent.mm.sdk.platformtools.m2;
import qe2.z2;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n f355007d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar) {
        super(1);
        this.f355007d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        tr1 tr1Var;
        tr1 tr1Var2;
        tr1 tr1Var3;
        tr1 it = (tr1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        n nVar = this.f355007d;
        xd2.x xVar = ((z2) nVar.P0(z2.class)).f336339m;
        Integer numValueOf = xVar != null ? Integer.valueOf(xVar.f422775a) : null;
        String string = it.getString(0);
        xd2.x xVar2 = ((z2) nVar.P0(z2.class)).f336339m;
        String string2 = (xVar2 == null || (tr1Var3 = xVar2.f422778d) == null) ? null : tr1Var3.getString(0);
        mm1 mm1Var = ((z2) nVar.P0(z2.class)).f336341o;
        m2.j(nVar.B, "computingAnimCallback,localStatus:" + numValueOf + ", callbakcId:" + string + ",recordId:" + ((mm1Var == null || (tr1Var2 = (tr1) mm1Var.getCustom(1)) == null) ? null : tr1Var2.getString(0)) + ",localId id:" + string2, null);
        if (numValueOf != null && numValueOf.intValue() == 2) {
            xd2.x xVar3 = ((z2) nVar.P0(z2.class)).f336339m;
            if (xVar3 != null && (tr1Var = xVar3.f422778d) != null) {
                it = tr1Var;
            }
            n.y1(nVar, it);
        }
        nVar.t1(new c(nVar));
        return oh5.f0.f319900a;
    }
}
