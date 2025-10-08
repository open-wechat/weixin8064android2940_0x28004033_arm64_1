package com.tencent.mm.plugin.finder.view;

import wq4.rv1;
import wq4.ym2;

/* loaded from: classes2.dex */
public final class a9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f123790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(rv1 rv1Var) {
        super(1);
        this.f123790d = rv1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        wb couponCallback = (wb) obj;
        kotlin.jvm.internal.o.g(couponCallback, "couponCallback");
        ym2 ym2Var = couponCallback.f125251a;
        wq4.l1 l1Var = (wq4.l1) ym2Var.getCustom(19);
        if (l1Var != null) {
            com.tencent.mm.plugin.finder.assist.a.b(l1Var);
        }
        md2.o.d(this.f123790d, ym2Var);
        return oh5.f0.f319900a;
    }
}
