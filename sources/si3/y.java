package si3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f356652d;

    /* renamed from: e */
    public final /* synthetic */ n0 f356653e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356653e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f356653e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356652d;
        n0 n0Var = this.f356653e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.p0 p0Var = n0Var.f356595f;
            if (p0Var != null) {
                this.f356652d = 1;
                obj = zj0.p0.K(p0Var, false, this, 1, null);
                if (obj == aVar) {
                    return aVar;
                }
            }
            n0Var.f356612z = true;
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        n0Var.f356612z = true;
        return oh5.f0.f319900a;
    }
}
