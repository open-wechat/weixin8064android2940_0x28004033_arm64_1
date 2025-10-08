package j1;

/* loaded from: classes12.dex */
public final class l3 {
    public l3(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(l3 l3Var, m3 m3Var) {
        kotlinx.coroutines.flow.g3 g3Var;
        Object obj;
        o1.b bVar;
        l3Var.getClass();
        do {
            g3Var = (kotlinx.coroutines.flow.g3) a4.f275533r;
            obj = (l1.g) g3Var.getValue();
            bVar = (o1.b) obj;
            n1.d dVarB = bVar.f315888f;
            o1.a aVar = (o1.a) dVarB.get(m3Var);
            if (aVar != null) {
                int iHashCode = m3Var != null ? m3Var.hashCode() : 0;
                n1.u uVar = dVarB.f308069d;
                n1.u uVarV = uVar.v(iHashCode, m3Var, 0);
                if (uVar != uVarV) {
                    dVarB = uVarV == null ? n1.d.f308068f : new n1.d(uVarV, dVarB.f308070e - 1);
                }
                p1.b bVar2 = p1.b.f323641a;
                Object obj2 = aVar.f315883a;
                boolean z16 = obj2 != bVar2;
                Object obj3 = aVar.f315884b;
                if (z16) {
                    Object obj4 = dVarB.get(obj2);
                    kotlin.jvm.internal.o.d(obj4);
                    dVarB = dVarB.b(obj2, new o1.a(((o1.a) obj4).f315883a, obj3));
                }
                if (obj3 != bVar2) {
                    Object obj5 = dVarB.get(obj3);
                    kotlin.jvm.internal.o.d(obj5);
                    dVarB = dVarB.b(obj3, new o1.a(obj2, ((o1.a) obj5).f315884b));
                }
                Object obj6 = !(obj2 != bVar2) ? obj3 : bVar.f315886d;
                if (obj3 != bVar2) {
                    obj2 = bVar.f315887e;
                }
                bVar = new o1.b(obj6, obj2, dVarB);
            }
            if (obj == bVar) {
                return;
            }
            Object obj7 = al5.k0.f4218a;
            if (obj == null) {
                obj = obj7;
            }
        } while (!g3Var.j(obj, bVar));
    }
}
