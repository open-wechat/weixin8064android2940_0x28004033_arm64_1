package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282443e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a7(this.f282443e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282442d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var = this.f282443e.f283115u;
            if (q2Var == null) {
                return null;
            }
            z7 z7Var = this.f282443e;
            this.f282442d = 1;
            if (z7.a(z7Var, q2Var, "SwitchingMusicJob", this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
