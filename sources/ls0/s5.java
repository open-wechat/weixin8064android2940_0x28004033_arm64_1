package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class s5 implements MJMovieSession.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f299987a;

    public s5(di5.l lVar) {
        this.f299987a = lVar;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnComplete
    public void onComplete(MJError mJError) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "endSegmentClipping onComplete: " + mJError, null);
        di5.l lVar = this.f299987a;
        if (lVar != null) {
            lVar.invoke(mJError);
        }
    }
}
