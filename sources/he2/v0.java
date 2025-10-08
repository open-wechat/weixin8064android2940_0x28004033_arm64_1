package he2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;

/* loaded from: classes3.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f260900d;

    /* renamed from: e */
    public final /* synthetic */ x0 f260901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f260901e = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f260901e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f260900d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f260900d = 1;
            if (j1.b(4000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f260901e.d();
        return oh5.f0.f319900a;
    }
}
