package dz0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f217495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Exception f217496e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(di5.l lVar, Exception exc, Continuation continuation) {
        super(2, continuation);
        this.f217495d = lVar;
        this.f217496e = exc;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w9(this.f217495d, this.f217496e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w9 w9Var = (w9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Result.Companion companion = Result.INSTANCE;
        this.f217495d.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(this.f217496e))));
        return oh5.f0.f319900a;
    }
}
