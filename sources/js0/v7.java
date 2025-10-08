package js0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class v7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rr4.e f283783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sr4.a f283784e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(rr4.e eVar, sr4.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f283783d = eVar;
        this.f283784e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v7(this.f283783d, this.f283784e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v7 v7Var = (v7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f283783d.a(this.f283784e);
        return oh5.f0.f319900a;
    }
}
