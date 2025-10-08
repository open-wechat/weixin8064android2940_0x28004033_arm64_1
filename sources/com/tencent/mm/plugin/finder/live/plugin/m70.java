package com.tencent.mm.plugin.finder.live.plugin;

import wq4.up2;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class m70 extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ y70 f107413b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m70(y70 y70Var, Class cls) {
        super(cls);
        this.f107413b = y70Var;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        up2 result = (up2) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        y70 y70Var = this.f107413b;
        sf2.j5 j5Var = ((zd2.c6) y70Var.S0().a(zd2.c6.class)).f443668w;
        ym2 ym2Var = (ym2) result.getCustom(0);
        if (!(j5Var instanceof qd2.k0) || ym2Var == null) {
            return;
        }
        qd2.k0 k0Var = (qd2.k0) j5Var;
        if (kotlin.jvm.internal.o.b(ym2Var.getString(1), k0Var.f335600x)) {
            k0Var.f335598v = ym2Var;
            y70Var.A1(k0Var);
        }
    }
}
