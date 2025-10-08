package vs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f385887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f385888e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f385889f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f385890g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f385891h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ double f385892i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d f385893m;

    public b(d dVar, int i16, String str, double d16, double d17, double d18, double d19) {
        this.f385893m = dVar;
        this.f385887d = i16;
        this.f385888e = str;
        this.f385889f = d16;
        this.f385890g = d17;
        this.f385891h = d18;
        this.f385892i = d19;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester$2");
        try {
            d dVar = this.f385893m;
            int i16 = this.f385887d;
            String str = this.f385888e;
            double d16 = this.f385889f;
            double d17 = this.f385890g;
            double d18 = this.f385891h;
            double d19 = this.f385892i;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
            dVar.c(i16, str, d16, d17, d18, d19);
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester$2");
    }
}
