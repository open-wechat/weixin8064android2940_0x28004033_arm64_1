package fl3;

import java.util.List;

/* loaded from: classes.dex */
public final class f extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final List f231351d;

    public f(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f231351d = dataList;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        pb3.r0 r0Var = pb3.s0.f326480a;
        return r0Var.a(scope, r0Var.b(this.f231351d.size(), request, new e(this)));
    }
}
