package bd0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes7.dex */
public final class n extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f14349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f14350e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f14351f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, z0 z0Var, Continuation continuation) {
        super(1, continuation);
        this.f14350e = qVar;
        this.f14351f = z0Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new n(this.f14350e, this.f14351f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((n) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14349d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            m mVar = new m(this.f14350e, this.f14351f, null);
            this.f14349d = 1;
            if (kotlinx.coroutines.l.g(f3Var, mVar, this) == aVar) {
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
