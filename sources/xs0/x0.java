package xs0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f427488d;

    /* renamed from: e */
    public final /* synthetic */ b2 f427489e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(b2 b2Var, Continuation continuation) {
        super(2, continuation);
        this.f427489e = b2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f427489e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f427488d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f427488d = 1;
            if (this.f427489e.I3(this) == aVar) {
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
