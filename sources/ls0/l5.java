package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class l5 implements MJMovieSession.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f299791a;

    public l5(di5.l lVar) {
        this.f299791a = lVar;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnComplete
    public void onComplete(MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "beginSegmentClipping onComplete: " + mJError, null);
        di5.l lVar = this.f299791a;
        if (lVar != null) {
            lVar.invoke(mJError);
        }
    }
}
