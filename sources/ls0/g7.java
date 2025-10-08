package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class g7 implements MJMovieSession.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f299640a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MJMovieSession.OnComplete f299641b;

    public g7(long j16, MJMovieSession.OnComplete onComplete) {
        this.f299640a = j16;
        this.f299641b = onComplete;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnComplete
    public final void onComplete(MJError mJError) throws JSONException {
        long j16 = this.f299640a;
        ms0.b bVar = ms0.b.f306467a;
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasMovieSessionManager", mJError.f29625ec + ' ' + mJError.message, new Throwable());
            ms0.b.b(bVar, "203", mJError, System.currentTimeMillis() - j16, 0, 8, null);
        } else {
            bVar.c("203", System.currentTimeMillis() - j16, ms0.a.f306466b);
        }
        this.f299641b.onComplete(mJError);
    }
}
