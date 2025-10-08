package cj5;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import ti5.n1;
import ti5.o1;
import ti5.v1;

/* loaded from: classes14.dex */
public abstract class a1 {
    public static final String a(ti5.d callableMemberDescriptor) {
        kotlin.jvm.internal.o.g(callableMemberDescriptor, "callableMemberDescriptor");
        ti5.d dVarB = qi5.o.A(callableMemberDescriptor) ? b(callableMemberDescriptor) : null;
        if (dVarB == null) {
            return null;
        }
        ti5.d dVarL = ak5.f.l(dVarB);
        if (dVarL instanceof o1) {
            qi5.o.A(dVarL);
            ti5.d dVarB2 = ak5.f.b(ak5.f.l(dVarL), false, m.f24314d, 1, null);
            if (dVarB2 == null) {
                return null;
            }
            Map map = k.f24305a;
            sj5.g gVar = (sj5.g) k.f24305a.get(ak5.f.g(dVarB2));
            if (gVar != null) {
                return gVar.h();
            }
            return null;
        }
        if (!(dVarL instanceof v1)) {
            return null;
        }
        int i16 = g.f24280m;
        Map map2 = g1.f24290j;
        String strB = lj5.w0.b((v1) dVarL);
        sj5.g gVar2 = strB == null ? null : (sj5.g) ((LinkedHashMap) map2).get(strB);
        if (gVar2 != null) {
            return gVar2.h();
        }
        return null;
    }

    public static final ti5.d b(ti5.d dVar) {
        kotlin.jvm.internal.o.g(dVar, "<this>");
        c1 c1Var = g1.f24281a;
        if (!((ArrayList) g1.f24291k).contains(dVar.getName())) {
            Map map = k.f24305a;
            if (!k.f24308d.contains(ak5.f.l(dVar).getName())) {
                return null;
            }
        }
        if (dVar instanceof o1 ? true : dVar instanceof n1) {
            return ak5.f.b(dVar, false, x0.f24375d, 1, null);
        }
        if (dVar instanceof v1) {
            return ak5.f.b(dVar, false, y0.f24376d, 1, null);
        }
        return null;
    }

    public static final ti5.d c(ti5.d dVar) {
        kotlin.jvm.internal.o.g(dVar, "<this>");
        ti5.d dVarB = b(dVar);
        if (dVarB != null) {
            return dVarB;
        }
        j jVar = j.f24303m;
        sj5.g name = dVar.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        if (jVar.b(name)) {
            return ak5.f.b(dVar, false, z0.f24380d, 1, null);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x014a, code lost:
    
        if (r6 == null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x014c, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x014d, code lost:
    
        if (r0 == false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0154, code lost:
    
        return !qi5.o.A(r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean d(ti5.g r12, ti5.b r13) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj5.a1.d(ti5.g, ti5.b):boolean");
    }
}
