package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.o32;

/* loaded from: classes3.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f334184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f334185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f334184d = hVar;
        this.f334185e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b4(this.f334184d, continuation, this.f334185e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b4 b4Var = (b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f334185e.f292782d = (o32) ((m82.i) this.f334184d).f303345b;
        return oh5.f0.f319900a;
    }
}
