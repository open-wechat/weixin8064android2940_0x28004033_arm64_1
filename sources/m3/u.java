package m3;

import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final ma.a f302109d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.q f302110e;

    public u(ma.a futureToObserve, kotlinx.coroutines.q continuation) {
        kotlin.jvm.internal.o.h(futureToObserve, "futureToObserve");
        kotlin.jvm.internal.o.h(continuation, "continuation");
        this.f302109d = futureToObserve;
        this.f302110e = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        ma.a aVar = this.f302109d;
        boolean zIsCancelled = aVar.isCancelled();
        kotlinx.coroutines.q qVar = this.f302110e;
        if (zIsCancelled) {
            kotlinx.coroutines.p.a(qVar, null, 1, null);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(j.e(aVar)));
        } catch (ExecutionException e16) {
            Throwable cause = e16.getCause();
            if (cause == null) {
                kotlin.jvm.internal.o.n();
                throw null;
            }
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cause)));
        }
    }
}
