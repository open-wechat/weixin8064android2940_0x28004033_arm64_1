package com.tencent.mm.plugin.appbrand.page;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class xd extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ p5 f82174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(p5 p5Var, Continuation continuation) {
        super(2, continuation);
        this.f82174d = p5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xd(this.f82174d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xd) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return this.f82174d.L.g();
    }
}
