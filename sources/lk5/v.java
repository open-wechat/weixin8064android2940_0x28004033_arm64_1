package lk5;

import kk5.b2;
import kk5.c3;
import kk5.o0;

/* loaded from: classes14.dex */
public final class v implements u {

    /* renamed from: c */
    public final l f298640c;

    /* renamed from: d */
    public final j f298641d;

    /* renamed from: e */
    public final wj5.x f298642e;

    public v(l kotlinTypeRefiner, j kotlinTypePreparator, int i16, kotlin.jvm.internal.i iVar) {
        int i17 = i16 & 2;
        h hVar = h.f298618a;
        kotlinTypePreparator = i17 != 0 ? hVar : kotlinTypePreparator;
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.o.g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f298640c = kotlinTypeRefiner;
        this.f298641d = kotlinTypePreparator;
        this.f298642e = new wj5.x(wj5.x.f392542e, kotlinTypeRefiner, hVar, null);
    }

    public boolean a(o0 a16, o0 b16) {
        kotlin.jvm.internal.o.g(a16, "a");
        kotlin.jvm.internal.o.g(b16, "b");
        b2 b2VarA = a.a(false, false, null, this.f298641d, this.f298640c, 6, null);
        c3 a17 = a16.z0();
        c3 b17 = b16.z0();
        kotlin.jvm.internal.o.g(a17, "a");
        kotlin.jvm.internal.o.g(b17, "b");
        return kk5.g.f291153a.e(b2VarA, a17, b17);
    }

    public boolean b(o0 subtype, o0 supertype) {
        kotlin.jvm.internal.o.g(subtype, "subtype");
        kotlin.jvm.internal.o.g(supertype, "supertype");
        b2 b2VarA = a.a(true, false, null, this.f298641d, this.f298640c, 6, null);
        c3 subType = subtype.z0();
        c3 superType = supertype.z0();
        kotlin.jvm.internal.o.g(subType, "subType");
        kotlin.jvm.internal.o.g(superType, "superType");
        return kk5.g.i(kk5.g.f291153a, b2VarA, subType, superType, false, 8, null);
    }
}
