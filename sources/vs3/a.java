package vs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f385886d;

    public a(d dVar) {
        this.f385886d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester$1");
        try {
            d dVar = this.f385886d;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
            dVar.getClass();
            SnsMethodCalculate.markStartTimeMs("doCallbackForTimeout", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
            dVar.d(3, "get_location:timeout", 0.0d, 0.0d, 0.0d, 0.0d);
            SnsMethodCalculate.markEndTimeMs("doCallbackForTimeout", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester$1");
    }
}
