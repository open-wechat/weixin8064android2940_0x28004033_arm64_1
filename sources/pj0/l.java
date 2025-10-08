package pj0;

import java.util.Iterator;
import oh5.f0;

/* loaded from: classes7.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f327747d;

    /* renamed from: e */
    public final /* synthetic */ d f327748e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, d dVar) {
        super(0);
        this.f327747d = oVar;
        this.f327748e = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        o oVar = this.f327747d;
        Iterator it = oVar.f327757e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((d) ((q) next).f327759a).d(), this.f327748e.d())) {
                break;
            }
        }
        q qVar = (q) next;
        if (qVar != null) {
            oVar.f327757e.remove(qVar);
        }
        return f0.f319900a;
    }
}
