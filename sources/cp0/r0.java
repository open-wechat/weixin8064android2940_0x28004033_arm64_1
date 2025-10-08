package cp0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205003e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f205003e = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f205003e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205002d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t6 t6Var = t6.f205049e;
            this.f205002d = 1;
            if (i1.e4(this.f205003e, t6Var, this) == aVar) {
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
