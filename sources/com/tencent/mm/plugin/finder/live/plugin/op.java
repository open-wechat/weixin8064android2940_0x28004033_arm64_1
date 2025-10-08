package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class op extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107748d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op(nr nrVar) {
        super(0);
        this.f107748d = nrVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zD = com.tencent.mm.plugin.finder.assist.n3.f96932a.d();
        nr nrVar = this.f107748d;
        if (zD) {
            to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
            nr.u1(nrVar, ((Number) c0Var.C3().f319907d).floatValue(), ((Number) c0Var.C3().f319908e).floatValue());
        } else {
            nr.w1(nrVar);
        }
        return oh5.f0.f319900a;
    }
}
