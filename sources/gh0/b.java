package gh0;

import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.mm.lib.riskscanner.RiskScannerReqBufferService;
import com.tencent.mm.plugin.appbrand.jsapi.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ql3.f;

/* loaded from: classes11.dex */
public class b implements mc5.b {

    /* renamed from: a */
    public final /* synthetic */ Bundle f247109a;

    public b(RiskScannerReqBufferService riskScannerReqBufferService, Bundle bundle) {
        this.f247109a = bundle;
    }

    public void a(int i16, byte[] bArr) {
        ThreadLocal threadLocal = a.f247108a;
        m2.j("MicroMsg.RiskScannerReportService", "Report scan result, %d", Integer.valueOf(i16));
        if (i16 == -10) {
            f.INSTANCE.idkeyStat(590L, 2L, 1L, true);
        } else if (i16 != 0) {
            f.INSTANCE.idkeyStat(590L, 3L, 1L, true);
        } else {
            Long l16 = (Long) a.f247108a.get();
            if (l16 != null) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - l16.longValue();
                m2.j("MicroMsg.RiskScannerReportService", "Scan cost: %d ms", Long.valueOf(jElapsedRealtime));
                f.INSTANCE.m(o1.CTRL_INDEX, 5, 1, (int) jElapsedRealtime, true);
            } else {
                f.INSTANCE.idkeyStat(590L, 1L, 1L, true);
            }
        }
        if (i16 != 0 || bArr == null) {
            return;
        }
        Bundle bundle = this.f247109a;
        bundle.putInt("errCode", i16);
        bundle.putByteArray("reqBufferBase64", bArr);
    }
}
