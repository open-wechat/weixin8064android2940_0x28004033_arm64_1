package rf3;

import java.util.List;
import pb3.r0;
import pb3.s0;

/* loaded from: classes.dex */
public final class j extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f344949d;

    /* renamed from: e, reason: collision with root package name */
    public final List f344950e;

    /* renamed from: f, reason: collision with root package name */
    public h f344951f;

    public j(boolean z16, List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f344949d = z16;
        this.f344950e = dataList;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        boolean z16 = this.f344949d;
        List list = this.f344950e;
        int size = z16 ? list.size() : Math.min(9, list.size() + 1);
        r0 r0Var = s0.f326480a;
        return r0Var.a(scope, r0Var.b(size, request, new i(this)));
    }
}
