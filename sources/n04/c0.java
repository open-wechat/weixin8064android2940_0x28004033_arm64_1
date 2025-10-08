package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;

/* loaded from: classes4.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimelineVideoView f307995d;

    public c0(e0 e0Var, SnsTimelineVideoView snsTimelineVideoView) {
        this.f307995d = snsTimelineVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr$1");
        this.f307995d.F1 = true;
        this.f307995d.y();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsVideoViewMgr$1");
    }
}
