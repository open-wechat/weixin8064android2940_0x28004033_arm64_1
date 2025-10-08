package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.MJTemplateBuildResult;

/* loaded from: classes6.dex */
public final class m5 implements MJMovieSession.OnTemplateBuildComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f299823a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MJMovieSession.OnComplete f299824b;

    public m5(di5.p pVar, MJMovieSession.OnComplete onComplete) {
        this.f299823a = pVar;
        this.f299824b = onComplete;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnTemplateBuildComplete
    public final void onTemplateBuildComplete(MJTemplateBuildResult mJTemplateBuildResult, MJError mJError) {
        StringBuilder sb6 = new StringBuilder("buildTemplate onComplete: err:");
        sb6.append(mJError != null ? mJError.message : null);
        sb6.append(", ");
        sb6.append(mJTemplateBuildResult != null ? mJTemplateBuildResult.getTemplateId() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        this.f299823a.invoke(mJTemplateBuildResult, mJError);
        this.f299824b.onComplete(mJError);
    }
}
