package vs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import ru0.p;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f385900d;

    public e(f fVar) {
        this.f385900d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f385900d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester$1");
        try {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
            ru0.e eVar = fVar.f385904g;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
            ((p) eVar).k(fVar);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester$1");
    }
}
