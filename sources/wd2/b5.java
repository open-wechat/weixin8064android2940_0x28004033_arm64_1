package wd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a21;

/* loaded from: classes.dex */
public final class b5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f390805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f390806e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f390805d = hVar;
        this.f390806e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b5(this.f390805d, continuation, this.f390806e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b5 b5Var = (b5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f390806e.f292782d = (a21) ((m82.i) this.f390805d).f303345b;
        return oh5.f0.f319900a;
    }
}
