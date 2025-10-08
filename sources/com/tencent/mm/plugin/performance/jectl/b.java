package com.tencent.mm.plugin.performance.jectl;

import android.os.Build;
import com.tencent.matrix.mallctl.MallCtl;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.app.a4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import eo.q;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JeVersion$JeService f144197d;

    public b(JeVersion$JeService jeVersion$JeService) {
        this.f144197d = jeVersion$JeService;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strC;
        int i16 = JeVersion$JeService.f144193d;
        JeVersion$JeService jeVersion$JeService = this.f144197d;
        jeVersion$JeService.getClass();
        r4 r4Var = a.f144194a;
        final int iN = r4Var.n("JV_KEY_CRASH_TIMES_INT", 0);
        MMCrashReportContents.V.f(new Callable() { // from class: com.tencent.mm.plugin.performance.jectl.JeVersion$JeService$$a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i17 = JeVersion$JeService.f144193d;
                return "JeService crashed for " + (iN + 1) + " times";
            }
        });
        a4.a(new c(jeVersion$JeService));
        try {
        } catch (Throwable th6) {
            m2.n("MicroMsg.JeVersion", th6, "JeCtl.version", new Object[0]);
            strC = "Exception";
        }
        if (r4Var.n("JV_KEY_CRASH_TIMES_INT", 0) > 3) {
            r4Var.A("JV_KEY_LAST_JE_VERSION_STRING", "CrashTooManyTimes");
            r4Var.A("JV_KEY_LAST_FINGERPRINT_STRING", Build.FINGERPRINT);
            jeVersion$JeService.stopSelf();
        } else {
            strC = q.b("xperf") ? MallCtl.c() : "no_xperf";
            r4Var.A("JV_KEY_LAST_JE_VERSION_STRING", strC);
            r4Var.A("JV_KEY_LAST_FINGERPRINT_STRING", Build.FINGERPRINT);
            a.b(strC);
            jeVersion$JeService.stopSelf();
        }
    }
}
