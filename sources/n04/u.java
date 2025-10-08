package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f308048d;

    /* renamed from: e */
    public final /* synthetic */ SnsTimelineVideoView f308049e;

    public u(SnsTimelineVideoView snsTimelineVideoView, String str) {
        this.f308049e = snsTimelineVideoView;
        this.f308048d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsTimelineVideoView snsTimelineVideoView = this.f308049e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$2");
        try {
            int i16 = SnsTimelineVideoView.f160771k2;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
            w wVar = snsTimelineVideoView.f160780j2;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
            wVar.l(this.f308048d);
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
            snsTimelineVideoView.f160780j2 = null;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView");
        } catch (Exception e16) {
            m2.n("MicroMsg.Sns.SnsOnlineVideoView", e16, "doUICallback", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$2");
    }
}
