package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f329898a;

    /* renamed from: b, reason: collision with root package name */
    public final long f329899b;

    /* renamed from: c, reason: collision with root package name */
    public final long f329900c;

    public b(String path, long j16, long j17) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f329898a = path;
        this.f329899b = j16;
        this.f329900c = j17;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ABAVideoInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAVideoInfo");
            return true;
        }
        if (!(obj instanceof b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAVideoInfo");
            return false;
        }
        b bVar = (b) obj;
        if (!kotlin.jvm.internal.o.b(this.f329898a, bVar.f329898a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAVideoInfo");
            return false;
        }
        if (this.f329899b != bVar.f329899b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAVideoInfo");
            return false;
        }
        long j16 = this.f329900c;
        long j17 = bVar.f329900c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAVideoInfo");
        return j16 == j17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ABAVideoInfo");
        int iHashCode = (((this.f329898a.hashCode() * 31) + Long.hashCode(this.f329899b)) * 31) + Long.hashCode(this.f329900c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ABAVideoInfo");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ABAVideoInfo");
        String str = "ABAVideoInfo(path=" + this.f329898a + ", videoStart=" + this.f329899b + ", videoEnd=" + this.f329900c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ABAVideoInfo");
        return str;
    }
}
