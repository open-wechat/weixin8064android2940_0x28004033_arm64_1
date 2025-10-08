package ml3;

import java.util.List;
import pb3.r0;
import pb3.s0;

/* loaded from: classes.dex */
public final class b extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final List f305793d;

    public b(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f305793d = dataList;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        r0 r0Var = s0.f326480a;
        return r0Var.a(scope, r0Var.b(this.f305793d.size(), request, new a(this)));
    }
}
