package com.tencent.mm.plugin.finder.live.ui.at;

import rg0.j1;
import zk5.k0;

/* loaded from: classes.dex */
public final class b extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f109348d;

    public b(String groupId) {
        kotlin.jvm.internal.o.g(groupId, "groupId");
        this.f109348d = groupId;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    @Override // qb3.f
    public int getPriority() {
        return 0;
    }

    @Override // qb3.f
    public void onCreate() {
        ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(this.f109348d);
    }
}
