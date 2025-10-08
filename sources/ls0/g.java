package ls0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f299600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299601e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f299602f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Continuation continuation, String str, long j16) {
        super(2);
        this.f299600d = continuation;
        this.f299601e = str;
        this.f299602f = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        MJError mJError = (MJError) obj2;
        ms0.b bVar = ms0.b.f306467a;
        long j16 = this.f299602f;
        Continuation continuation = this.f299600d;
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasFuncUtils", mJError.f29625ec + ' ' + mJError.message, new Throwable());
            continuation.resumeWith(Result.m311constructorimpl(null));
            ms0.b.b(bVar, this.f299601e, mJError, System.currentTimeMillis() - j16, 0, 8, null);
        } else {
            continuation.resumeWith(Result.m311constructorimpl(obj));
            ms0.b.d(bVar, this.f299601e, System.currentTimeMillis() - j16, 0, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
