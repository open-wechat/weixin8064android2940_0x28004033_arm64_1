package os0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import ls0.l7;

/* loaded from: classes6.dex */
public final class r1 implements MJMovieSession.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322022a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l7 f322023b;

    public r1(MaasSdkUIC maasSdkUIC, l7 l7Var) {
        this.f322022a = maasSdkUIC;
        this.f322023b = l7Var;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnComplete
    public final void onComplete(MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "recommend with blank onComplete " + mJError, null);
        if (mJError == null) {
            MaasSdkUIC maasSdkUIC = this.f322022a;
            maasSdkUIC.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "triggerRecommend: ", null);
            d05.e.launch$default(maasSdkUIC, null, null, new p2(this.f322023b, maasSdkUIC, null), 3, null);
        }
    }
}
