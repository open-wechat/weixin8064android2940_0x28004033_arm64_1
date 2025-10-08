package md2;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q3 implements pj0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f304167a;

    public q3(Continuation continuation) {
        this.f304167a = continuation;
    }

    @Override // pj0.p
    public void a(pj0.d task, pj0.u status) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[dealWithBgPath] upload end", null);
        im2.n0 n0Var = (im2.n0) task;
        pj0.u uVar = pj0.u.f327774f;
        Continuation continuation = this.f304167a;
        if (status != uVar || x8.K0(n0Var.f271009h)) {
            continuation.resumeWith(Result.m311constructorimpl(null));
        } else {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(n0Var.f271009h));
        }
    }
}
