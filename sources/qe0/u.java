package qe0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.p1;

/* loaded from: classes7.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f335950e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b1 f335951f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, b1 b1Var, Continuation continuation) {
        super(2, continuation);
        this.f335950e = vVar;
        this.f335951f = b1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f335950e, this.f335951f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335949d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f335949d = 1;
            if (j1.b(1000L, this) == aVar) {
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
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        t tVar = new t(this.f335950e, this.f335951f, null);
        this.f335949d = 2;
        if (kotlinx.coroutines.l.g(f3Var, tVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
