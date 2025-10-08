package ke2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288861d;

    /* renamed from: e */
    public final /* synthetic */ k0 f288862e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f288862e = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f288862e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((f0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288861d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k0 k0Var = this.f288862e;
            e3 e3Var = ((ae2.g) k0Var.H.business(ae2.g.class)).A;
            e0 e0Var = new e0(k0Var);
            this.f288861d = 1;
            if (((g3) e3Var).a(e0Var, this) == aVar) {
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
