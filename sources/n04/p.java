package n04;

import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import eq4.s0;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class p implements s0 {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f308030a;

    public p(WeakReference weakReference) {
        this.f308030a = weakReference;
    }

    @Override // eq4.s0
    public void a(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onPlayStatusChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$1");
        OnlineVideoView onlineVideoView = (OnlineVideoView) this.f308030a.get();
        if (onlineVideoView == null) {
            SnsMethodCalculate.markEndTimeMs("onPlayStatusChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$1");
            return;
        }
        if (z16) {
            onlineVideoView.H();
        } else {
            onlineVideoView.C();
        }
        SnsMethodCalculate.markEndTimeMs("onPlayStatusChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$1");
    }
}
