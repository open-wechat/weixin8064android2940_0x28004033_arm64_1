package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class lj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uj f112427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(uj ujVar, Continuation continuation) {
        super(2, continuation);
        this.f112427d = ujVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lj(this.f112427d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        lj ljVar = (lj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ljVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f112427d.f113319b.t1();
        return oh5.f0.f319900a;
    }
}
