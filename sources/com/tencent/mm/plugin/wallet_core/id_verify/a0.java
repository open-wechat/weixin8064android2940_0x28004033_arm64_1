package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes7.dex */
public final class a0 implements jj0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jj0.c f169312a;

    public a0(jj0.c cVar) {
        this.f169312a = cVar;
    }

    @Override // jj0.b
    public void a() {
        ah0.v.V(new z(this.f169312a));
    }

    @Override // jj0.b
    public void b(rj0.i resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new y(this.f169312a, resp));
    }
}
