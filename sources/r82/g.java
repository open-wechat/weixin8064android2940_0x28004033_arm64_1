package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.p2;

/* loaded from: classes.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f343200e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f343200e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f343200e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343199d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q qVar = this.f343200e;
            kotlinx.coroutines.flow.h2 h2Var = ((ae2.j) qVar.business(ae2.j.class)).f2643f;
            f fVar = new f(qVar);
            this.f343199d = 1;
            p2 p2Var = (p2) h2Var;
            p2Var.getClass();
            if (p2.k(p2Var, fVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
