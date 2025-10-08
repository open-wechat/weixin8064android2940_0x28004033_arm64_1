package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w3 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public int f419010e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f419011f;

    public w3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w3 w3Var = new w3(continuation);
        w3Var.f419011f = obj;
        return w3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w3) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419010e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.c cVar = (l2.c) this.f419011f;
            this.f419010e = 1;
            obj = d4.e(cVar, this);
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
