package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f108478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zd2.j f108479e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(n0 n0Var, zd2.j jVar) {
        super(0);
        this.f108478d = n0Var;
        this.f108479e = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f108478d;
        zd2.h hVarU1 = n0Var.u1();
        if (hVarU1 != null) {
            hVarU1.setOnProgressChange(new q(n0Var));
        }
        zd2.h hVarU12 = n0Var.u1();
        if (hVarU12 != null) {
            hVarU12.setOnFirstFrameRendered(new r(n0Var));
        }
        zd2.h hVarU13 = n0Var.u1();
        zd2.j jVar = this.f108479e;
        if (hVarU13 != null) {
            hVarU13.setOnVideoError(new s(n0Var, jVar));
        }
        zd2.h hVarU14 = n0Var.u1();
        if (hVarU14 != null) {
            hVarU14.setOnVideoComplete(new t(n0Var, jVar));
        }
        return oh5.f0.f319900a;
    }
}
