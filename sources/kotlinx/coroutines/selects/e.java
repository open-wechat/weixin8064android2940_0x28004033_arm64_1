package kotlinx.coroutines.selects;

import di5.l;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.f0;
import th5.m;

/* loaded from: classes12.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f293279d;

    /* renamed from: e */
    public final /* synthetic */ l f293280e;

    public e(f fVar, l lVar) {
        this.f293279d = fVar;
        this.f293280e = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Continuation<f0> bVar;
        f fVar = this.f293279d;
        if (fVar.B()) {
            l lVar = this.f293280e;
            try {
                o.g(lVar, "<this>");
                if (lVar instanceof vh5.a) {
                    bVar = ((vh5.a) lVar).create(fVar);
                } else {
                    th5.l context = fVar.getContext();
                    bVar = context == m.f364638d ? new uh5.b(fVar, lVar) : new uh5.c(fVar, context, lVar);
                }
                Continuation continuationB = uh5.f.b(bVar);
                Result.Companion companion = Result.INSTANCE;
                kotlinx.coroutines.internal.i.a(continuationB, Result.m311constructorimpl(f0.f319900a), null);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                fVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th6)));
                throw th6;
            }
        }
    }
}
