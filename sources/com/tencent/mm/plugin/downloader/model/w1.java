package com.tencent.mm.plugin.downloader.model;

/* loaded from: classes9.dex */
public class w1 implements rs1.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91827a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ os1.a f91828b;

    public w1(hx.z1 z1Var, os1.a aVar) {
        this.f91827a = z1Var;
        this.f91828b = aVar;
    }

    @Override // rs1.k
    public void a() {
        hx.z1 z1Var = this.f91827a;
        if (z1Var != null) {
            z1Var.a("", j1.b("pause"));
        }
    }

    @Override // rs1.k
    public void b() {
        hx.z1 z1Var = this.f91827a;
        if (z1Var != null) {
            j1.g(this.f91828b, false, false, false, null);
            z1Var.a("", j1.b("resume"));
        }
    }

    @Override // rs1.k
    public void c() {
        hx.z1 z1Var = this.f91827a;
        if (z1Var != null) {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            r0 r0VarI = r0.i();
            os1.a aVar = this.f91828b;
            r0VarI.t(aVar.field_downloadId);
            ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
            String str = aVar.field_appId;
            ((ss1.q) sVar).getClass();
            com.tencent.mm.plugin.downloader_app.model.r0.e(str);
            z1Var.a("", j1.b("cancelTask"));
        }
    }

    @Override // rs1.k
    public void d() {
        hx.z1 z1Var = this.f91827a;
        if (z1Var != null) {
            z1Var.a("", j1.b("pause"));
        }
    }
}
