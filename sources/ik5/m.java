package ik5;

import gk5.t0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import nj5.u0;
import ph5.q1;
import ti5.o1;
import ti5.v1;

/* loaded from: classes14.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f270739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f270739d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        gk5.t tVar;
        n nVar = this.f270739d;
        nVar.getClass();
        HashSet hashSet = new HashSet();
        x xVar = nVar.f270746d;
        Iterator it = xVar.f270776t.a().iterator();
        while (it.hasNext()) {
            for (ti5.m mVar : dk5.v.a(((kk5.o0) it.next()).U(), null, null, 3, null)) {
                if ((mVar instanceof v1) || (mVar instanceof o1)) {
                    hashSet.add(mVar.getName());
                }
            }
        }
        nj5.o oVar = xVar.f270767h;
        List list = oVar.f312229w;
        kotlin.jvm.internal.o.f(list, "getFunctionList(...)");
        Iterator it5 = list.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            tVar = xVar.f270774r;
            if (!zHasNext) {
                break;
            }
            hashSet.add(t0.b(tVar.f248041b, ((nj5.j0) it5.next()).f312103i));
        }
        List list2 = oVar.f312230x;
        kotlin.jvm.internal.o.f(list2, "getPropertyList(...)");
        Iterator it6 = list2.iterator();
        while (it6.hasNext()) {
            hashSet.add(t0.b(tVar.f248041b, ((u0) it6.next()).f312339i));
        }
        return q1.g(hashSet, hashSet);
    }
}
