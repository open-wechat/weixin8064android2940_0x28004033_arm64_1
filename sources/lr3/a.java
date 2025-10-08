package lr3;

import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public interface a {
    static /* synthetic */ void a(a aVar, boolean z16, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onHalfScreenBtnClick$default", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$HalfScreenBtnClick");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onHalfScreenBtnClick");
            SnsMethodCalculate.markEndTimeMs("onHalfScreenBtnClick$default", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$HalfScreenBtnClick");
            throw unsupportedOperationException;
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        ((DownloadHelper) aVar).l(z16);
        SnsMethodCalculate.markEndTimeMs("onHalfScreenBtnClick$default", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$HalfScreenBtnClick");
    }
}
