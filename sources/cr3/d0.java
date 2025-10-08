package cr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* loaded from: classes4.dex */
public final class d0 extends th5.a implements q0 {
    public d0(p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$special$$inlined$CoroutineExceptionHandler$1");
        m2.e("DownloadHelper", "error = ".concat(oh5.a.b(th6)), null);
        pw3.p.c("downloadHelper", th6);
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$special$$inlined$CoroutineExceptionHandler$1");
    }
}
