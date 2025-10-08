package cj5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ti5.l2;

/* loaded from: classes14.dex */
public final class e0 {
    public e0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(ti5.b superDescriptor, ti5.b subDescriptor) {
        kotlin.jvm.internal.o.g(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.o.g(subDescriptor, "subDescriptor");
        if ((subDescriptor instanceof ej5.h) && (superDescriptor instanceof ti5.n0)) {
            ej5.h hVar = (ej5.h) subDescriptor;
            hVar.V().size();
            ti5.n0 n0Var = (ti5.n0) superDescriptor;
            n0Var.V().size();
            List listV = ((wi5.j0) hVar.a()).V();
            kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
            List listV2 = n0Var.a().V();
            kotlin.jvm.internal.o.f(listV2, "getValueParameters(...)");
            Iterator it = ((ArrayList) ph5.n0.X0(listV, listV2)).iterator();
            while (it.hasNext()) {
                oh5.l lVar = (oh5.l) it.next();
                l2 l2Var = (l2) lVar.f319907d;
                l2 l2Var2 = (l2) lVar.f319908e;
                kotlin.jvm.internal.o.d(l2Var);
                boolean z16 = b((ti5.n0) subDescriptor, l2Var) instanceof lj5.e0;
                kotlin.jvm.internal.o.d(l2Var2);
                if (z16 != (b(n0Var, l2Var2) instanceof lj5.e0)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final lj5.f0 b(ti5.n0 r9, ti5.l2 r10) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj5.e0.b(ti5.n0, ti5.l2):lj5.f0");
    }
}
