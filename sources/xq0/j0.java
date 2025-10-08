package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f426444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f426445e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(di5.l lVar, oh5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f426444d = lVar;
        this.f426445e = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f426444d, this.f426445e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j0 j0Var = (j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f426444d.invoke(this.f426445e);
        return oh5.f0.f319900a;
    }
}
