package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430436d;

    /* renamed from: e */
    public final /* synthetic */ e4 f430437e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(e4 e4Var, Continuation continuation) {
        super(2, continuation);
        this.f430437e = e4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d4(this.f430437e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430436d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = this.f430437e.f430512m;
            if (q2Var != null) {
                this.f430436d = 1;
                if (kotlinx.coroutines.u2.d(q2Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (th0.q.Q1 == null) {
            th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
        }
        th0.q qVar = th0.q.Q1;
        kotlin.jvm.internal.o.d(qVar);
        qVar.W0(ph5.p0.f327427d);
        return oh5.f0.f319900a;
    }
}
