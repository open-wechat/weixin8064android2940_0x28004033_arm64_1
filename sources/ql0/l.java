package ql0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f337942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f337943e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(x xVar, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f337942d = xVar;
        this.f337943e = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f337942d, this.f337943e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f337942d.f337979t = true;
        Result.Companion companion = Result.INSTANCE;
        f0 f0Var = f0.f319900a;
        this.f337943e.resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
