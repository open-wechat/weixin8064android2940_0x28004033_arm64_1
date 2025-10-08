package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class gc implements MJMovieSession.OnComplete {

    /* renamed from: a */
    public final /* synthetic */ Continuation f299650a;

    /* renamed from: b */
    public final /* synthetic */ String f299651b;

    /* renamed from: c */
    public final /* synthetic */ long f299652c;

    public gc(Continuation continuation, String str, long j16) {
        this.f299650a = continuation;
        this.f299651b = str;
        this.f299652c = j16;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnComplete
    public final void onComplete(MJError mJError) throws JSONException {
        Continuation continuation = this.f299650a;
        if (mJError == null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", mJError.f29625ec + ' ' + mJError.message, new Throwable());
        Result.Companion companion2 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        ms0.b.b(ms0.b.f306467a, this.f299651b, mJError, System.currentTimeMillis() - this.f299652c, 0, 8, null);
    }
}
