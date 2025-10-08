package ep0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.crop.CropMaterialTimelineView;
import cp0.b5;

/* loaded from: classes12.dex */
public final class i0 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropMaterialTimelineView f222597a;

    public i0(CropMaterialTimelineView cropMaterialTimelineView) {
        this.f222597a = cropMaterialTimelineView;
    }

    @Override // cp0.b5
    public void a(MJTime targetTime, Segment segment) {
        kotlin.jvm.internal.o.g(targetTime, "targetTime");
        kotlin.jvm.internal.o.g(segment, "segment");
        CropMaterialTimelineView cropMaterialTimelineView = this.f222597a;
        ClipSegment clipSegment = cropMaterialTimelineView.f65202z;
        mq0.h timelineLayoutCalc = cropMaterialTimelineView.getTimelineLayoutCalc();
        if (!targetTime.isValid() || clipSegment == null || timelineLayoutCalc == null) {
            return;
        }
        cropMaterialTimelineView.post(new j0(cropMaterialTimelineView, timelineLayoutCalc.f306222d.f306212s.pixelOffsetForTime(targetTime.sub(clipSegment.x1().getStartTime())) - cropMaterialTimelineView.getInsets().f419668a));
    }
}
