package pb3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f326474d;

    /* renamed from: e */
    public final /* synthetic */ h2 f326475e;

    /* renamed from: f */
    public final /* synthetic */ qb3.d f326476f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(h2 h2Var, qb3.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f326475e = h2Var;
        this.f326476f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f326475e, this.f326476f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326474d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f326474d = 1;
            if (this.f326475e.emit(this.f326476f, this) == aVar) {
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
