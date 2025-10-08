package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class k implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201596d;

    public k(m0 m0Var) {
        this.f201596d = m0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        long j16 = ((wa5.g) obj).f390240a;
        m0 m0Var = this.f201596d;
        if (!wa5.g.a(m0Var.f201627m, j16)) {
            m0Var.f201627m = j16;
            m0Var.f201616b.a(new k0(m0Var, j16));
            m0Var.f("contentSizeChanged");
        }
        return oh5.f0.f319900a;
    }
}
