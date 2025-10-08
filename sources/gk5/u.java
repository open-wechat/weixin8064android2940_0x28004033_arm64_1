package gk5;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class u implements j {

    /* renamed from: a, reason: collision with root package name */
    public final ti5.e1 f248049a;

    public u(ti5.e1 packageFragmentProvider) {
        kotlin.jvm.internal.o.g(packageFragmentProvider, "packageFragmentProvider");
        this.f248049a = packageFragmentProvider;
    }

    @Override // gk5.j
    public i a(sj5.b classId) {
        i iVarA;
        kotlin.jvm.internal.o.g(classId, "classId");
        sj5.c cVarH = classId.h();
        kotlin.jvm.internal.o.f(cVarH, "getPackageFqName(...)");
        Iterator it = ((ArrayList) ti5.i1.c(this.f248049a, cVarH)).iterator();
        while (it.hasNext()) {
            ti5.d1 d1Var = (ti5.d1) it.next();
            if ((d1Var instanceof v) && (iVarA = ((y) ((v) d1Var)).f248068p.a(classId)) != null) {
                return iVarA;
            }
        }
        return null;
    }
}
