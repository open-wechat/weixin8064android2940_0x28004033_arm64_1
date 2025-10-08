package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.MJMusicInfo;

/* loaded from: classes6.dex */
public final class s6 implements MJMovieSession.OnMusicRecommendComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.q f299988a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f299989b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f299990c;

    public s6(di5.q qVar, long j16, long j17) {
        this.f299988a = qVar;
        this.f299989b = j16;
        this.f299990c = j17;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnMusicRecommendComplete
    public final void onRecommendComplete(MJMusicInfo[] mJMusicInfoArr, MJError mJError) {
        di5.q qVar = this.f299988a;
        if (qVar != null) {
            qVar.invoke(mJError, mJMusicInfoArr, Long.valueOf(this.f299989b));
        }
        pc.i("282", this.f299990c, mJError, false, 0, 24, null);
    }
}
