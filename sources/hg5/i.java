package hg5;

import gg5.o0;
import gg5.v0;

/* loaded from: classes6.dex */
public class i extends v0 {

    /* renamed from: f */
    public final /* synthetic */ j f261520f;

    public i(j jVar) {
        this.f261520f = jVar;
    }

    @Override // gg5.v0
    public Object d(Object[] objArr) {
        o0 o0Var;
        j jVar = this.f261520f;
        jVar.f261524d.f211261k = System.currentTimeMillis();
        h hVar = jVar.f261522b;
        if (hVar == null || (o0Var = jVar.f261523c) == null) {
            return -1;
        }
        return Integer.valueOf(hVar.s(o0Var));
    }

    @Override // gg5.v0
    public void g(Object obj) {
        Integer num = (Integer) obj;
        j jVar = this.f261520f;
        jVar.f261524d.f211262l = System.currentTimeMillis();
        int iIntValue = num.intValue();
        dg5.n nVar = jVar.f261524d;
        nVar.f211260j = iIntValue;
        int iIntValue2 = num.intValue();
        h hVar = jVar.f261522b;
        t tVar = jVar.f261521a;
        if (iIntValue2 == 0) {
            nVar.f211251a = 0;
            dg5.o.b(nVar);
            tVar.l(hVar.m(), 0);
        } else {
            nVar.f211251a = -3;
            dg5.o.b(nVar);
            tVar.l(hVar.m(), -2);
        }
    }
}
