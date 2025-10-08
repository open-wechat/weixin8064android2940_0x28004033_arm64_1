package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f343155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343156e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343156e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d1 d1Var = new d1(this.f343156e, continuation);
        d1Var.f343155d = obj;
        return d1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d1 d1Var = (d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f343155d;
        o2 o2Var = this.f343156e;
        o2Var.f343266J = kotlinx.coroutines.l.d(x0Var, null, null, new c1(o2Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
