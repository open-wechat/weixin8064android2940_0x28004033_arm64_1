package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f109061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(n0 n0Var, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f109061d = n0Var;
        this.f109062e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f109061d;
        zd2.h hVarU1 = n0Var.u1();
        kotlin.jvm.internal.h0 h0Var = this.f109062e;
        if (hVarU1 != null) {
            hVarU1.setOnVideoComplete(new v(n0Var, h0Var));
        }
        zd2.h hVarU12 = n0Var.u1();
        if (hVarU12 != null) {
            hVarU12.setOnVideoError(new w(n0Var, h0Var));
        }
        zd2.h hVarU13 = n0Var.u1();
        if (hVarU13 != null) {
            hVarU13.setOnFirstFrameRendered(new x(n0Var));
        }
        return oh5.f0.f319900a;
    }
}
