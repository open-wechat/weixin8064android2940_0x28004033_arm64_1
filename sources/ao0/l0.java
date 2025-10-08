package ao0;

import android.graphics.PointF;
import android.util.SizeF;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.Timeline;
import rq0.pb;
import rq0.y8;

/* loaded from: classes6.dex */
public abstract class l0 {
    public static final void a(pq0.f fVar, y8 playbackControlUIC, pb timelineUIC, SizeF videoContainerSizeF) {
        PointF pointF;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        kotlin.jvm.internal.o.g(playbackControlUIC, "playbackControlUIC");
        kotlin.jvm.internal.o.g(timelineUIC, "timelineUIC");
        kotlin.jvm.internal.o.g(videoContainerSizeF, "videoContainerSizeF");
        PlaybackSession playbackSessionB4 = playbackControlUIC.b4();
        if (playbackSessionB4 == null) {
            return;
        }
        Timeline timelineI4 = timelineUIC.i4();
        boolean z16 = false;
        if (timelineI4 != null) {
            if (timelineI4.q() >= 1.0d) {
                z16 = true;
            }
        }
        float width = videoContainerSizeF.getWidth();
        float height = videoContainerSizeF.getHeight();
        if (z16) {
            PointF pointFS = fVar.s();
            pointF = new PointF(width * pointFS.x, height * pointFS.y);
        } else {
            PointF pointFT = fVar.t();
            pointF = new PointF(width * pointFT.x, height * pointFT.y);
        }
        PointF pointFCalcRenderCoord = playbackSessionB4.calcRenderCoord(pointF);
        kotlin.jvm.internal.o.f(pointFCalcRenderCoord, "calcRenderCoord(...)");
        fVar.o(pointFCalcRenderCoord);
        fVar.q(z16 ? new PointF(0.865f, 0.865f) : new PointF(1.0f, 1.0f));
    }
}
