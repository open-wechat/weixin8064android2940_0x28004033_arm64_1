package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f343210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f343211e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f343211e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f343211e, continuation);
        hVar.f343210d = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f343210d;
        q qVar = this.f343211e;
        q2 q2Var = qVar.f343291t;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        qVar.f343291t = kotlinx.coroutines.l.d(x0Var, null, null, new g(qVar, null), 3, null);
        return oh5.f0.f319900a;
    }
}
