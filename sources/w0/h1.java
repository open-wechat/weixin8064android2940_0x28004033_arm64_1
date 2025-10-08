package w0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h1 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public int f387911e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f387912f;

    public h1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h1 h1Var = new h1(continuation);
        h1Var.f387912f = obj;
        return h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f387911e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.c cVar = (l2.c) this.f387912f;
            this.f387911e = 1;
            obj = l2.b.a(cVar, null, this, 1, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
