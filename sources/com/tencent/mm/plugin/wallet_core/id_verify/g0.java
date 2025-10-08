package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes7.dex */
public final class g0 implements jj0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f169358a;

    public g0(di5.l lVar) {
        this.f169358a = lVar;
    }

    @Override // jj0.c
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RealnameVerifySelectGuardianUI", "failed to load icon, send without thumb", null);
        this.f169358a.invoke(null);
    }

    @Override // jj0.c
    public void b(rj0.i resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        tj0.f fVarA = resp.a();
        this.f169358a.invoke(fVarA != null ? fVarA.a() : null);
        fVarA.close();
    }
}
