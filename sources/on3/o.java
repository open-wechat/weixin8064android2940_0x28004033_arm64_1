package on3;

import oh5.f0;

/* loaded from: classes10.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xm3.p f321137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(xm3.p pVar) {
        super(1);
        this.f321137d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm3.n nVar;
        j jVar = (j) obj;
        if (jVar != null) {
            oh5.g gVar = qn3.d.f338224a;
            xm3.p pVar = this.f321137d;
            String strValueOf = String.valueOf(pVar.f425357b);
            qn3.a aVar = new qn3.a();
            xm3.o oVar = jVar.f321130a;
            String str = (oVar == null || (nVar = oVar.f425354o) == null) ? null : nVar.f425339a;
            if (str == null) {
                str = "";
            }
            aVar.f338216a = str;
            String str2 = pVar.f425367l;
            aVar.f338217b = str2 != null ? str2 : "";
            boolean z16 = true;
            aVar.f338218c = 1;
            if (strValueOf != null && strValueOf.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                qn3.d.f338225b.put(strValueOf, aVar);
            }
        }
        return f0.f319900a;
    }
}
