package rq0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q7 implements com.tencent.maas.moviecomposing.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f348285a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y8 f348286b;

    public q7(Continuation continuation, y8 y8Var) {
        this.f348285a = continuation;
        this.f348286b = y8Var;
    }

    @Override // com.tencent.maas.moviecomposing.s
    public final void onComplete(MJError mJError) {
        Continuation continuation = this.f348285a;
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "onComplete: endClipSkimming mjError " + mJError.f29625ec.getErrorCode() + ", " + mJError.message, null);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MovieComp.PlaybackControlUIC", "onComplete: endClipSkimming success", null);
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        }
        this.f348286b.R = false;
    }
}
