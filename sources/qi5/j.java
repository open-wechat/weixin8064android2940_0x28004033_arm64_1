package qi5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.l2;
import kk5.o0;
import kk5.r0;
import kk5.s1;
import kk5.z0;
import ph5.b1;
import ph5.c0;
import ph5.c1;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import ph5.q0;

/* loaded from: classes14.dex */
public abstract class j {
    public static final int a(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        ui5.c cVarA = o0Var.getAnnotations().a(w.f337547r);
        if (cVarA == null) {
            return 0;
        }
        yj5.g gVar = (yj5.g) c1.g(cVarA.c(), x.f337560e);
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((yj5.o) gVar).f437457a).intValue();
    }

    public static final z0 b(o builtIns, ui5.k kVar, o0 o0Var, List contextReceiverTypes, List parameterTypes, List list, o0 returnType, boolean z16) {
        ti5.g gVarK;
        sj5.g gVar;
        ui5.k annotations = kVar;
        kotlin.jvm.internal.o.g(builtIns, "builtIns");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(contextReceiverTypes, "contextReceiverTypes");
        kotlin.jvm.internal.o.g(parameterTypes, "parameterTypes");
        kotlin.jvm.internal.o.g(returnType, "returnType");
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (o0Var != null ? 1 : 0) + 1);
        ArrayList arrayList2 = new ArrayList(d0.q(contextReceiverTypes, 10));
        Iterator it = contextReceiverTypes.iterator();
        while (it.hasNext()) {
            arrayList2.add(ok5.c.a((o0) it.next()));
        }
        arrayList.addAll(arrayList2);
        tk5.a.a(arrayList, o0Var != null ? ok5.c.a(o0Var) : null);
        Iterator it5 = parameterTypes.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it5.hasNext();
            ui5.k lVar = ui5.i.f373303a;
            if (!zHasNext) {
                arrayList.add(ok5.c.a(returnType));
                int size = parameterTypes.size() + contextReceiverTypes.size() + (o0Var == null ? 0 : 1);
                if (z16) {
                    gVarK = builtIns.w(size);
                } else {
                    sj5.g gVar2 = x.f337556a;
                    gVarK = builtIns.k("Function" + size);
                }
                kotlin.jvm.internal.o.d(gVarK);
                if (o0Var != null) {
                    sj5.c cVar = w.f337546q;
                    if (!annotations.A(cVar)) {
                        List listQ0 = n0.q0(annotations, new ui5.o(builtIns, cVar, q0.f327432d, false));
                        annotations = ((ArrayList) listQ0).isEmpty() ? lVar : new ui5.l(listQ0);
                    }
                }
                if (!contextReceiverTypes.isEmpty()) {
                    int size2 = contextReceiverTypes.size();
                    sj5.c cVar2 = w.f337547r;
                    if (annotations.A(cVar2)) {
                        lVar = annotations;
                    } else {
                        List listQ02 = n0.q0(annotations, new ui5.o(builtIns, cVar2, b1.d(new oh5.l(x.f337560e, new yj5.o(size2))), false));
                        if (!((ArrayList) listQ02).isEmpty()) {
                            lVar = new ui5.l(listQ02);
                        }
                    }
                    annotations = lVar;
                }
                return r0.c(s1.b(annotations), gVarK, arrayList);
            }
            Object next = it5.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            o0 o0VarK = (o0) next;
            if (list == null || (gVar = (sj5.g) list.get(i16)) == null || gVar.f356878e) {
                gVar = null;
            }
            if (gVar != null) {
                sj5.c cVar3 = w.f337548s;
                sj5.g gVar3 = x.f337559d;
                String strH = gVar.h();
                kotlin.jvm.internal.o.f(strH, "asString(...)");
                List listQ03 = n0.q0(o0VarK.getAnnotations(), new ui5.o(builtIns, cVar3, b1.d(new oh5.l(gVar3, new yj5.b0(strH))), false));
                if (!((ArrayList) listQ03).isEmpty()) {
                    lVar = new ui5.l(listQ03);
                }
                o0VarK = ok5.c.k(o0VarK, lVar);
            }
            arrayList.add(ok5.c.a(o0VarK));
            i16 = i17;
        }
    }

    public static final sj5.g c(o0 o0Var) {
        String str;
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        ui5.c cVarA = o0Var.getAnnotations().a(w.f337548s);
        if (cVarA == null) {
            return null;
        }
        Object objY0 = n0.y0(cVarA.c().values());
        yj5.b0 b0Var = objY0 instanceof yj5.b0 ? (yj5.b0) objY0 : null;
        if (b0Var != null && (str = (String) b0Var.f437457a) != null) {
            if (!sj5.g.l(str)) {
                str = null;
            }
            if (str != null) {
                return sj5.g.k(str);
            }
        }
        return null;
    }

    public static final List d(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        h(o0Var);
        int iA = a(o0Var);
        if (iA == 0) {
            return p0.f327427d;
        }
        List listSubList = o0Var.u0().subList(0, iA);
        ArrayList arrayList = new ArrayList(d0.q(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            o0 type = ((l2) it.next()).getType();
            kotlin.jvm.internal.o.f(type, "getType(...)");
            arrayList.add(type);
        }
        return arrayList;
    }

    public static final ri5.m e(ti5.m mVar) {
        kotlin.jvm.internal.o.g(mVar, "<this>");
        if (!(mVar instanceof ti5.g) || !o.L(mVar)) {
            return null;
        }
        sj5.e eVarH = ak5.f.h(mVar);
        if (!eVarH.e() || eVarH.d()) {
            return null;
        }
        ri5.o oVar = ri5.o.f346435b;
        sj5.c cVarE = eVarH.h().e();
        kotlin.jvm.internal.o.f(cVarE, "parent(...)");
        String strH = eVarH.g().h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        oVar.getClass();
        ri5.n nVarA = oVar.a(cVarE, strH);
        if (nVarA != null) {
            return nVarA.f346433a;
        }
        return null;
    }

    public static final o0 f(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        h(o0Var);
        if (o0Var.getAnnotations().a(w.f337546q) != null) {
            return ((l2) o0Var.u0().get(a(o0Var))).getType();
        }
        return null;
    }

    public static final List g(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        h(o0Var);
        List listU0 = o0Var.u0();
        int iA = a(o0Var);
        int i16 = 0;
        if (h(o0Var)) {
            if (o0Var.getAnnotations().a(w.f337546q) != null) {
                i16 = 1;
            }
        }
        return listU0.subList(iA + i16, listU0.size() - 1);
    }

    public static final boolean h(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        ti5.j jVarI = o0Var.w0().i();
        if (jVarI == null) {
            return false;
        }
        ri5.m mVarE = e(jVarI);
        return kotlin.jvm.internal.o.b(mVarE, ri5.i.f346427c) || kotlin.jvm.internal.o.b(mVarE, ri5.l.f346430c);
    }

    public static final boolean i(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        ti5.j jVarI = o0Var.w0().i();
        return kotlin.jvm.internal.o.b(jVarI != null ? e(jVarI) : null, ri5.l.f346430c);
    }
}
