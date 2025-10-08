package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import java.util.HashMap;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q0 f114062d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var) {
        super(0);
        this.f114062d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f114062d;
        q0Var.f114071i = false;
        n00.o oVar = (n00.o) bv4.n0.c(n00.o.class);
        HashMap map = new HashMap();
        map.put("select", Boolean.FALSE);
        ((qq2.h0) oVar).Ra("TabSelectStateChange", map);
        androidx.lifecycle.b0 b0Var = q0Var.f114068f;
        b0Var.f(androidx.lifecycle.m.ON_PAUSE);
        b0Var.f(androidx.lifecycle.m.ON_STOP);
        return oh5.f0.f319900a;
    }
}
