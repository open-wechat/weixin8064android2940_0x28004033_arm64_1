package b92;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes14.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f13272d;

    /* renamed from: e */
    public final /* synthetic */ k0 f13273e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f13273e = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f13273e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13272d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k0 k0Var = this.f13273e;
            kotlinx.coroutines.flow.j jVarE = k0Var.f13302d.e();
            if (!(jVarE instanceof kotlinx.coroutines.flow.j)) {
                jVarE = null;
            }
            if (jVarE != null) {
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.flow.j jVarM = kotlinx.coroutines.flow.l.m(jVarE, kotlinx.coroutines.internal.b0.f293133a);
                if (jVarM != null) {
                    d0 d0Var = new d0(k0Var);
                    this.f13272d = 1;
                    if (jVarM.a(d0Var, this) == aVar) {
                        return aVar;
                    }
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
