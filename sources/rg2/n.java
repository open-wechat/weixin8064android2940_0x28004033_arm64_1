package rg2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f345752d;

    /* renamed from: e */
    public /* synthetic */ Object f345753e;

    /* renamed from: f */
    public final /* synthetic */ v f345754f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v vVar, Continuation continuation) {
        super(2, continuation);
        this.f345754f = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n nVar = new n(this.f345754f, continuation);
        nVar.f345753e = obj;
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345752d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f345753e;
            m mVar = new m(16);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = kotlinx.coroutines.q2.K0;
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) f7257e.get(kotlinx.coroutines.p2.f293217d);
            v vVar = this.f345754f;
            mc2.c cVar = new mc2.c(mVar, q2Var, vVar.getActivity(), 16, vVar.f345836g);
            this.f345752d = 1;
            if (iq1.l.h(cVar, this) == aVar) {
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
