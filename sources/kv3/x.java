package kv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import rd5.t0;

/* loaded from: classes4.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public static volatile x f294314a;

    public static x a() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtThreadUtil");
        if (f294314a == null) {
            synchronized (x.class) {
                try {
                    if (f294314a == null) {
                        f294314a = new x();
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtThreadUtil");
                    throw th6;
                }
            }
        }
        x xVar = f294314a;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtThreadUtil");
        return xVar;
    }

    public void b(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("runOnUiThread", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtThreadUtil");
        if (runnable != null) {
            ((t0) t0.f344539d).B(runnable);
        }
        SnsMethodCalculate.markEndTimeMs("runOnUiThread", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtThreadUtil");
    }
}
