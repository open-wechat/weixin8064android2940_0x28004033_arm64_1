package qb3;

import java.util.List;
import pb3.r0;
import pb3.s0;

/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: d, reason: collision with root package name */
    public final List f335207d;

    public h(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f335207d = dataList;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        r0 r0Var = s0.f326480a;
        return r0Var.a(scope, r0Var.b(this.f335207d.size(), request, new g(this)));
    }
}
