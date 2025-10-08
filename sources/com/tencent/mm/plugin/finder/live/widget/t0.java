package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f113172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f113173e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(z0 z0Var, boolean z16) {
        super(0);
        this.f113172d = z0Var;
        this.f113173e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        z0 z0Var = this.f113172d;
        z0Var.getClass();
        z0Var.L = null;
        com.tencent.mm.sdk.platformtools.m2.j(z0Var.U(), "get cache cacheInvalid", null);
        kotlinx.coroutines.x0 x0Var = z0Var.f113740J;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new s0(this.f113173e, z0Var, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
