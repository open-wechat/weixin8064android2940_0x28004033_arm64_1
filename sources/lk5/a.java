package lk5;

import kk5.b2;

/* loaded from: classes14.dex */
public abstract class a {
    public static b2 a(boolean z16, boolean z17, d dVar, j jVar, l lVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        boolean z18 = z17;
        if ((i16 & 4) != 0) {
            dVar = w.f298643a;
        }
        d typeSystemContext = dVar;
        if ((i16 & 8) != 0) {
            jVar = h.f298618a;
        }
        j kotlinTypePreparator = jVar;
        if ((i16 & 16) != 0) {
            lVar = k.f298619a;
        }
        l kotlinTypeRefiner = lVar;
        kotlin.jvm.internal.o.g(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.o.g(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new b2(z16, z18, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
