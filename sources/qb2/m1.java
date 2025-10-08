package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.c81;

/* loaded from: classes3.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f334623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f334624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f334623d = hVar;
        this.f334624e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f334623d, continuation, this.f334624e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m1 m1Var = (m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f334624e.f292782d = (c81) ((m82.i) this.f334623d).f303345b;
        return oh5.f0.f319900a;
    }
}
