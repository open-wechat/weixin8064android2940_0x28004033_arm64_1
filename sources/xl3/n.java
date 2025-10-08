package xl3;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends vh5.l implements p {

    /* renamed from: d */
    public int f424729d;

    /* renamed from: e */
    public final /* synthetic */ o f424730e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f424730e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f424730e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424729d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o oVar = this.f424730e;
            e3 e3Var = oVar.f424735h;
            m mVar = new m(oVar, null);
            this.f424729d = 1;
            if (kotlinx.coroutines.flow.l.e(e3Var, mVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
