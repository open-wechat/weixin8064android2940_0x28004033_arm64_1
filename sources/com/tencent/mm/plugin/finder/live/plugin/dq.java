package com.tencent.mm.plugin.finder.live.plugin;

import wq4.a72;

/* loaded from: classes3.dex */
public final class dq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq(nr nrVar) {
        super(0);
        this.f106434d = nrVar;
    }

    @Override // di5.a
    public Object invoke() {
        nr nrVar = this.f106434d;
        a72 a72Var = nrVar.f107614p1;
        if (a72Var != null) {
            od2.f4 f4Var = nrVar.L;
            if (f4Var != null) {
                f4Var.x(a72Var);
            }
        } else {
            to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
            nr.A1(nrVar, ((Number) c0Var.C3().f319907d).floatValue(), ((Number) c0Var.C3().f319908e).floatValue());
        }
        return oh5.f0.f319900a;
    }
}
