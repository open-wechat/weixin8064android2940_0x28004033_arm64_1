package ri5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kk5.n2;
import kk5.r0;
import kk5.r1;
import ph5.b0;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import qi5.x;
import ti5.b2;
import ti5.c2;
import ti5.e2;
import ti5.l0;
import ti5.v0;
import wi5.z0;

/* loaded from: classes14.dex */
public final class b extends kk5.b {

    /* renamed from: c */
    public final /* synthetic */ c f346415c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(cVar.f346418h);
        this.f346415c = cVar;
    }

    @Override // kk5.l
    public Collection c() {
        List<sj5.b> listI;
        c cVar = this.f346415c;
        m mVar = cVar.f346420m;
        i iVar = i.f346427c;
        if (kotlin.jvm.internal.o.b(mVar, iVar)) {
            listI = b0.c(c.f346416r);
        } else if (kotlin.jvm.internal.o.b(mVar, j.f346428c)) {
            listI = c0.i(c.f346417s, new sj5.b(x.f337566k, iVar.a(cVar.f346421n)));
        } else {
            l lVar = l.f346430c;
            if (kotlin.jvm.internal.o.b(mVar, lVar)) {
                listI = b0.c(c.f346416r);
            } else {
                if (!kotlin.jvm.internal.o.b(mVar, k.f346429c)) {
                    int i16 = uk5.a.f373945a;
                    throw new IllegalStateException("should not be called".toString());
                }
                listI = c0.i(c.f346417s, new sj5.b(x.f337561f, lVar.a(cVar.f346421n)));
            }
        }
        v0 v0VarE = ((z0) cVar.f346419i).e();
        ArrayList arrayList = new ArrayList(d0.q(listI, 10));
        for (sj5.b bVar : listI) {
            ti5.g gVarA = l0.a(v0VarE, bVar);
            if (gVarA == null) {
                throw new IllegalStateException(("Built-in class " + bVar + " not found").toString());
            }
            List listJ0 = n0.J0(cVar.f346424q, gVarA.g().getParameters().size());
            ArrayList arrayList2 = new ArrayList(d0.q(listJ0, 10));
            Iterator it = listJ0.iterator();
            while (it.hasNext()) {
                arrayList2.add(new n2(((e2) it.next()).k()));
            }
            r1.f291205e.getClass();
            arrayList.add(r0.c(r1.f291206f, gVarA, arrayList2));
        }
        return n0.Q0(arrayList);
    }

    @Override // kk5.l
    public c2 e() {
        return b2.f364852a;
    }

    @Override // kk5.c2
    public List getParameters() {
        return this.f346415c.f346424q;
    }

    @Override // kk5.b, kk5.c2
    public ti5.j i() {
        return this.f346415c;
    }

    @Override // kk5.c2
    public boolean j() {
        return true;
    }

    @Override // kk5.b
    /* renamed from: l */
    public ti5.g i() {
        return this.f346415c;
    }

    public String toString() {
        return this.f346415c.toString();
    }
}
