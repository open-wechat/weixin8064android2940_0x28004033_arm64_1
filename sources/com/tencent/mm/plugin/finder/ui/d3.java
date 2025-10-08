package com.tencent.mm.plugin.finder.ui;

import wq4.qs2;

/* loaded from: classes9.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCreateContactUI f121369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(FinderCreateContactUI finderCreateContactUI) {
        super(3);
        this.f121369d = finderCreateContactUI;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        qs2 resp = (qs2) obj;
        String md52 = (String) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(md52, "md5");
        kotlinx.coroutines.x0 x0VarB = us4.m.b(this.f121369d);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a, null, new c3(resp, md52, iIntValue, this.f121369d, null), 2, null);
        return oh5.f0.f319900a;
    }
}
