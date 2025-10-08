package cz4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes6.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f207221e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f207221e = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f207221e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207220d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f207220d = 1;
            if (kotlinx.coroutines.j1.b(1500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        p2 p2Var = new p2(this.f207221e, null);
        this.f207220d = 2;
        if (kotlinx.coroutines.l.g(f3Var, p2Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
