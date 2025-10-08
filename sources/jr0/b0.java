package jr0;

import com.tencent.maas.instamovie.base.MJError;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJError f282449f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(z7 z7Var, MJError mJError, Continuation continuation) {
        super(2, continuation);
        this.f282448e = z7Var;
        this.f282449f = mJError;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f282448e, this.f282449f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282447d;
        z7 z7Var = this.f282448e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z7Var.S()) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                a0 a0Var = new a0(z7Var, null);
                this.f282447d = 1;
                if (kotlinx.coroutines.l.g(f3Var, a0Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String message = this.f282449f.message;
        kotlin.jvm.internal.o.f(message, "message");
        ReentrantLock reentrantLock = z7.P1;
        z7Var.Y(message);
        z7Var.g0();
        return oh5.f0.f319900a;
    }
}
