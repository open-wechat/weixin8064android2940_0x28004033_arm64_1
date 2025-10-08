package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282561e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282561e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f282561e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282560d;
        z7 this_run = this.f282561e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.o.f(this_run, "$this_run");
            this.f282560d = 1;
            if (z7.b(this_run, "ImportPreviewAIGCReachMaxDuration", true, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlin.jvm.internal.o.f(this_run, "$this_run");
        ReentrantLock reentrantLock = z7.P1;
        this_run.Y("APP_AIGCRequestTimeout");
        kotlin.jvm.internal.o.f(this_run, "$this_run");
        this_run.g0();
        return oh5.f0.f319900a;
    }
}
