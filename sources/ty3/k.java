package ty3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f368178a;

    /* renamed from: b, reason: collision with root package name */
    public final String f368179b;

    /* renamed from: c, reason: collision with root package name */
    public final long f368180c;

    public k(int i16, String session, long j16) {
        kotlin.jvm.internal.o.g(session, "session");
        this.f368178a = i16;
        this.f368179b = session;
        this.f368180c = j16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
            return true;
        }
        if (!(obj instanceof k)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
            return false;
        }
        k kVar = (k) obj;
        if (this.f368178a != kVar.f368178a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f368179b, kVar.f368179b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
            return false;
        }
        long j16 = this.f368180c;
        long j17 = kVar.f368180c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
        return j16 == j17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
        int iHashCode = (((Integer.hashCode(this.f368178a) * 31) + this.f368179b.hashCode()) * 31) + Long.hashCode(this.f368180c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
        String str = "FlexibleReportData(scene=" + this.f368178a + ", session=" + this.f368179b + ", sessionTimestamp=" + this.f368180c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleReportData");
        return str;
    }
}
