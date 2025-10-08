package b92;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f13217d;

    /* renamed from: e */
    public final /* synthetic */ k0 f13218e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f13218e = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f13218e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13217d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k0 k0Var = this.f13218e;
            kotlinx.coroutines.flow.j jVarK = k0Var.f13302d.k();
            if (jVarK != null) {
                z zVar = new z(k0Var);
                this.f13217d = 1;
                if (jVarK.a(zVar, this) == aVar) {
                    return aVar;
                }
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
