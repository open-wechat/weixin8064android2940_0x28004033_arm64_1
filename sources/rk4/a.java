package rk4;

import di5.p;
import e80.g1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f346787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f346788e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Continuation continuation, g1 g1Var, Continuation continuation2) {
        super(2, continuation2);
        this.f346787d = continuation;
        this.f346788e = g1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f346787d, this.f346788e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Result.Companion companion = Result.INSTANCE;
        this.f346787d.resumeWith(Result.m311constructorimpl(this.f346788e));
        return f0.f319900a;
    }
}
