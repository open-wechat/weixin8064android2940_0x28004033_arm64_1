package jr0;

import com.tencent.maas.instamovie.base.MJError;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f282662d;

    /* renamed from: e */
    public final /* synthetic */ z7 f282663e;

    /* renamed from: f */
    public final /* synthetic */ MJError f282664f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(z7 z7Var, MJError mJError, Continuation continuation) {
        super(2, continuation);
        this.f282663e = z7Var;
        this.f282664f = mJError;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f282663e, this.f282664f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282662d;
        z7 z7Var = this.f282663e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z7Var.S()) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                j jVar = new j(z7Var, null);
                this.f282662d = 1;
                if (kotlinx.coroutines.l.g(f3Var, jVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String message = this.f282664f.message;
        kotlin.jvm.internal.o.f(message, "message");
        ReentrantLock reentrantLock = z7.P1;
        z7Var.Y(message);
        z7Var.g0();
        return oh5.f0.f319900a;
    }
}
