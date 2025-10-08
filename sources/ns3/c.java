package ns3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import pw3.p;
import th5.l;

/* loaded from: classes4.dex */
public final class c extends th5.a implements q0 {
    public c(p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$$inlined$CoroutineExceptionHandler$1");
        p.c("download image failed!", th6);
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$$inlined$CoroutineExceptionHandler$1");
    }
}
