package com.tencent.mm.plugin.emoji.model;

/* loaded from: classes10.dex */
public abstract class d extends a {

    /* renamed from: d, reason: collision with root package name */
    public e f92151d = new e();

    @Override // dq.t0
    public dq.k0 a() {
        return new e();
    }

    @Override // dq.t0
    public dq.k0 b() {
        return this.f92151d;
    }

    @Override // dq.t0
    public void f(dq.k0 k0Var) {
        e eVar = (e) k0Var;
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        this.f92151d = eVar;
    }
}
