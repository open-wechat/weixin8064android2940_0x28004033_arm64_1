package sc;

import com.tencent.liteapp.report.WxaLiteAppStartReport;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class f extends HashMap {
    public f(WxaLiteAppStartReport wxaLiteAppStartReport) {
        put("codeCacheSwitch", String.valueOf(wxaLiteAppStartReport.H.codeCacheSwitch ? 1 : 0));
        put("codeCacheResult", String.valueOf(wxaLiteAppStartReport.H.codeCacheResult));
        put("hitSnapshotSwitch", String.valueOf(wxaLiteAppStartReport.H.hitSnapshotSwitch ? 1 : 0));
        put("snapshotRuntimeType", String.valueOf(wxaLiteAppStartReport.H.snapshotRuntimeType));
        put("isPreloadPage", String.valueOf(wxaLiteAppStartReport.f27543z ? 1 : 0));
        put("isPreloadEngine", String.valueOf(wxaLiteAppStartReport.f27537t ? 1 : 0));
    }
}
