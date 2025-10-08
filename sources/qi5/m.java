package qi5;

import wi5.o0;
import wi5.x0;

/* loaded from: classes14.dex */
public class m implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f337495d;

    public m(o oVar) {
        this.f337495d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g gVar = (sj5.g) obj;
        x0 x0VarL = this.f337495d.l();
        sj5.c cVar = x.f337566k;
        dk5.s sVar = ((o0) x0VarL.T(cVar)).f392394m;
        if (sVar == null) {
            o.a(11);
            throw null;
        }
        ti5.j jVarA = ((dk5.a) sVar).a(gVar, bj5.d.f16551d);
        if (jVarA == null) {
            throw new AssertionError("Built-in class " + cVar.c(gVar) + " is not found");
        }
        if (jVarA instanceof ti5.g) {
            return (ti5.g) jVarA;
        }
        throw new AssertionError("Must be a class descriptor " + gVar + ", but was " + jVarA);
    }
}
