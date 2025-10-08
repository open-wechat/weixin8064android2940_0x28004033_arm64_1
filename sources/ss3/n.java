package ss3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public long f358793a;

    /* renamed from: b, reason: collision with root package name */
    public long f358794b;

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.landingpage.helper.PlayedTimeReporter");
        if (this.f358794b != 0) {
            this.f358793a += SystemClock.elapsedRealtime() - this.f358794b;
        }
        this.f358794b = 0L;
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.landingpage.helper.PlayedTimeReporter");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ad.landingpage.helper.PlayedTimeReporter");
        if (this.f358794b == 0) {
            this.f358794b = SystemClock.elapsedRealtime();
        }
        SnsMethodCalculate.markEndTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ad.landingpage.helper.PlayedTimeReporter");
    }
}
