package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;

/* loaded from: classes6.dex */
public final class h7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f299664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f299665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f299666f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(MJTimeRange mJTimeRange, l7 l7Var, MJTime mJTime) {
        super(1);
        this.f299664d = mJTimeRange;
        this.f299665e = l7Var;
        this.f299666f = mJTime;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMovieSession.OnComplete it = (MJMovieSession.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        l7 l7Var = this.f299665e;
        MJTimeRange mJTimeRangeFromStartEnd = this.f299664d;
        if (mJTimeRangeFromStartEnd == null) {
            mJTimeRangeFromStartEnd = MJTimeRange.fromStartEnd(MJTime.ZeroTime, l7Var.f299793a.getPlaybackDuration());
        }
        MJError mJErrorStartPlaying = l7Var.f299793a.startPlaying(mJTimeRangeFromStartEnd, this.f299666f, 999, true, it);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "startPlay: err=" + mJErrorStartPlaying, null);
        return mJErrorStartPlaying;
    }
}
