package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Objects;

/* loaded from: classes4.dex */
public class d implements ts1.b {
    public d(k kVar) {
    }

    @Override // ts1.b
    public void a(ts1.a aVar, long j16) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$3");
        Objects.toString(aVar);
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$3");
    }
}
