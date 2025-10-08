package com.tencent.mm.plugin.finder.view;

import wq4.rv1;
import wq4.ym2;

/* loaded from: classes2.dex */
public final class e9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ di5.a f124112d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(di5.a aVar) {
        super(1);
        this.f124112d = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ym2 ci6 = (ym2) obj;
        kotlin.jvm.internal.o.g(ci6, "ci");
        wq4.l1 l1Var = (wq4.l1) ci6.getCustom(19);
        if (l1Var != null) {
            com.tencent.mm.plugin.finder.assist.a.b(l1Var);
        }
        md2.o.d((rv1) this.f124112d.invoke(), ci6);
        return oh5.f0.f319900a;
    }
}
