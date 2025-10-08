package ke2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import zd2.f5;

/* loaded from: classes9.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288869d;

    /* renamed from: e */
    public final /* synthetic */ k0 f288870e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f288870e = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f288870e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((h0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288869d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k0 k0Var = this.f288870e;
            i2 i2Var = ((f5) k0Var.H.business(f5.class)).f443776g;
            g0 g0Var = new g0(k0Var);
            this.f288869d = 1;
            if (((g3) i2Var).a(g0Var, this) == aVar) {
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
