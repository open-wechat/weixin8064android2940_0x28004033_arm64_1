package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418996d;

    /* renamed from: e */
    public /* synthetic */ Object f418997e;

    /* renamed from: f */
    public final /* synthetic */ w1 f418998f;

    /* renamed from: g */
    public final /* synthetic */ di5.p f418999g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(w1 w1Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f418998f = w1Var;
        this.f418999g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v1 v1Var = new v1(this.f418998f, this.f418999g, continuation);
        v1Var.f418997e = obj;
        return v1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v1) create((u0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418996d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u0 u0Var = (u0) this.f418997e;
            w1 w1Var = this.f418998f;
            w1Var.f419008b = u0Var;
            this.f418996d = 1;
            if (this.f418999g.invoke(w1Var, this) == aVar) {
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
