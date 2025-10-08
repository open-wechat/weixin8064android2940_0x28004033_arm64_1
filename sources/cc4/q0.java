package cc4;

import com.tencent.mm.plugin.mmsight.segment.SegmentClipRecyclerThumbBarView;
import com.tencent.mm.plugin.vlog.ui.thumb.SegmentClipThumbSeekBarContainer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class q0 implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SegmentClipThumbSeekBarContainer f22890a;

    public q0(SegmentClipThumbSeekBarContainer segmentClipThumbSeekBarContainer) {
        this.f22890a = segmentClipThumbSeekBarContainer;
    }

    public void a(jb0.y item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("MicroMsg.SegmentClip.MediaThumbSeekBarView", "onItemSelected: " + i16, null);
        SegmentClipThumbSeekBarContainer segmentClipThumbSeekBarContainer = this.f22890a;
        segmentClipThumbSeekBarContainer.getClass();
        m2.j("MicroMsg.SegmentClip.MediaThumbSeekBarView", "reset: ", null);
        com.tencent.mm.plugin.mmsight.segment.f fVar = segmentClipThumbSeekBarContainer.f165994f;
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView = (SegmentClipRecyclerThumbBarView) fVar;
        segmentClipRecyclerThumbBarView.getClass();
        m2.j("MicroMsg.SegmentClip.RecyclerThumbBarView", "reset: ", null);
        l65.k kVar = segmentClipRecyclerThumbBarView.f140122x;
        if (kVar != null) {
            kVar.destroy();
        }
        segmentClipRecyclerThumbBarView.f140122x = null;
        segmentClipRecyclerThumbBarView.B.f140285e = null;
        segmentClipThumbSeekBarContainer.f165995g = item;
        fVar.setMinThumbViewCountForWindow(item.f279029g);
        double d16 = item.f279028f;
        SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView2 = (SegmentClipRecyclerThumbBarView) fVar;
        String path = item.f279024b;
        kotlin.jvm.internal.o.g(path, "path");
        segmentClipRecyclerThumbBarView2.mediaItemStartTimeMsPositionMap.put(path, Double.valueOf(d16));
        fVar.setClipWindowDuration(item.f279025c / 1000.0d);
        fVar.setTotalDurationMs(item.f279026d);
        segmentClipRecyclerThumbBarView2.b(path);
        fVar.setOnPreparedListener(new o0(segmentClipThumbSeekBarContainer));
    }
}
