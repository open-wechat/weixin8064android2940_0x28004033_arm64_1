package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f426635e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f426636f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(e1 e1Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f426635e = e1Var;
        this.f426636f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f426635e, this.f426636f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426634d;
        e1 e1Var = this.f426635e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f426634d = 1;
            e1Var.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            e1Var.f426316a.B0(new g0(nVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        e1Var.f(zBooleanValue ? d0.f426278d : d0.f426280f);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        p0 p0Var = new p0(this.f426636f, zBooleanValue, e1Var, null);
        this.f426634d = 2;
        if (kotlinx.coroutines.l.g(f3Var, p0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
