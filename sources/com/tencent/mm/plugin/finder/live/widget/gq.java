package com.tencent.mm.plugin.finder.live.widget;

import wq4.rv1;

/* loaded from: classes.dex */
public final class gq extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ iq f111919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f111920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rv1 f111921f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq(iq iqVar, int i16, rv1 rv1Var) {
        super(1);
        this.f111919d = iqVar;
        this.f111920e = i16;
        this.f111921f = rv1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rv1 it = (rv1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        iq iqVar = this.f111919d;
        String str = iqVar.U;
        StringBuilder sb6 = new StringBuilder("originSendType:");
        int i16 = this.f111920e;
        sb6.append(i16);
        sb6.append(" change send Type to: ");
        sb6.append(it.getInteger(18));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ld2.u.f(k0Var, kotlinx.coroutines.internal.b0.f293133a, null, new fq(i16, this.f111921f, iqVar, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
