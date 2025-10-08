package qw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d */
    public volatile boolean f340685d = false;

    /* renamed from: e */
    public final /* synthetic */ h f340686e;

    public g(h hVar, e eVar) {
        this.f340686e = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$WatcherTimer");
        try {
            h hVar = this.f340686e;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            hVar.e();
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager");
            if (h.a(this.f340686e)) {
                x3.i(this, 300000L);
                m2.j("ApkInstalledWatcherManager", "there are some watcher info, the timer is going on", null);
            } else {
                h.b(this.f340686e);
                this.f340685d = false;
                m2.j("ApkInstalledWatcherManager", "the timer is end!", null);
            }
        } catch (Throwable unused) {
            m2.e("ApkInstalledWatcherManager", "there is something wrong in timer run function", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcherManager$WatcherTimer");
    }
}
