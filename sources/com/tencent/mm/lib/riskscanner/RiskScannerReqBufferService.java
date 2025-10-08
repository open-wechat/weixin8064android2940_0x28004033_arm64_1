package com.tencent.mm.lib.riskscanner;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.util.HotpotService;
import gh0.a;
import gh0.b;
import java.io.PrintWriter;
import java.io.StringWriter;
import mc5.c;
import ql3.f;

/* loaded from: classes11.dex */
public class RiskScannerReqBufferService extends HotpotService {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.util.HotpotService
    public void b(int i16, Bundle bundle, Bundle bundle2) {
        StringWriter stringWriter;
        PrintWriter printWriter;
        StringWriter stringWriter2;
        if (i16 == 1) {
            m2.j("MicroMsg.RiskScannerReqBufferService", "invoke with op: %s, with arg: %s", Integer.valueOf(i16), bundle);
            Context applicationContext = getApplicationContext();
            StringWriter stringWriter3 = null;
            try {
                ThreadLocal threadLocal = a.f247108a;
                m2.j("MicroMsg.RiskScannerReportService", "Report scan triggering.", null);
                f.INSTANCE.idkeyStat(590L, 0L, 1L, true);
                ThreadLocal threadLocal2 = a.f247108a;
                boolean z16 = x8.f182599a;
                threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
                c.a(applicationContext, new b(this, bundle2));
            } catch (Throwable th6) {
                ThreadLocal threadLocal3 = a.f247108a;
                m2.j("MicroMsg.RiskScannerReportService", "Report an exception with message: %s", th6.getMessage());
                a.f247108a.remove();
                f fVar = f.INSTANCE;
                fVar.idkeyStat(590L, 4L, 1L, true);
                try {
                    stringWriter2 = new StringWriter();
                    try {
                        printWriter = new PrintWriter(stringWriter2);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    stringWriter = null;
                }
                try {
                    th6.printStackTrace(printWriter);
                    printWriter.flush();
                    fVar.e(14177, "-1," + stringWriter2.toString().replace(",", "##"), false, true);
                    try {
                        stringWriter2.close();
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    stringWriter3 = printWriter;
                    stringWriter = stringWriter3;
                    stringWriter3 = stringWriter2;
                    if (stringWriter3 != null) {
                        try {
                            stringWriter3.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    if (stringWriter != null) {
                        printWriter = stringWriter;
                        printWriter.close();
                    }
                    return;
                }
                try {
                    printWriter.close();
                } catch (Throwable unused6) {
                }
            }
        }
    }
}
