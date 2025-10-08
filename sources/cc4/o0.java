package cc4;

import com.tencent.mm.plugin.vlog.ui.thumb.SegmentClipThumbSeekBarContainer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class o0 implements com.tencent.mm.plugin.mmsight.segment.g {

    /* renamed from: a */
    public final /* synthetic */ SegmentClipThumbSeekBarContainer f22884a;

    public o0(SegmentClipThumbSeekBarContainer segmentClipThumbSeekBarContainer) {
        this.f22884a = segmentClipThumbSeekBarContainer;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.g
    public final void a(boolean z16) {
        jb0.x behaviorHolder;
        if (z16) {
            m2.e("MicroMsg.SegmentClip.MediaThumbSeekBarView", "Not Supported init SegmentSeekBar failed.", null);
            return;
        }
        m2.j("MicroMsg.SegmentClip.MediaThumbSeekBarView", "checkInitThumbSeekBar: init success", null);
        SegmentClipThumbSeekBarContainer segmentClipThumbSeekBarContainer = this.f22884a;
        if (segmentClipThumbSeekBarContainer.f165995g == null || (behaviorHolder = segmentClipThumbSeekBarContainer.getBehaviorHolder()) == null) {
            return;
        }
        jb0.y yVar = segmentClipThumbSeekBarContainer.f165995g;
        kotlin.jvm.internal.o.d(yVar);
        m2.j("MicroMsg.MJSegmentClipBehaviorHolder", "onSegmentClipItemSelected: " + yVar.f279023a, null);
        ((os0.v) behaviorHolder).d(yVar);
    }
}
