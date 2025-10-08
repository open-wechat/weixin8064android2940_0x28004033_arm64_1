package us0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;

/* loaded from: classes6.dex */
public final class q implements MJMoviePlayer.OnMediaTimeChange {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375327a;

    public q(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC) {
        this.f375327a = maasFakeVideoPlayUIC;
    }

    @Override // com.tencent.maas.instamovie.MJMoviePlayer.OnMediaTimeChange
    public final void onMediaTimeChange(MJTime mJTime, MJTimeRange mJTimeRange, long j16) {
        this.f375327a.f65722q = mJTime;
    }
}
