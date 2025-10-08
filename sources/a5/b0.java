package a5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1010d;

    /* renamed from: e, reason: collision with root package name */
    public int f1011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f1012f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(e0 e0Var, Continuation continuation) {
        super(3, continuation);
        this.f1012f = e0Var;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        kotlinx.coroutines.flow.k create = (kotlinx.coroutines.flow.k) obj;
        Throwable it = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(create, "$this$create");
        kotlin.jvm.internal.o.g(it, "it");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        b0 b0Var = new b0(this.f1012f, continuation);
        b0Var.f1010d = it;
        return b0Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1011e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th6 = (Throwable) this.f1010d;
            di5.p pVar = this.f1012f.f1033e.f1046d;
            l lVar = new l(th6);
            this.f1011e = 1;
            if (pVar.invoke(lVar, this) == aVar) {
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
