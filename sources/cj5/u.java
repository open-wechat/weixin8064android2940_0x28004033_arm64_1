package cj5;

import ti5.o1;

/* loaded from: classes14.dex */
public final class u implements wj5.l {
    @Override // wj5.l
    public wj5.k a(ti5.b superDescriptor, ti5.b subDescriptor, ti5.g gVar) {
        kotlin.jvm.internal.o.g(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.o.g(subDescriptor, "subDescriptor");
        boolean z16 = subDescriptor instanceof o1;
        wj5.k kVar = wj5.k.UNKNOWN;
        if (!z16 || !(superDescriptor instanceof o1)) {
            return kVar;
        }
        o1 o1Var = (o1) subDescriptor;
        o1 o1Var2 = (o1) superDescriptor;
        return !kotlin.jvm.internal.o.b(o1Var.getName(), o1Var2.getName()) ? kVar : (gj5.e.a(o1Var) && gj5.e.a(o1Var2)) ? wj5.k.OVERRIDABLE : (gj5.e.a(o1Var) || gj5.e.a(o1Var2)) ? wj5.k.INCOMPATIBLE : kVar;
    }

    @Override // wj5.l
    public wj5.j b() {
        return wj5.j.BOTH;
    }
}
