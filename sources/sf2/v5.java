package sf2;

import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class v5 implements pj0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f355633a;

    public v5(kotlinx.coroutines.q qVar) {
        this.f355633a = qVar;
    }

    @Override // pj0.p
    public void a(pj0.d task, pj0.u status) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        im2.g0 g0Var = (im2.g0) task;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SetProfileCoverViewModel", "onLoaderFin status:" + status + " url:" + g0Var.f270967g, null);
        pj0.u uVar = pj0.u.f327774f;
        kotlinx.coroutines.q qVar = this.f355633a;
        if (status != uVar || x8.K0(g0Var.f270967g)) {
            qVar.resumeWith(Result.m311constructorimpl(""));
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(g0Var.f270967g));
        }
    }
}
