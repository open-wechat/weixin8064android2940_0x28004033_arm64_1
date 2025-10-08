package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f306610a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f306611b;

    /* renamed from: c, reason: collision with root package name */
    public final cr3.a f306612c;

    public b(String str, boolean z16, cr3.a aVar) {
        this.f306610a = str;
        this.f306611b = z16;
        this.f306612c = aVar;
    }

    public final cr3.a a() {
        SnsMethodCalculate.markStartTimeMs("getData", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
        SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
        return this.f306612c;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
            return true;
        }
        if (!(obj instanceof b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
            return false;
        }
        b bVar = (b) obj;
        if (!kotlin.jvm.internal.o.b(this.f306610a, bVar.f306610a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
            return false;
        }
        if (this.f306611b != bVar.f306611b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f306612c, bVar.f306612c);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
        String str = this.f306610a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.f306611b)) * 31;
        cr3.a aVar = this.f306612c;
        int iHashCode2 = iHashCode + (aVar != null ? aVar.hashCode() : 0);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
        String str = "AdComplianceData(snsId=" + this.f306610a + ", shouldShow=" + this.f306611b + ", data=" + this.f306612c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.model.AdComplianceData");
        return str;
    }

    public /* synthetic */ b(String str, boolean z16, cr3.a aVar, int i16, kotlin.jvm.internal.i iVar) {
        this(str, z16, (i16 & 4) != 0 ? null : aVar);
    }
}
