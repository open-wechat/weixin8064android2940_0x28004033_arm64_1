package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f299733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f299734e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f299735f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f299736g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f299737h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a0 a0Var, MJTimeRange mJTimeRange, MJTime mJTime, int i16, boolean z16) {
        super(1);
        this.f299733d = a0Var;
        this.f299734e = mJTimeRange;
        this.f299735f = mJTime;
        this.f299736g = i16;
        this.f299737h = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMoviePlayer.OnComplete onComplete = (MJMoviePlayer.OnComplete) obj;
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        a0 a0Var = this.f299733d;
        String str = a0Var.f299419c;
        MJTimeRange mJTimeRangeFromStartEnd = this.f299734e;
        if (mJTimeRangeFromStartEnd == null) {
            mJTimeRangeFromStartEnd = MJTimeRange.fromStartEnd(MJTime.ZeroTime, a0Var.f299417a.getPlaybackDuration());
        }
        return a0Var.f299417a.startPlaying(mJTimeRangeFromStartEnd, this.f299735f, this.f299736g, this.f299737h, onComplete);
    }
}
