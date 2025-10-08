package com.tencent.mm.feature.performance.adpf;

import com.tencent.matrix.lifecycle.ImmutableMultiSourceStatefulOwner;

/* loaded from: classes10.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f63445d = new a1();

    public a1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = com.tencent.matrix.lifecycle.u0.f34314a;
        com.tencent.matrix.lifecycle.t0 t0Var = com.tencent.matrix.lifecycle.t0.f34313d;
        k2 k2Var = IAdpfState.Companion;
        return new ImmutableMultiSourceStatefulOwner(t0Var, k2Var.e(IAdpfState.STATE_COMPOSITE_ON_VIPS), k2Var.e(IAdpfState.STATE_COMPOSITE_RESTRICTED));
    }
}
