package nx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    public String f315247a;

    /* renamed from: b, reason: collision with root package name */
    public float f315248b;

    /* renamed from: c, reason: collision with root package name */
    public float f315249c;

    /* renamed from: d, reason: collision with root package name */
    public float f315250d;

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.PageDownIconInfo");
        if (obj == this) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.PageDownIconInfo");
            return true;
        }
        if (!(obj instanceof z0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.PageDownIconInfo");
            return false;
        }
        z0 z0Var = (z0) obj;
        boolean z16 = z0Var.f315247a.equals(this.f315247a) && z0Var.f315248b == this.f315248b && z0Var.f315249c == this.f315249c && z0Var.f315250d == this.f315250d;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.PageDownIconInfo");
        return z16;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.PageDownIconInfo");
        int iHashCode = super.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.PageDownIconInfo");
        return iHashCode;
    }
}
