package pi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f327601d;

    /* renamed from: e */
    public final /* synthetic */ n0 f327602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f327602e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f327602e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f327601d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n0 n0Var = this.f327602e;
            kotlinx.coroutines.flow.e3 e3VarB = kotlinx.coroutines.flow.l.b(n0Var.B().f335958m);
            i0 i0Var = new i0(n0Var);
            this.f327601d = 1;
            if (((kotlinx.coroutines.flow.k2) e3VarB).a(i0Var, this) == aVar) {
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
