package sc3;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import vn.w0;

/* loaded from: classes9.dex */
public class f implements Runnable {
    public f(g gVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "system_config_prefs", 4);
        if (SystemClock.elapsedRealtime() - r4Var.getLong("NFC_REPORT_TIME", 0L) > 86400000) {
            int iA = qc3.a.c().a(a3.f181960a);
            int i16 = iA == 0 ? 0 : 1;
            boolean zA = b61.d.a();
            m2.j("MicroMsg.SubCoreCpuCard", "NFC report isSupportNFC: %d, isSupportHCE: %d", Integer.valueOf(i16), Integer.valueOf(zA ? 1 : 0));
            g0.INSTANCE.c(12779, w0.g(true), Integer.valueOf(i16), Integer.valueOf(zA ? 1 : 0));
            r4Var.putLong("NFC_REPORT_TIME", SystemClock.elapsedRealtime());
            m2.j("MicroMsg.SubCoreCpuCard", "doNFCReport status = " + iA, null);
        }
    }
}
