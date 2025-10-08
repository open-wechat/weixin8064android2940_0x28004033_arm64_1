package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class f10 implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k20 f111740a;

    public f10(k20 k20Var) {
        this.f111740a = k20Var;
    }

    @Override // j11.z0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "onAppBrandProcessDied", null);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111740a.f112264c;
        zd2.v0 v0Var = iVar != null ? (zd2.v0) iVar.P0(zd2.v0.class) : null;
        if (v0Var == null) {
            return;
        }
        v0Var.B2 = false;
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "onAppBrandPreconditionErrors", null);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111740a.f112264c;
        zd2.v0 v0Var = iVar != null ? (zd2.v0) iVar.P0(zd2.v0.class) : null;
        if (v0Var == null) {
            return;
        }
        v0Var.B2 = false;
    }

    @Override // j11.z0
    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "onTriggerHalfScreenShare", null);
    }

    @Override // j11.z0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "onAppBrandUIEnter", null);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111740a.f112264c;
        zd2.v0 v0Var = iVar != null ? (zd2.v0) iVar.P0(zd2.v0.class) : null;
        if (v0Var != null) {
            v0Var.B2 = true;
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var2 != null) {
            v0Var2.E1 = true;
        }
        zd2.v0 v0Var3 = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var3 == null) {
            return;
        }
        v0Var3.J5(false);
    }

    @Override // j11.z0
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "onAppBrandUIExit:%b", Boolean.valueOf(z16));
        k20 k20Var = this.f111740a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = k20Var.f112264c;
        zd2.v0 v0Var = iVar != null ? (zd2.v0) iVar.P0(zd2.v0.class) : null;
        if (v0Var != null) {
            v0Var.B2 = false;
        }
        k20Var.N = null;
    }
}
