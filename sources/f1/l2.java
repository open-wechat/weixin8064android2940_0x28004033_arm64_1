package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f225166d;

    /* renamed from: e */
    public final /* synthetic */ l2.a0 f225167e;

    /* renamed from: f */
    public final /* synthetic */ l3 f225168f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(l2.a0 a0Var, l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f225167e = a0Var;
        this.f225168f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f225167e, this.f225168f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225166d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f225166d = 1;
            l3 l3Var = this.f225168f;
            r2 r2Var = new r2(l3Var);
            s2 s2Var = new s2(l3Var);
            t2 t2Var = new t2(l3Var);
            u2 u2Var = new u2(l3Var);
            float f16 = x0.p0.f418905a;
            Object objB = x0.u1.b(this.f225167e, new x0.h0(r2Var, u2Var, t2Var, s2Var, null), this);
            if (objB != aVar) {
                objB = f0Var;
            }
            if (objB != aVar) {
                objB = f0Var;
            }
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
