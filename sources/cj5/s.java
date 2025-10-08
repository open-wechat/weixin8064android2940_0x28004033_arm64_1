package cj5;

import java.util.List;
import kk5.v2;
import ti5.r1;
import ti5.v1;

/* loaded from: classes14.dex */
public final class s implements wj5.l {
    @Override // wj5.l
    public wj5.k a(ti5.b superDescriptor, ti5.b subDescriptor, ti5.g gVar) {
        boolean z16;
        ti5.b bVarBuild;
        kotlin.jvm.internal.o.g(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.o.g(subDescriptor, "subDescriptor");
        boolean z17 = subDescriptor instanceof ej5.h;
        wj5.k kVar = wj5.k.UNKNOWN;
        if (!z17) {
            return kVar;
        }
        ej5.h hVar = (ej5.h) subDescriptor;
        if (!hVar.getTypeParameters().isEmpty()) {
            return kVar;
        }
        wj5.w wVarI = wj5.x.i(superDescriptor, subDescriptor);
        if ((wVarI != null ? wVarI.c() : null) != null) {
            return kVar;
        }
        List listV = hVar.V();
        kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
        vk5.l lVarN = vk5.d0.n(ph5.n0.H(listV), r.f24357d);
        kk5.o0 o0Var = hVar.f392355m;
        kotlin.jvm.internal.o.d(o0Var);
        vk5.l lVarS = vk5.d0.s(lVarN, o0Var);
        r1 r1Var = hVar.f392357o;
        vk5.h hVar2 = new vk5.h((vk5.i) vk5.d0.r(lVarS, ph5.c0.j(r1Var != null ? ((wi5.g) r1Var).getType() : null)));
        while (true) {
            if (!hVar2.hasNext()) {
                z16 = false;
                break;
            }
            kk5.o0 o0Var2 = (kk5.o0) hVar2.next();
            if ((o0Var2.u0().isEmpty() ^ true) && !(o0Var2.z0() instanceof hj5.k)) {
                z16 = true;
                break;
            }
        }
        if (z16 || (bVarBuild = (ti5.b) superDescriptor.d(v2.e(new hj5.i(null, 1, null)))) == null) {
            return kVar;
        }
        if (bVarBuild instanceof v1) {
            ti5.n0 n0Var = (v1) bVarBuild;
            if (!((wi5.j0) n0Var).getTypeParameters().isEmpty()) {
                bVarBuild = n0Var.M().f(ph5.p0.f327427d).build();
                kotlin.jvm.internal.o.d(bVarBuild);
            }
        }
        wj5.v vVarC = wj5.x.f392541d.n(bVarBuild, subDescriptor, false).c();
        kotlin.jvm.internal.o.f(vVarC, "getResult(...)");
        return q.f24340a[vVarC.ordinal()] == 1 ? wj5.k.OVERRIDABLE : kVar;
    }

    @Override // wj5.l
    public wj5.j b() {
        return wj5.j.SUCCESS_ONLY;
    }
}
