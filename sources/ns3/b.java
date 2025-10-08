package ns3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f314042a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f314043b;

    /* renamed from: c, reason: collision with root package name */
    public final int f314044c;

    /* renamed from: d, reason: collision with root package name */
    public final int f314045d;

    /* renamed from: e, reason: collision with root package name */
    public final String f314046e;

    /* renamed from: f, reason: collision with root package name */
    public final String f314047f;

    public b(String imageUrl, boolean z16, int i16, int i17, String str, String str2) {
        o.g(imageUrl, "imageUrl");
        this.f314042a = imageUrl;
        this.f314043b = z16;
        this.f314044c = i16;
        this.f314045d = i17;
        this.f314046e = str;
        this.f314047f = str2;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            return true;
        }
        if (!(obj instanceof b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            return false;
        }
        b bVar = (b) obj;
        if (!o.b(this.f314042a, bVar.f314042a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            return false;
        }
        if (this.f314043b != bVar.f314043b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            return false;
        }
        if (this.f314044c != bVar.f314044c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            return false;
        }
        if (this.f314045d != bVar.f314045d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            return false;
        }
        if (!o.b(this.f314046e, bVar.f314046e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            return false;
        }
        boolean zB = o.b(this.f314047f, bVar.f314047f);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
        int iHashCode = ((((((this.f314042a.hashCode() * 31) + Boolean.hashCode(this.f314043b)) * 31) + Integer.hashCode(this.f314044c)) * 31) + Integer.hashCode(this.f314045d)) * 31;
        String str = this.f314046e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f314047f;
        int iHashCode3 = iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
        return iHashCode3;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
        String str = "PanoramaData(imageUrl=" + this.f314042a + ", showLoading=" + this.f314043b + ", viewPortWidth=" + this.f314044c + ", viewPortHeight=" + this.f314045d + ", canvasKey=" + this.f314046e + ", componentId=" + this.f314047f + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
        return str;
    }
}
