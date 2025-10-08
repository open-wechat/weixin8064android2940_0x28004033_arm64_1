package xw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public b f427971a;

    /* renamed from: b, reason: collision with root package name */
    public final long f427972b;

    /* renamed from: c, reason: collision with root package name */
    public long f427973c;

    public a(b predictType, long j16, long j17) {
        kotlin.jvm.internal.o.g(predictType, "predictType");
        this.f427971a = predictType;
        this.f427972b = j16;
        this.f427973c = j17;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
            return false;
        }
        a aVar = (a) obj;
        if (this.f427971a != aVar.f427971a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
            return false;
        }
        if (this.f427972b != aVar.f427972b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
            return false;
        }
        long j16 = this.f427973c;
        long j17 = aVar.f427973c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
        return j16 == j17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
        int iHashCode = (((this.f427971a.hashCode() * 31) + Long.hashCode(this.f427972b)) * 31) + Long.hashCode(this.f427973c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
        String str = "KaraPredictItem(predictType=" + this.f427971a + ", predictStartTime=" + this.f427972b + ", predictCost=" + this.f427973c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.config.KaraPredictItem");
        return str;
    }
}
