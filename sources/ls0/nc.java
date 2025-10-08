package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class nc implements MJMoviePlayer.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f299872a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f299873b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f299874c;

    public nc(String str, Continuation continuation, long j16) {
        this.f299872a = str;
        this.f299873b = continuation;
        this.f299874c = j16;
    }

    @Override // com.tencent.maas.instamovie.MJMoviePlayer.OnComplete
    public final void onComplete(MJError mJError) throws JSONException {
        long j16 = this.f299874c;
        ms0.b bVar = ms0.b.f306467a;
        Continuation continuation = this.f299873b;
        if (mJError == null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            ms0.b.d(bVar, this.f299872a, System.currentTimeMillis() - j16, 0, 4, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", this.f299872a + " call error: " + mJError.f29625ec + ' ' + mJError.message, new Throwable());
        Result.Companion companion2 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        ms0.b.b(bVar, this.f299872a, mJError, System.currentTimeMillis() - j16, 0, 8, null);
    }
}
