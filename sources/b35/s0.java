package b35;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f11815d;

    /* renamed from: e */
    public final /* synthetic */ t0 f11816e;

    /* renamed from: f */
    public final /* synthetic */ fs2.u f11817f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, fs2.u uVar, Continuation continuation) {
        super(2, continuation);
        this.f11816e = t0Var;
        this.f11817f = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f11816e, this.f11817f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11815d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h2 h2Var = this.f11816e.f11819d;
            this.f11815d = 1;
            if (h2Var.emit(this.f11817f, this) == aVar) {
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
