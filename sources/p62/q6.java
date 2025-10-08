package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f325085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f325086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f325086e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q6 q6Var = new q6(this.f325086e, continuation);
        q6Var.f325085d = obj;
        return q6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q6 q6Var = (q6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f325085d;
        l8 l8Var = this.f325086e;
        l8Var.k4(true, new o6(kotlinx.coroutines.l.d(x0Var, null, null, new p6(l8Var, null), 3, null)));
        return oh5.f0.f319900a;
    }
}
