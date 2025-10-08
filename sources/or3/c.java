package or3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f321510d;

    public c(String str, String str2, String str3) {
        this.f321510d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f321510d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifReporter$reportFileAvif$1");
        try {
            System.currentTimeMillis();
            if (w6.k(str)) {
                if (a.f321507a.j(str)) {
                    g0.INSTANCE.z(2001L, 3L);
                    System.currentTimeMillis();
                } else {
                    g0.INSTANCE.z(2001L, 4L);
                    System.currentTimeMillis();
                }
            }
        } catch (Throwable th6) {
            m2.e("AdAvifReporter", "reportFileAvif, exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifReporter$reportFileAvif$1");
    }
}
