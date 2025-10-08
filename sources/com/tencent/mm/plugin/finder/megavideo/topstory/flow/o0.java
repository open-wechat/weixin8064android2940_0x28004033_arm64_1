package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import java.util.HashMap;

/* loaded from: classes12.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ int f114047d;

    /* renamed from: e */
    public final /* synthetic */ q0 f114048e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(int i16, q0 q0Var) {
        super(0);
        this.f114047d = i16;
        this.f114048e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f114047d == 0 ? 2 : 1;
        n00.o oVar = (n00.o) bv4.n0.c(n00.o.class);
        HashMap map = new HashMap();
        map.put("select", Boolean.TRUE);
        map.put("enterType", Integer.valueOf(i16));
        ((qq2.h0) oVar).Ra("TabSelectStateChange", map);
        q0 q0Var = this.f114048e;
        if (!q0Var.f114071i) {
            q0Var.f114071i = true;
            boolean z16 = q0Var.f114067e;
            androidx.lifecycle.b0 b0Var = q0Var.f114068f;
            if (!z16) {
                b0Var.f(androidx.lifecycle.m.ON_CREATE);
                q0Var.f114067e = true;
            }
            b0Var.f(androidx.lifecycle.m.ON_START);
            b0Var.f(androidx.lifecycle.m.ON_RESUME);
        }
        return oh5.f0.f319900a;
    }
}
