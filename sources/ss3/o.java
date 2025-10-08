package ss3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final o f358795d = new o();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils$report$1");
        try {
            p pVar = p.f358796a;
            p.a(pVar, "video/avc");
            p.a(pVar, "video/hevc");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.VideoCapabilityUtils$report$1");
    }
}
