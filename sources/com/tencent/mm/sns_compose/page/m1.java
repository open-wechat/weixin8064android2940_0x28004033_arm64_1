package com.tencent.mm.sns_compose.page;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f183054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f183055e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(u0 u0Var, Continuation continuation) {
        super(2, continuation);
        this.f183055e = u0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m1 m1Var = new m1(this.f183055e, continuation);
        m1Var.f183054d = obj;
        return m1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m1) create((iu4.t) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(!kotlin.jvm.internal.o.b(((t0) this.f183055e).f183102a.f272583d, ((iu4.t) this.f183054d).f272583d));
    }
}
