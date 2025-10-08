package lj5;

/* loaded from: classes14.dex */
public abstract class m {
    public static final u0 a(nj5.u0 proto, pj5.g nameResolver, pj5.k typeTable, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        uj5.u propertySignature = qj5.r.f337690d;
        kotlin.jvm.internal.o.f(propertySignature, "propertySignature");
        qj5.j jVar = (qj5.j) pj5.i.a(proto, propertySignature);
        if (jVar == null) {
            return null;
        }
        if (z16) {
            rj5.d dVarB = rj5.j.f346674a.b(proto, nameResolver, typeTable, z18);
            if (dVarB == null) {
                return null;
            }
            return u0.f298483b.a(dVarB);
        }
        if (z17) {
            if ((jVar.f337642e & 2) == 2) {
                qj5.g gVar = jVar.f337644g;
                kotlin.jvm.internal.o.f(gVar, "getSyntheticMethod(...)");
                String name = nameResolver.getString(gVar.f337629f);
                String desc = nameResolver.getString(gVar.f337630g);
                kotlin.jvm.internal.o.g(name, "name");
                kotlin.jvm.internal.o.g(desc, "desc");
                return new u0(name.concat(desc), null);
            }
        }
        return null;
    }

    public static /* synthetic */ u0 b(nj5.u0 u0Var, pj5.g gVar, pj5.k kVar, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        boolean z19 = (i16 & 8) != 0 ? false : z16;
        boolean z26 = (i16 & 16) != 0 ? false : z17;
        if ((i16 & 32) != 0) {
            z18 = true;
        }
        return a(u0Var, gVar, kVar, z19, z26, z18);
    }
}
