package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class zb implements MJMovieSession.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f300218a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f300219b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f300220c;

    public zb(kotlinx.coroutines.q qVar, String str, long j16) {
        this.f300218a = qVar;
        this.f300219b = str;
        this.f300220c = j16;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnComplete
    public final void onComplete(MJError mJError) throws JSONException {
        kotlinx.coroutines.q qVar = this.f300218a;
        if (!((kotlinx.coroutines.r) qVar).m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", this.f300219b + " already resumed", null);
            return;
        }
        long j16 = this.f300220c;
        ms0.b bVar = ms0.b.f306467a;
        if (mJError != null) {
            ms0.b.b(bVar, this.f300219b, mJError, System.currentTimeMillis() - j16, 0, 8, null);
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new n7(mJError))));
        } else {
            ((kotlinx.coroutines.r) qVar).r(oh5.f0.f319900a, null);
            ms0.b.d(bVar, this.f300219b, System.currentTimeMillis() - j16, 0, 4, null);
        }
    }
}
