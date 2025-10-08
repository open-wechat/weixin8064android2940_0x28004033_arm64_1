package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f347906e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f347906e = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e8(this.f347906e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347905d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            d8 d8Var = new d8(this.f347906e, null);
            this.f347905d = 1;
            if (kotlinx.coroutines.l.g(f3Var, d8Var, this) == aVar) {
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
