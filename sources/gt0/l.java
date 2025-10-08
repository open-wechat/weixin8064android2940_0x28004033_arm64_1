package gt0;

import j1.r4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f255675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f255676e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f255676e = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f255676e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f255675d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d0 d0Var = this.f255676e;
            kotlinx.coroutines.flow.j jVarI = kotlinx.coroutines.flow.l.i(new k(r4.f(new g(d0Var))), 1);
            h hVar = new h(d0Var);
            this.f255675d = 1;
            if (((q0) jVarI).a(hVar, this) == aVar) {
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
