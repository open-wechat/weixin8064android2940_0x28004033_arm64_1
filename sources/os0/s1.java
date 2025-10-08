package os0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.MJTemplateRecommendResult;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;

/* loaded from: classes6.dex */
public final class s1 implements MJMovieSession.OnRecommendComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322029a;

    public s1(MaasSdkUIC maasSdkUIC) {
        this.f322029a = maasSdkUIC;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnRecommendComplete
    public final void onRecommendComplete(MJTemplateRecommendResult mJTemplateRecommendResult, MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "startMovieCreation recommend onComplete " + mJError, null);
        if (mJError == null) {
            MaasSdkUIC maasSdkUIC = this.f322029a;
            e0 e0Var = maasSdkUIC.D;
            kotlin.jvm.internal.o.d(mJTemplateRecommendResult);
            e0Var.b(mJTemplateRecommendResult);
            MaasSdkUIC.E3(maasSdkUIC);
        }
    }
}
