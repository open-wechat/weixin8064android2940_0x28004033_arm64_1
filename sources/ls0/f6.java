package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.MJTemplateRecommendResult;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class f6 implements MJMovieSession.OnRecommendComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f299580a;

    public f6(kotlinx.coroutines.q qVar) {
        this.f299580a = qVar;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnRecommendComplete
    public final void onRecommendComplete(MJTemplateRecommendResult mJTemplateRecommendResult, MJError mJError) {
        StringBuilder sb6 = new StringBuilder("recommendNext: onRecommend result, err:");
        sb6.append(mJError != null ? mJError.message : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        kotlinx.coroutines.q qVar = this.f299580a;
        if (mJError == null) {
            ((kotlinx.coroutines.r) qVar).r(mJTemplateRecommendResult, null);
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("recommend error"))));
        }
    }
}
