package ke2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k72.r0 f288907e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(k72.r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f288907e = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f288907e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288906d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f288906d = 1;
            obj = this.f288907e.R3(null, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
