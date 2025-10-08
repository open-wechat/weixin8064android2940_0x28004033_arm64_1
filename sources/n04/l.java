package n04;

import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l implements eq4.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f308024a;

    public l(r rVar) {
        this.f308024a = rVar;
    }

    @Override // eq4.f0
    public void a(float f16) {
        SnsMethodCalculate.markStartTimeMs("onVideoSpeedChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$4");
        OnlineVideoView onlineVideoViewD = r.d(this.f308024a);
        if (onlineVideoViewD != null) {
            onlineVideoViewD.setVideoSpeedRatio(f16);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoSpeedChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$4");
    }
}
