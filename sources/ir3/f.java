package ir3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes4.dex */
public final class f implements y0 {

    /* renamed from: d */
    public final /* synthetic */ g f272191d;

    public f(g gVar) {
        this.f272191d = gVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper$showBottomSheet$3");
        g gVar = this.f272191d;
        pw3.c cVarE = gVar.e();
        if (cVarE != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("getMLoadFinishTime", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            long j16 = gVar.f299370w;
            SnsMethodCalculate.markEndTimeMs("getMLoadFinishTime", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            cVarE.a((int) (jCurrentTimeMillis - j16));
        }
        nr3.z.n(gVar.e());
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.halfscreen.AdDownloadAppHalfScreenHelper$showBottomSheet$3");
    }
}
