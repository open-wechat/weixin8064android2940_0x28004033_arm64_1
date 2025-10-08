package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f306782a;

    public p(String str) {
        this.f306782a = str;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getNumberTitle", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
        SnsMethodCalculate.markEndTimeMs("getNumberTitle", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
        return this.f306782a;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
            return true;
        }
        if (!(obj instanceof p)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f306782a, ((p) obj).f306782a);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
        String str = this.f306782a;
        int iHashCode = str == null ? 0 : str.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
        String str = "AdContinuousCountWording(numberTitle=" + this.f306782a + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountWording");
        return str;
    }
}
