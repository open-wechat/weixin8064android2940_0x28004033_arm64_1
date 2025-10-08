package ej5;

import dk5.s;
import gj5.m1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kk5.o0;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.d0;
import ph5.n0;
import ti5.l2;
import ti5.x1;
import wi5.s1;
import wi5.v;
import wi5.w;

/* loaded from: classes14.dex */
public abstract class k {
    public static final List a(Collection newValueParameterTypes, Collection oldValueParameters, ti5.b newOwner) {
        o.g(newValueParameterTypes, "newValueParameterTypes");
        o.g(oldValueParameters, "oldValueParameters");
        o.g(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List listX0 = n0.X0(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(d0.q(listX0, 10));
        for (Iterator it = listX0.iterator(); it.hasNext(); it = it) {
            l lVar = (l) it.next();
            o0 o0Var = (o0) lVar.f319907d;
            ui5.a aVar = (l2) lVar.f319908e;
            int i16 = ((s1) aVar).f392417i;
            ui5.k annotations = ((ui5.b) aVar).getAnnotations();
            sj5.g name = ((v) aVar).getName();
            o.f(name, "getName(...)");
            s1 s1Var = (s1) aVar;
            boolean zS0 = s1Var.s0();
            boolean z16 = s1Var.f392419n;
            boolean z17 = s1Var.f392420o;
            o0 o0VarG = s1Var.f392421p != null ? ak5.f.j(newOwner).h().g(o0Var) : null;
            x1 source = ((w) aVar).getSource();
            o.f(source, "getSource(...)");
            arrayList.add(new s1(newOwner, null, i16, annotations, name, o0Var, zS0, z16, z17, o0VarG, source));
        }
        return arrayList;
    }

    public static final m1 b(ti5.g gVar) {
        ti5.g gVar2;
        o.g(gVar, "<this>");
        int i16 = ak5.f.f4105a;
        Iterator it = gVar.k().w0().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                gVar2 = null;
                break;
            }
            o0 o0Var = (o0) it.next();
            if (!qi5.o.y(o0Var)) {
                ti5.j jVarI = o0Var.w0().i();
                int i17 = wj5.i.f392520a;
                if (wj5.i.o(jVarI, ti5.h.f364884d) || wj5.i.o(jVarI, ti5.h.f364886f)) {
                    o.e(jVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    gVar2 = (ti5.g) jVarI;
                    break;
                }
            }
        }
        if (gVar2 == null) {
            return null;
        }
        s sVarM0 = gVar2.m0();
        m1 m1Var = sVarM0 instanceof m1 ? (m1) sVarM0 : null;
        return m1Var == null ? b(gVar2) : m1Var;
    }
}
