package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f374863a;

    public c0(String str) {
        this.f374863a = str;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
            return true;
        }
        if (!(obj instanceof c0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f374863a, ((c0) obj).f374863a);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
        String str = this.f374863a;
        int iHashCode = str == null ? 0 : str.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
        String str = "AdFinderLiveProductInfo(numberRequestParams=" + this.f374863a + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveProductInfo");
        return str;
    }
}
