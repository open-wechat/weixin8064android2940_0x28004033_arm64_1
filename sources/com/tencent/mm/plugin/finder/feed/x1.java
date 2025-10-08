package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;
import wq4.al2;

/* loaded from: classes2.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b2 f105183d;

    /* renamed from: e */
    public final /* synthetic */ al2 f105184e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(b2 b2Var, al2 al2Var) {
        super(1);
        this.f105183d = b2Var;
        this.f105184e = al2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c75.j it = (c75.j) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (((Number) a20.f118939a.d0().p()).intValue() == 1) {
            n1 n1VarE = this.f105183d.e();
            n1VarE.f102687h.c(it, this.f105184e);
        }
        return oh5.f0.f319900a;
    }
}
