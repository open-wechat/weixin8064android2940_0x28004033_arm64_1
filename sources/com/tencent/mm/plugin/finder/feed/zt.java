package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import wq4.tr0;

/* loaded from: classes2.dex */
public final class zt extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ju f105466d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt(ju juVar) {
        super(1);
        this.f105466d = juVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.getPullType() != 2) {
            tr0 tr0Var = (tr0) ((com.tencent.mm.plugin.finder.feed.model.q8) it).f102422a;
            ju juVar = this.f105466d;
            juVar.f101278o = tr0Var;
            juVar.e();
        }
        return oh5.f0.f319900a;
    }
}
