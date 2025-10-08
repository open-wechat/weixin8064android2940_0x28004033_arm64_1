package com.tencent.mm.plugin.emoji.model;

/* loaded from: classes10.dex */
public abstract class f extends a {

    /* renamed from: d, reason: collision with root package name */
    public boolean f92156d;

    /* renamed from: e, reason: collision with root package name */
    public g f92157e;

    public f(boolean z16) {
        this.f92156d = z16;
        this.f92157e = new g(z16);
    }

    @Override // dq.t0
    public dq.k0 a() {
        return new g(this.f92156d);
    }

    @Override // dq.t0
    public dq.k0 b() {
        return this.f92157e;
    }

    @Override // dq.t0
    public void f(dq.k0 k0Var) {
        g gVar = (g) k0Var;
        kotlin.jvm.internal.o.g(gVar, "<set-?>");
        this.f92157e = gVar;
    }

    @Override // com.tencent.mm.plugin.emoji.model.a
    public void i(boolean z16) {
        this.f92156d = z16;
    }
}
