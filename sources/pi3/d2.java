package pi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f327548d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f327549e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f327549e = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d2(this.f327549e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((d2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f327548d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f327549e;
            kotlinx.coroutines.flow.e3 e3VarB = kotlinx.coroutines.flow.l.b(q2Var.E().f335959n);
            c2 c2Var = new c2(q2Var);
            this.f327548d = 1;
            if (((kotlinx.coroutines.flow.k2) e3VarB).a(c2Var, this) == aVar) {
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
