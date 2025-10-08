package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r1 extends vh5.k implements di5.p {

    /* renamed from: e */
    public int f418932e;

    /* renamed from: f */
    public /* synthetic */ Object f418933f;

    public r1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r1 r1Var = new r1(continuation);
        r1Var.f418933f = obj;
        return r1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418932e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.c cVar = (l2.c) this.f418933f;
            this.f418932e = 1;
            if (u1.a(cVar, this) == aVar) {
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
