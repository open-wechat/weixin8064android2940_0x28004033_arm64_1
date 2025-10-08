package vj5;

import java.util.List;
import ti5.d1;
import ti5.e2;
import wi5.z0;

/* loaded from: classes14.dex */
public final class d implements e {

    /* renamed from: a */
    public static final d f383583a = new d();

    @Override // vj5.e
    public String a(ti5.j classifier, s renderer) {
        kotlin.jvm.internal.o.g(classifier, "classifier");
        kotlin.jvm.internal.o.g(renderer, "renderer");
        return b(classifier);
    }

    public final String b(ti5.j jVar) {
        String strB;
        sj5.g name = jVar.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        String strA = p0.a(name);
        if (jVar instanceof e2) {
            return strA;
        }
        ti5.m mVarE = jVar.e();
        kotlin.jvm.internal.o.f(mVarE, "getContainingDeclaration(...)");
        if (mVarE instanceof ti5.g) {
            strB = b((ti5.j) mVarE);
        } else if (mVarE instanceof d1) {
            sj5.e eVarI = ((z0) ((d1) mVarE)).f392461h.i();
            kotlin.jvm.internal.o.f(eVarI, "toUnsafe(...)");
            List listF = eVarI.f();
            kotlin.jvm.internal.o.f(listF, "pathSegments(...)");
            strB = p0.b(listF);
        } else {
            strB = null;
        }
        if (strB == null || kotlin.jvm.internal.o.b(strB, "")) {
            return strA;
        }
        return strB + '.' + strA;
    }
}
