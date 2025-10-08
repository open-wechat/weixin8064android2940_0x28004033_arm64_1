package a5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.m0;

/* loaded from: classes12.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f1032d;

    /* renamed from: e */
    public final /* synthetic */ g0 f1033e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f1033e = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        return new e0(this.f1033e, completion);
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e0) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1032d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                m0 m0Var = new m0(this.f1033e.f1045c, new b0(this, null));
                d0 d0Var = new d0(this);
                this.f1032d = 1;
                if (m0Var.a(d0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (zk5.g0 unused) {
        }
        return oh5.f0.f319900a;
    }
}
