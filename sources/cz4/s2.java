package cz4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes6.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f207235e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(v2 v2Var, Continuation continuation) {
        super(2, continuation);
        this.f207235e = v2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f207235e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207234d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f207234d = 1;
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
        r2 r2Var = new r2(this.f207235e, null);
        this.f207234d = 2;
        if (kotlinx.coroutines.l.g(f3Var, r2Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
