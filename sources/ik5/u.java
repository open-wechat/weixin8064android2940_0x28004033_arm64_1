package ik5;

import java.util.Iterator;
import java.util.List;
import ti5.x1;

/* loaded from: classes14.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f270764d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar) {
        super(0);
        this.f270764d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        x xVar = this.f270764d;
        if (xVar.f270773q.h()) {
            wj5.g gVar = new wj5.g(xVar, x1.f364928a, false);
            gVar.C0(xVar.k());
            return gVar;
        }
        List list = xVar.f270767h.f312228v;
        kotlin.jvm.internal.o.f(list, "getConstructorList(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!pj5.f.f327817n.c(((nj5.r) next).f312279g).booleanValue()) {
                break;
            }
        }
        nj5.r rVar = (nj5.r) next;
        if (rVar != null) {
            return xVar.f270774r.f248048i.d(rVar, true);
        }
        return null;
    }
}
