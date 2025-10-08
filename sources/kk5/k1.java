package kk5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class k1 {
    public k1(kotlin.jvm.internal.i iVar) {
    }

    public final l1 a(l1 l1Var, ti5.d2 typeAliasDescriptor, List arguments) {
        kotlin.jvm.internal.o.g(typeAliasDescriptor, "typeAliasDescriptor");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        List parameters = ((wi5.l) typeAliasDescriptor).f392377n.getParameters();
        kotlin.jvm.internal.o.f(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(parameters, 10));
        Iterator it = parameters.iterator();
        while (it.hasNext()) {
            arrayList.add(((ti5.e2) it.next()).a());
        }
        return new l1(l1Var, typeAliasDescriptor, arguments, ph5.c1.o(ph5.n0.X0(arrayList, arguments)), null);
    }
}
