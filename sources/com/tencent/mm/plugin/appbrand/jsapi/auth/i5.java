package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public final class i5 implements v4 {

    /* renamed from: a */
    public final /* synthetic */ v4 f75126a;

    /* renamed from: b */
    public final /* synthetic */ j5 f75127b;

    public i5(v4 v4Var, j5 j5Var) {
        this.f75126a = v4Var;
        this.f75127b = j5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.v4
    public void a() {
        v4 v4Var = this.f75126a;
        if (v4Var != null) {
            v4Var.a();
        }
        this.f75127b.g(true);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.v4
    public void b(String plateNo) {
        kotlin.jvm.internal.o.g(plateNo, "plateNo");
        v4 v4Var = this.f75126a;
        if (v4Var != null) {
            v4Var.b(plateNo);
        }
        this.f75127b.g(true);
    }
}
