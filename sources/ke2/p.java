package ke2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f288903e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f288903e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f288903e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288902d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x xVar = this.f288903e;
            h2 h2Var = xVar.f288944w.f443775f;
            o oVar = new o(xVar);
            this.f288902d = 1;
            p2 p2Var = (p2) h2Var;
            p2Var.getClass();
            if (p2.k(p2Var, oVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
