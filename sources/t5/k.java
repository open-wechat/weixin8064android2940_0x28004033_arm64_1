package t5;

import androidx.work.CoroutineWorker;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f361494d;

    /* renamed from: e */
    public final /* synthetic */ CoroutineWorker f361495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(CoroutineWorker coroutineWorker, Continuation continuation) {
        super(2, continuation);
        this.f361495e = coroutineWorker;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f361495e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f361494d;
        CoroutineWorker coroutineWorker = this.f361495e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f361494d = 1;
                obj = coroutineWorker.h(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            coroutineWorker.f8138m.i((y) obj);
        } catch (Throwable th6) {
            coroutineWorker.f8138m.j(th6);
        }
        return oh5.f0.f319900a;
    }
}
