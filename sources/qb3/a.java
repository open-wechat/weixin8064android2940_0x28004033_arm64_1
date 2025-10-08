package qb3;

import kotlinx.coroutines.flow.r;
import zk5.k0;

/* loaded from: classes.dex */
public abstract class a implements f {
    public f b(f dataSource) {
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        return new n(this, dataSource);
    }

    @Override // qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        d dVar = new d(request);
        k0 k0Var = new k0();
        k0Var.g(dVar);
        return new r(k0Var);
    }
}
