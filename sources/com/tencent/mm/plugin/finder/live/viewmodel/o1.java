package com.tencent.mm.plugin.finder.live.viewmodel;

import wq4.by2;

/* loaded from: classes7.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s1 f110836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(s1 s1Var) {
        super(1);
        this.f110836d = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qd2.k it = (qd2.k) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
        by2 by2Var = (by2) it.f335596d.getCustom(1);
        x2Var.g(5, by2Var != null ? by2Var.getString(0) : null);
        e2 e2Var = this.f110836d.f110931q;
        if (e2Var != null) {
            e2Var.b(it, true);
        }
        return oh5.f0.f319900a;
    }
}
