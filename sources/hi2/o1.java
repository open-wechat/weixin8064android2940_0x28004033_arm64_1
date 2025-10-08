package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;

/* loaded from: classes2.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f261865d;

    /* renamed from: e */
    public final /* synthetic */ p1 f261866e;

    /* renamed from: f */
    public final /* synthetic */ v1 f261867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(p1 p1Var, v1 v1Var, Continuation continuation) {
        super(2, continuation);
        this.f261866e = p1Var;
        this.f261867f = v1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o1(this.f261866e, this.f261867f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261865d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h2 h2Var = this.f261866e.f261871b;
            this.f261865d = 1;
            if (((p2) h2Var).emit(this.f261867f, this) == aVar) {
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
