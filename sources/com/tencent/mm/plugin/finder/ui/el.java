package com.tencent.mm.plugin.finder.ui;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class el extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ViewBindUIC f121435d;

    /* renamed from: e */
    public final /* synthetic */ List f121436e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el(ViewBindUIC viewBindUIC, List list, Continuation continuation) {
        super(2, continuation);
        this.f121435d = viewBindUIC;
        this.f121436e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new el(this.f121435d, this.f121436e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        el elVar = (el) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        elVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ViewBindUIC viewBindUIC = this.f121435d;
        viewBindUIC.f121176e.clear();
        viewBindUIC.f121176e.addAll(this.f121436e);
        viewBindUIC.f121177f.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
