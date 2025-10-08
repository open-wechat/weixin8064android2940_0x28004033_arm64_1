package com.tencent.mm.plugin.finder.live.widget;

import wq4.a72;

/* loaded from: classes3.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f113250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f113251e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(z0 z0Var, boolean z16) {
        super(0);
        this.f113250d = z0Var;
        this.f113251e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        z0 z0Var = this.f113250d;
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j(z0Var.U(), "get cache valid", null);
        a72 a72Var = z0Var.L;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (a72Var != null) {
            z0Var.Y(a72Var);
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            boolean z16 = this.f113251e;
            if (z16) {
                z0Var.I.a();
            }
            to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
            z0.Q(z0Var, ((Number) c0Var.C3().f319907d).floatValue(), ((Number) c0Var.C3().f319908e).floatValue(), z16);
        }
        return f0Var2;
    }
}
