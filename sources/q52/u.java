package q52;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Result;

/* loaded from: classes2.dex */
public final class u implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ kotlinx.coroutines.q f333279a;

    public u(kotlinx.coroutines.q qVar) {
        this.f333279a = qVar;
    }

    @Override // pj0.p
    public void a(pj0.d task, pj0.u status) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        im2.p0 p0Var = (im2.p0) task;
        m2.j("FinderModifyFeedHelper", "[uploadCover] onLoaderFin status:" + status + " url:" + p0Var.f271014h, null);
        pj0.u uVar = pj0.u.f327774f;
        kotlinx.coroutines.q qVar = this.f333279a;
        if (status != uVar || x8.K0(p0Var.f271014h)) {
            qVar.resumeWith(Result.m311constructorimpl(""));
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(p0Var.f271014h));
        }
    }
}
