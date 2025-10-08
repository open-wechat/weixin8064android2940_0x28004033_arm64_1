package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class wv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cw f432103e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv(cw cwVar, Continuation continuation) {
        super(2, continuation);
        this.f432103e = cwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wv(this.f432103e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((wv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432102d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cw cwVar = this.f432103e;
            kotlinx.coroutines.flow.h2 h2Var = cwVar.f430417s;
            vv vvVar = new vv(cwVar);
            this.f432102d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, vvVar, this) == aVar) {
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
