package lk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kk5.b3;
import kk5.c2;
import kk5.c3;
import kk5.d3;
import kk5.l2;
import kk5.n0;
import kk5.o0;
import kk5.r0;
import kk5.z0;

/* loaded from: classes14.dex */
public abstract class j extends kk5.m {
    public c3 a(nk5.i type) {
        c3 c3VarA;
        kotlin.jvm.internal.o.g(type, "type");
        if (!(type instanceof o0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        c3 origin = ((o0) type).z0();
        if (origin instanceof z0) {
            c3VarA = b((z0) origin);
        } else {
            if (!(origin instanceof kk5.e0)) {
                throw new oh5.j();
            }
            kk5.e0 e0Var = (kk5.e0) origin;
            z0 z0VarB = b(e0Var.f291144e);
            z0 z0VarB2 = b(e0Var.f291145f);
            c3VarA = (z0VarB == e0Var.f291144e && z0VarB2 == e0Var.f291145f) ? origin : r0.a(z0VarB, z0VarB2);
        }
        i iVar = new i(this);
        kotlin.jvm.internal.o.g(c3VarA, "<this>");
        kotlin.jvm.internal.o.g(origin, "origin");
        o0 o0VarA = b3.a(origin);
        return b3.c(c3VarA, o0VarA != null ? (o0) iVar.invoke(o0VarA) : null);
    }

    public final z0 b(z0 z0Var) {
        o0 type;
        c2 c2VarW0 = z0Var.w0();
        boolean z16 = false;
        n0 n0Var = null;
        c3VarZ0 = null;
        c3 c3VarZ0 = null;
        if (!(c2VarW0 instanceof xj5.c)) {
            if (!(c2VarW0 instanceof n0) || !z0Var.x0()) {
                return z0Var;
            }
            n0 n0Var2 = (n0) c2VarW0;
            LinkedHashSet linkedHashSet = n0Var2.f291189b;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedHashSet, 10));
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(ok5.c.j((o0) it.next()));
                z16 = true;
            }
            if (z16) {
                o0 o0Var = n0Var2.f291188a;
                o0 o0VarJ = o0Var != null ? ok5.c.j(o0Var) : null;
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                n0Var = new n0(linkedHashSet2, o0VarJ);
            }
            if (n0Var != null) {
                n0Var2 = n0Var;
            }
            return n0Var2.b();
        }
        xj5.c cVar = (xj5.c) c2VarW0;
        l2 l2Var = cVar.f424348a;
        if (!(l2Var.b() == d3.f291135g)) {
            l2Var = null;
        }
        if (l2Var != null && (type = l2Var.getType()) != null) {
            c3VarZ0 = type.z0();
        }
        c3 c3Var = c3VarZ0;
        if (cVar.f424349b == null) {
            l2 projection = cVar.f424348a;
            Collection collectionA = cVar.a();
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(collectionA, 10));
            Iterator it5 = collectionA.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((o0) it5.next()).z0());
            }
            kotlin.jvm.internal.o.g(projection, "projection");
            cVar.f424349b = new s(projection, new o(arrayList2), null, null, 8, null);
        }
        nk5.b bVar = nk5.b.f312516d;
        s sVar = cVar.f424349b;
        kotlin.jvm.internal.o.d(sVar);
        return new n(bVar, sVar, c3Var, z0Var.v0(), z0Var.x0(), false, 32, null);
    }
}
