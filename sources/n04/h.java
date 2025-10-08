package n04;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f308007d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f308008e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f308009f;

    public h(r rVar) {
        this.f308009f = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$DelaySeekTask");
        this.f308008e = SystemClock.uptimeMillis();
        OnlineVideoView onlineVideoViewD = r.d(this.f308009f);
        if (onlineVideoViewD != null) {
            onlineVideoViewD.J(this.f308007d, false);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$DelaySeekTask");
    }
}
