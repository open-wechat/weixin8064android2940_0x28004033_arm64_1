package mt3;

import android.app.Activity;
import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f306853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f306854e;

    public w0(a1 a1Var, long j16) {
        this.f306854e = a1Var;
        this.f306853d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$7");
        b1 b1Var = (b1) ((HashMap) this.f306854e.f306591g).get(Long.valueOf(this.f306853d));
        if (b1Var != null) {
            a1 a1Var = this.f306854e;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            a1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("isFinishing", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            Activity activity = a1Var.f306598n;
            boolean z16 = activity != null && activity.isFinishing();
            m2.j("MicroMsg.SnsAdStatistic", "isFinishing:" + z16, null);
            SnsMethodCalculate.markEndTimeMs("isFinishing", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic");
            if (!z16) {
                synchronized (b1Var) {
                    SnsMethodCalculate.markStartTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
                    if (b1Var.f306647i.f314653g > 0 && b1Var.f306650l == 0) {
                        boolean z17 = x8.f182599a;
                        b1Var.f306650l = SystemClock.elapsedRealtime();
                        m2.j(b1Var.f306639a, "onPausePlay, pauseBeginTime=" + b1Var.f306650l, null);
                    }
                    SnsMethodCalculate.markEndTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.ad.model.SnsAdVideoStatistic");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsAdStatistic$7");
    }
}
