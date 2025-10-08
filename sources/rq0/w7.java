package rq0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w7 implements com.tencent.maas.moviecomposing.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SynthSpecWrapper f348457a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f348458b;

    public w7(SynthSpecWrapper synthSpecWrapper, Continuation continuation) {
        this.f348457a = synthSpecWrapper;
        this.f348458b = continuation;
    }

    @Override // com.tencent.maas.moviecomposing.s
    public final void onComplete(MJError mJError) {
        this.f348457a.a();
        Continuation continuation = this.f348458b;
        if (mJError == null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "commitUpdate - failed:" + mJError.message, mJError);
        Result.Companion companion2 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
