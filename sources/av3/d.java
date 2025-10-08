package av3;

import com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CardOnlineVideoView f9644d;

    public d(CardOnlineVideoView cardOnlineVideoView) {
        this.f9644d = cardOnlineVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView$1");
        this.f9644d.y();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.video.online.CardOnlineVideoView$1");
    }
}
