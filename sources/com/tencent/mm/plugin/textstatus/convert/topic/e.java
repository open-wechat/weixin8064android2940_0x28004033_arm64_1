package com.tencent.mm.plugin.textstatus.convert.topic;

import java.util.List;

/* loaded from: classes.dex */
public final class e extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final List f163368d;

    public e(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f163368d = list;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        zk5.k0 k0Var = new zk5.k0();
        dVar.f335204c.addAll(this.f163368d);
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }
}
