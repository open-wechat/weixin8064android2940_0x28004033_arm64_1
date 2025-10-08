package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;

/* loaded from: classes4.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsTimelineVideoView f308047d;

    public t(SnsTimelineVideoView snsTimelineVideoView) {
        this.f308047d = snsTimelineVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$1");
        this.f308047d.y();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$1");
    }
}
