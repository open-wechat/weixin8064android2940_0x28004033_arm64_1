package o01;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.u6;

/* loaded from: classes.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f315803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u6 f315804e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(di5.l lVar, u6 u6Var, Continuation continuation) {
        super(2, continuation);
        this.f315803d = lVar;
        this.f315804e = u6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f315803d, this.f315804e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f315803d.invoke(this.f315804e.f411365d);
        return oh5.f0.f319900a;
    }
}
