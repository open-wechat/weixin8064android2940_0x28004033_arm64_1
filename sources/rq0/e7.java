package rq0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.moviecomposing.VideoClipWrapper;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e7 implements com.tencent.maas.moviecomposing.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f347901a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y8 f347902b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ VideoClipWrapper f347903c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f347904d;

    public e7(ClipSegment clipSegment, y8 y8Var, VideoClipWrapper videoClipWrapper, Continuation continuation) {
        this.f347901a = clipSegment;
        this.f347902b = y8Var;
        this.f347903c = videoClipWrapper;
        this.f347904d = continuation;
    }

    @Override // com.tencent.maas.moviecomposing.s
    public final void onComplete(MJError mJError) {
        Continuation continuation = this.f347904d;
        VideoClipWrapper videoClipWrapper = this.f347903c;
        y8 y8Var = this.f347902b;
        ClipSegment clipSegment = this.f347901a;
        if (mJError == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MovieComp.PlaybackControlUIC", "onComplete: clipSegment = " + clipSegment.C() + ", beginClipSkimming success", null);
            y8Var.R = true;
            videoClipWrapper.a();
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "onComplete: clipSegment = " + clipSegment.f29972a + ", beginClipSkimming mjError " + mJError.f29625ec.getErrorCode() + ", " + mJError.message, null);
        y8Var.R = false;
        videoClipWrapper.a();
        Result.Companion companion2 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
