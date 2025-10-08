package ls0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f299677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f299679f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Continuation continuation, String str, long j16) {
        super(1);
        this.f299677d = continuation;
        this.f299678e = str;
        this.f299679f = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        MJError mJError = (MJError) obj;
        ms0.b bVar = ms0.b.f306467a;
        long j16 = this.f299679f;
        Continuation continuation = this.f299677d;
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasFuncUtils", mJError.f29625ec + ' ' + mJError.message, new Throwable());
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            ms0.b.b(bVar, this.f299678e, mJError, System.currentTimeMillis() - j16, 0, 8, null);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            ms0.b.d(bVar, this.f299678e, System.currentTimeMillis() - j16, 0, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
