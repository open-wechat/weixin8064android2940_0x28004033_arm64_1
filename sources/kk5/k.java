package kk5;

import java.util.Collection;
import java.util.List;

/* loaded from: classes14.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f291173d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(1);
        this.f291173d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h supertypes = (h) obj;
        kotlin.jvm.internal.o.g(supertypes, "supertypes");
        l lVar = this.f291173d;
        ((ti5.b2) lVar.e()).getClass();
        Collection superTypes = supertypes.f291158a;
        kotlin.jvm.internal.o.g(superTypes, "superTypes");
        boolean zIsEmpty = superTypes.isEmpty();
        Collection collection = superTypes;
        if (zIsEmpty) {
            o0 o0VarD = lVar.d();
            Collection collectionC = o0VarD != null ? ph5.b0.c(o0VarD) : null;
            if (collectionC == null) {
                collectionC = ph5.p0.f327427d;
            }
            collection = collectionC;
        }
        List listQ0 = collection instanceof List ? (List) collection : null;
        if (listQ0 == null) {
            listQ0 = ph5.n0.Q0(collection);
        }
        List listG = lVar.g(listQ0);
        kotlin.jvm.internal.o.g(listG, "<set-?>");
        supertypes.f291159b = listG;
        return oh5.f0.f319900a;
    }
}
