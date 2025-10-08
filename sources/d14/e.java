package d14;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.waid.WaidProvider;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class e extends Thread {

    /* renamed from: d */
    public int f207470d = 0;

    /* renamed from: e */
    public final int f207471e;

    /* renamed from: f */
    public final /* synthetic */ WaidProvider f207472f;

    public e(WaidProvider waidProvider) {
        this.f207472f = waidProvider;
        this.f207471e = 12000;
        String str = WaidProvider.f161845i;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        int i16 = waidProvider.f161849f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        SnsMethodCalculate.markStartTimeMs("getExpiredDuration", "com.tencent.mm.plugin.sns.waid.WaidProvider$InitStatusCheckThread");
        int i17 = 12000 - (i16 * 4000);
        i17 = i17 < 2000 ? 2000 : i17;
        SnsMethodCalculate.markEndTimeMs("getExpiredDuration", "com.tencent.mm.plugin.sns.waid.WaidProvider$InitStatusCheckThread");
        this.f207471e = i17;
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("breakWait", "com.tencent.mm.plugin.sns.waid.WaidProvider$InitStatusCheckThread");
        WaidProvider waidProvider = this.f207472f;
        String str = WaidProvider.f161845i;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        Object obj = waidProvider.f161850g;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.waid.WaidProvider");
        synchronized (obj) {
            try {
                m2.j("ad.waid.WaidProvider", "break Wait, waitTime=" + this.f207470d, null);
                WaidProvider waidProvider2 = this.f207472f;
                SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.waid.WaidProvider");
                waidProvider2.f161851h = true;
                SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.waid.WaidProvider");
                WaidProvider waidProvider3 = this.f207472f;
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.waid.WaidProvider");
                Object obj2 = waidProvider3.f161850g;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.waid.WaidProvider");
                obj2.notifyAll();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("breakWait", "com.tencent.mm.plugin.sns.waid.WaidProvider$InitStatusCheckThread");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("breakWait", "com.tencent.mm.plugin.sns.waid.WaidProvider$InitStatusCheckThread");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.waid.WaidProvider$InitStatusCheckThread");
        m2.j("ad.waid.WaidProvider", "CheckThread run, thread.hash=" + hashCode(), null);
        while (!c.j()) {
            try {
                Thread.sleep(200L);
                this.f207470d += 200;
            } catch (Exception unused) {
            }
            int i16 = this.f207470d;
            int i17 = this.f207471e;
            if (i16 >= i17) {
                m2.e("ad.waid.WaidProvider", "wait expired, expiredDuration=" + i17, null);
                a();
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.waid.WaidProvider$InitStatusCheckThread");
                return;
            }
        }
        m2.j("ad.waid.WaidProvider", "init done", null);
        a();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.waid.WaidProvider$InitStatusCheckThread");
    }
}
