package ez3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f224717a;

    /* renamed from: b, reason: collision with root package name */
    public final long f224718b;

    /* renamed from: c, reason: collision with root package name */
    public final long f224719c;

    /* renamed from: d, reason: collision with root package name */
    public final long f224720d;

    /* renamed from: e, reason: collision with root package name */
    public final long f224721e;

    /* renamed from: f, reason: collision with root package name */
    public final long f224722f;

    /* renamed from: g, reason: collision with root package name */
    public final int f224723g;

    /* renamed from: h, reason: collision with root package name */
    public final long f224724h;

    public r(boolean z16, long j16, long j17, long j18, long j19, long j26, long j27, int i16, long j28) {
        this.f224717a = j16;
        this.f224718b = j17;
        this.f224719c = j18;
        this.f224720d = j19;
        this.f224721e = j26;
        this.f224722f = j27;
        this.f224723g = i16;
        this.f224724h = j28;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return true;
        }
        if (!(obj instanceof r)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return false;
        }
        r rVar = (r) obj;
        rVar.getClass();
        if (this.f224717a != rVar.f224717a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return false;
        }
        if (this.f224718b != rVar.f224718b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return false;
        }
        if (this.f224719c != rVar.f224719c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return false;
        }
        if (this.f224720d != rVar.f224720d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return false;
        }
        if (this.f224721e != rVar.f224721e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return false;
        }
        if (this.f224722f != rVar.f224722f) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return false;
        }
        if (this.f224723g != rVar.f224723g) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
            return false;
        }
        long j16 = this.f224724h;
        long j17 = rVar.f224724h;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        return j16 == j17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        int iHashCode = (((((((((((((((Boolean.hashCode(true) * 31) + Long.hashCode(this.f224717a)) * 31) + Long.hashCode(this.f224718b)) * 31) + Long.hashCode(this.f224719c)) * 31) + Long.hashCode(this.f224720d)) * 31) + Long.hashCode(this.f224721e)) * 31) + Long.hashCode(this.f224722f)) * 31) + Integer.hashCode(this.f224723g)) * 31) + Long.hashCode(this.f224724h);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        String str = "SnsUnReadConfig(jumpEnable=true, jumpMinInterval=" + this.f224717a + ", jumpMaxInterval=" + this.f224718b + ", jumpMinFeedsCount=" + this.f224719c + ", jumpMinFeedsGapCount=" + this.f224720d + ", jumpNotWsPercent=" + this.f224721e + ", jumpReadContinuousCount=" + this.f224722f + ", jumpIndicatorIndexOffset=" + this.f224723g + ", jumpIndicatorExposeInterval=" + this.f224724h + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        return str;
    }
}
