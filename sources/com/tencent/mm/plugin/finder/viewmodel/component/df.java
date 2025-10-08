package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class df extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f126103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jf f126104e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(m82.h hVar, Continuation continuation, jf jfVar) {
        super(2, continuation);
        this.f126103d = hVar;
        this.f126104e = jfVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new df(this.f126103d, continuation, this.f126104e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        df dfVar = (df) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dfVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f126104e.f126770f = System.currentTimeMillis();
        return oh5.f0.f319900a;
    }
}
