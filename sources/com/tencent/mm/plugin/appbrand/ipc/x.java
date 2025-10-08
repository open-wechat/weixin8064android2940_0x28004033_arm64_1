package com.tencent.mm.plugin.appbrand.ipc;

import com.tencent.mm.plugin.appbrand.utils.n2;

/* loaded from: classes8.dex */
public final class x implements com.tencent.mm.ipcinvoker.r, c65.a {

    /* renamed from: d, reason: collision with root package name */
    public di5.a f74026d;

    /* renamed from: e, reason: collision with root package name */
    public c65.b f74027e;

    public x(di5.a block, c65.b bVar) {
        kotlin.jvm.internal.o.g(block, "block");
        this.f74026d = block;
        this.f74027e = bVar;
        if (bVar != null) {
            bVar.keep(this);
        }
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        di5.a aVar = this.f74026d;
        if (aVar != null) {
            aVar.invoke();
        }
        dead();
    }

    @Override // c65.a
    public void dead() {
        this.f74026d = null;
        c65.b bVar = this.f74027e;
        n2 n2Var = bVar instanceof n2 ? (n2) bVar : null;
        if (n2Var != null) {
            n2Var.Z3(this);
        }
        this.f74027e = null;
    }
}
