package nx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w0 {

    /* renamed from: a, reason: collision with root package name */
    public String f315236a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f315237b = "";

    /* renamed from: c, reason: collision with root package name */
    public float f315238c;

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdlandingRadarChartInfo$Item");
        if (obj == this) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdlandingRadarChartInfo$Item");
            return true;
        }
        if (!(obj instanceof w0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdlandingRadarChartInfo$Item");
            return false;
        }
        w0 w0Var = (w0) obj;
        boolean z16 = w0Var.f315236a.equals(this.f315236a) && w0Var.f315237b.equals(this.f315237b) && w0Var.f315238c == this.f315238c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdlandingRadarChartInfo$Item");
        return z16;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdlandingRadarChartInfo$Item");
        int iHashCode = (int) (this.f315236a.hashCode() + this.f315237b.hashCode() + this.f315238c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdlandingRadarChartInfo$Item");
        return iHashCode;
    }
}
