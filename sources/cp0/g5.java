package cp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView;

/* loaded from: classes12.dex */
public final class g5 implements b5 {

    /* renamed from: a */
    public final /* synthetic */ ClipStorylineSegmentTimelineView f204820a;

    public g5(ClipStorylineSegmentTimelineView clipStorylineSegmentTimelineView) {
        this.f204820a = clipStorylineSegmentTimelineView;
    }

    @Override // cp0.b5
    public void a(MJTime targetTime, Segment segment) {
        mq0.h timelineLayoutCalc;
        kotlin.jvm.internal.o.g(targetTime, "targetTime");
        kotlin.jvm.internal.o.g(segment, "segment");
        ClipStorylineSegmentTimelineView clipStorylineSegmentTimelineView = this.f204820a;
        clipStorylineSegmentTimelineView.getClass();
        if (targetTime.isValid() && (timelineLayoutCalc = clipStorylineSegmentTimelineView.getTimelineLayoutCalc()) != null) {
            clipStorylineSegmentTimelineView.post(new i5(clipStorylineSegmentTimelineView, segment.C() == bg.m.ImageClip ? 0.0d : timelineLayoutCalc.f306222d.f306212s.pixelOffsetForTime(targetTime) - clipStorylineSegmentTimelineView.getInsets().f419668a));
        }
    }
}
