package pq3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n3 implements Runnable {

    /* renamed from: d */
    public int f330021d = -1;

    /* renamed from: e */
    public long f330022e = -1;

    /* renamed from: f */
    public final /* synthetic */ u3 f330023f;

    public n3(u3 u3Var) {
        this.f330023f = u3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$DelaySeekTask");
        this.f330022e = SystemClock.uptimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$getOnlineView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        OnlineVideoView onlineVideoView = this.f330023f.f330084f;
        SnsMethodCalculate.markEndTimeMs("access$getOnlineView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
        if (onlineVideoView != null) {
            onlineVideoView.J(this.f330021d, false);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$DelaySeekTask");
    }
}
