package rg2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes7.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f345658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1 f345659f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(int i16, z1 z1Var, Continuation continuation) {
        super(2, continuation);
        this.f345658e = i16;
        this.f345659f = z1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f345658e, this.f345659f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345657d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f345658e + 200;
            this.f345657d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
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
        a0 a0Var = new a0(this.f345659f, null);
        this.f345657d = 2;
        if (kotlinx.coroutines.l.g(f3Var, a0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
