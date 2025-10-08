package n6;

import j1.r4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.flow.e2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f309095d;

    /* renamed from: e */
    public /* synthetic */ Object f309096e;

    /* renamed from: f */
    public final /* synthetic */ s f309097f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, Continuation continuation) {
        super(2, continuation);
        this.f309097f = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q qVar = new q(this.f309097f, continuation);
        qVar.f309096e = obj;
        return qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f309095d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f309096e;
            h0 h0Var = new h0();
            s sVar = this.f309097f;
            e2 e2Var = new e2(r4.f(new m(sVar)), r4.f(new n(sVar)), o.f309091n);
            p pVar = new p(h0Var, sVar, x0Var);
            this.f309095d = 1;
            if (e2Var.a(pVar, this) == aVar) {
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
