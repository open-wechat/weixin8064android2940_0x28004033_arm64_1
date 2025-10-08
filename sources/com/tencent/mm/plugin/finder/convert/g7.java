package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97841d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(c75.s0 s0Var) {
        super(0);
        this.f97841d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
        Context context = this.f97841d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((vf2.k) gVar).fa(context, new Intent());
        return oh5.f0.f319900a;
    }
}
