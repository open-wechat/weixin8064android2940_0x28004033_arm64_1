package j35;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f276582d;

    /* renamed from: e */
    public final /* synthetic */ v f276583e;

    /* renamed from: f */
    public final /* synthetic */ fs2.u f276584f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, fs2.u uVar, Continuation continuation) {
        super(2, continuation);
        this.f276583e = vVar;
        this.f276584f = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f276583e, this.f276584f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f276582d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h2 h2Var = this.f276583e.f276585d;
            this.f276582d = 1;
            if (h2Var.emit(this.f276584f, this) == aVar) {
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
