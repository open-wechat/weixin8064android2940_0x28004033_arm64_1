package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282642e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282642e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i7(this.f282642e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282641d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z7 z7Var = this.f282642e;
            kotlinx.coroutines.q2 q2Var = z7Var.f283115u;
            this.f282641d = 1;
            if (z7.a(z7Var, q2Var, "SwitchingFilterJob", this) == aVar) {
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
