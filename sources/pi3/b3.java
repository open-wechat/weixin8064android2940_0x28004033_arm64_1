package pi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f327538d;

    /* renamed from: e */
    public final /* synthetic */ e3 f327539e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(e3 e3Var, Continuation continuation) {
        super(2, continuation);
        this.f327539e = e3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b3(this.f327539e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((b3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f327538d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e3 e3Var = this.f327539e;
            kotlinx.coroutines.flow.e3 e3VarB = kotlinx.coroutines.flow.l.b(e3Var.C().f335958m);
            a3 a3Var = new a3(e3Var);
            this.f327538d = 1;
            if (((kotlinx.coroutines.flow.k2) e3VarB).a(a3Var, this) == aVar) {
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
