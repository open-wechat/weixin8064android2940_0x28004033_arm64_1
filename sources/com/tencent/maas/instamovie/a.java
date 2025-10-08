package com.tencent.maas.instamovie;

import com.tencent.maas.internal.MJClipSegmentInfo;
import com.tencent.maas.model.time.MJTimeRange;

/* loaded from: classes6.dex */
public class a extends MJSegment {
    public a(MJClipSegmentInfo mJClipSegmentInfo, MJMovieSession mJMovieSession) {
        super(mJClipSegmentInfo.f29661a, 3, mJMovieSession);
    }

    public MJTimeRange a() {
        MJMovieSession mJMovieSession = (MJMovieSession) this.f29616b.get();
        return mJMovieSession == null ? MJTimeRange.InvalidTimeRange : mJMovieSession.getSegmentTimeRangeInClip(this.f29615a);
    }

    public MJTimeRange b() {
        MJMovieSession mJMovieSession = (MJMovieSession) this.f29616b.get();
        return mJMovieSession == null ? MJTimeRange.InvalidTimeRange : mJMovieSession.getSegmentTimeRangeInTimeline(this.f29615a);
    }
}
