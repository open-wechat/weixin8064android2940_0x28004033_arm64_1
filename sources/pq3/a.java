package pq3;

import com.tencent.mm.plugin.sight.base.ABAPrams;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f329875a;

    /* renamed from: b, reason: collision with root package name */
    public final int f329876b;

    /* renamed from: c, reason: collision with root package name */
    public final int f329877c;

    /* renamed from: d, reason: collision with root package name */
    public final int f329878d;

    /* renamed from: e, reason: collision with root package name */
    public final ABAPrams f329879e;

    public a(int i16, int i17, int i18, int i19, ABAPrams aBAPrams) {
        this.f329875a = i16;
        this.f329876b = i17;
        this.f329877c = i18;
        this.f329878d = i19;
        this.f329879e = aBAPrams;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getBitrate", "com.tencent.mm.plugin.sns.ABAResult");
        SnsMethodCalculate.markEndTimeMs("getBitrate", "com.tencent.mm.plugin.sns.ABAResult");
        return this.f329878d;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ABAResult");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAResult");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAResult");
            return false;
        }
        a aVar = (a) obj;
        if (this.f329875a != aVar.f329875a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAResult");
            return false;
        }
        if (this.f329876b != aVar.f329876b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAResult");
            return false;
        }
        if (this.f329877c != aVar.f329877c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAResult");
            return false;
        }
        if (this.f329878d != aVar.f329878d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAResult");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(this.f329879e, aVar.f329879e);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ABAResult");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ABAResult");
        int iHashCode = ((((((Integer.hashCode(this.f329875a) * 31) + Integer.hashCode(this.f329876b)) * 31) + Integer.hashCode(this.f329877c)) * 31) + Integer.hashCode(this.f329878d)) * 31;
        ABAPrams aBAPrams = this.f329879e;
        int iHashCode2 = iHashCode + (aBAPrams == null ? 0 : aBAPrams.hashCode());
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ABAResult");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ABAResult");
        String str = "ABAResult(errCode=" + this.f329875a + ", width=" + this.f329876b + ", height=" + this.f329877c + ", bitrate=" + this.f329878d + ", abaParams=" + this.f329879e + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ABAResult");
        return str;
    }
}
