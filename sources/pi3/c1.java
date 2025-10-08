package pi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f327542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f327543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f327543e = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f327543e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f327542d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1 e1Var = this.f327543e;
            kotlinx.coroutines.flow.e3 e3VarB = kotlinx.coroutines.flow.l.b(e1Var.A().f335958m);
            b1 b1Var = new b1(e1Var);
            this.f327542d = 1;
            if (((kotlinx.coroutines.flow.k2) e3VarB).a(b1Var, this) == aVar) {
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
