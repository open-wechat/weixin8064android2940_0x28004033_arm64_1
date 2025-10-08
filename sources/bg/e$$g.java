package bg;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import o0.a;

/* loaded from: classes6.dex */
public final /* synthetic */ class e$$g implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ElementSegment f15121a;

    public /* synthetic */ e$$g(ElementSegment elementSegment) {
        this.f15121a = elementSegment;
    }

    @Override // o0.a
    public final Object apply(Object obj) {
        Timeline timeline = (Timeline) obj;
        ElementSegment elementSegment = this.f15121a;
        MJTime mJTimeW = elementSegment.w();
        MJTime mJTimeT = MJTime.ZeroTime;
        Timeline timelineD = elementSegment.D();
        MJTime mJTimeSub = mJTimeW.sub(timelineD != null ? ElementSegment.T(elementSegment, timelineD) : mJTimeT);
        MJTime mJTime = elementSegment.f29964c;
        MJTime mJTimeAdd = mJTimeSub.add(mJTime);
        if (!timeline.t(mJTimeAdd)) {
            return mJTimeAdd;
        }
        MJTime mJTimeW2 = elementSegment.w();
        Timeline timelineD2 = elementSegment.D();
        if (timelineD2 != null) {
            mJTimeT = ElementSegment.T(elementSegment, timelineD2);
        }
        return mJTimeW2.sub(timeline.a(mJTimeT)).add(mJTime);
    }
}
