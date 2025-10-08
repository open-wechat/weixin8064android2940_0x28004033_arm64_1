package dz0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f217558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Exception f217559e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(di5.l lVar, Exception exc, Continuation continuation) {
        super(2, continuation);
        this.f217558d = lVar;
        this.f217559e = exc;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z9(this.f217558d, this.f217559e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z9 z9Var = (z9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Result.Companion companion = Result.INSTANCE;
        this.f217558d.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(this.f217559e))));
        return oh5.f0.f319900a;
    }
}
