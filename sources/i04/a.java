package i04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public long f265994a;

    /* renamed from: b, reason: collision with root package name */
    public int f265995b;

    /* renamed from: c, reason: collision with root package name */
    public long f265996c;

    /* renamed from: d, reason: collision with root package name */
    public long f265997d;

    /* renamed from: e, reason: collision with root package name */
    public int f265998e;

    /* renamed from: f, reason: collision with root package name */
    public long f265999f;

    /* renamed from: g, reason: collision with root package name */
    public int f266000g;

    /* renamed from: h, reason: collision with root package name */
    public int f266001h;

    public a(long j16, int i16, long j17, long j18, int i17, long j19, int i18, int i19, int i26, i iVar) {
        long j26 = (i26 & 1) != 0 ? 0L : j16;
        int i27 = (i26 & 2) != 0 ? 0 : i16;
        long j27 = (i26 & 4) != 0 ? 0L : j17;
        long j28 = (i26 & 8) != 0 ? 0L : j18;
        int i28 = (i26 & 16) != 0 ? 0 : i17;
        long j29 = (i26 & 32) == 0 ? j19 : 0L;
        int i29 = (i26 & 64) != 0 ? 0 : i18;
        int i36 = (i26 & 128) == 0 ? i19 : 0;
        this.f265994a = j26;
        this.f265995b = i27;
        this.f265996c = j27;
        this.f265997d = j28;
        this.f265998e = i28;
        this.f265999f = j29;
        this.f266000g = i29;
        this.f266001h = i36;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return false;
        }
        a aVar = (a) obj;
        if (this.f265994a != aVar.f265994a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return false;
        }
        if (this.f265995b != aVar.f265995b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return false;
        }
        if (this.f265996c != aVar.f265996c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return false;
        }
        if (this.f265997d != aVar.f265997d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return false;
        }
        if (this.f265998e != aVar.f265998e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return false;
        }
        if (this.f265999f != aVar.f265999f) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return false;
        }
        if (this.f266000g != aVar.f266000g) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
            return false;
        }
        int i16 = this.f266001h;
        int i17 = aVar.f266001h;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        int iHashCode = (((((((((((((Long.hashCode(this.f265994a) * 31) + Integer.hashCode(this.f265995b)) * 31) + Long.hashCode(this.f265996c)) * 31) + Long.hashCode(this.f265997d)) * 31) + Integer.hashCode(this.f265998e)) * 31) + Long.hashCode(this.f265999f)) * 31) + Integer.hashCode(this.f266000g)) * 31) + Integer.hashCode(this.f266001h);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        return iHashCode;
    }

    public String toString() {
        String str;
        long j16;
        long j17;
        long j18;
        long j19;
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.monitor.JankModel");
        long j26 = this.f265994a;
        long j27 = this.f265996c;
        long j28 = j26 - j27;
        int i16 = this.f265998e;
        int i17 = i16 - this.f266000g;
        long j29 = this.f265999f;
        long j36 = this.f265997d;
        long j37 = j29 - j36;
        if (j29 > 0) {
            str = "com.tencent.mm.plugin.sns.ui.monitor.JankModel";
            j16 = j28;
            j17 = (100 * j36) / j29;
        } else {
            str = "com.tencent.mm.plugin.sns.ui.monitor.JankModel";
            j16 = j28;
            j17 = -1;
        }
        if (j27 > 0) {
            j18 = j17;
            j19 = (this.f266001h * 1000) / j27;
        } else {
            j18 = j17;
            j19 = -1;
        }
        if (j29 > 0) {
            long j38 = (i16 * 1000) / j29;
        }
        long j39 = i16 > 0 ? j29 / i16 : -1L;
        if (j36 > 0) {
            long j46 = (r8 * 1000) / j36;
        }
        if (j37 > 0) {
            long j47 = (i17 * 1000) / j37;
        }
        StringBuilder sb6 = new StringBuilder("\u603b\u505c\u7559\u65f6\u957f:");
        sb6.append(this.f265994a);
        sb6.append(" ms, \u6ed1\u52a8\u65f6\u957f:");
        sb6.append(this.f265996c);
        sb6.append("ms(");
        long j48 = 100;
        sb6.append((this.f265996c * j48) / this.f265994a);
        sb6.append("%) \u9759\u6b62\u65f6\u957f:");
        long j49 = j16;
        sb6.append(j49);
        sb6.append("ms\n\u7d2f\u8ba1\u5361\u987f\u65f6\u957f:");
        sb6.append(j39);
        sb6.append("ms(");
        sb6.append((j48 * j39) / this.f265994a);
        sb6.append("%) \u6ed1\u52a8\u5361\u987f\u65f6\u957f:");
        sb6.append(this.f265997d);
        sb6.append("ms(");
        sb6.append(j18);
        sb6.append("%) \u9759\u6b62\u5361\u987f\u65f6\u957f:");
        sb6.append(j39 - this.f265997d);
        sb6.append("ms\n\u603b\u5e27\u6570:");
        sb6.append(this.f265995b);
        sb6.append(",\u6b63\u5e38\u5e27\u6570:");
        sb6.append(this.f265995b - this.f265998e);
        sb6.append(",\u5361\u987f\u5e27\u6570=");
        sb6.append(this.f265998e);
        sb6.append(",\u9759\u6b62\u5e27\u6570:");
        sb6.append(this.f265995b - this.f266001h);
        sb6.append(",\u6ed1\u52a8\u5e27\u6570:");
        sb6.append(this.f266001h);
        sb6.append("\n\u9875\u9762\u5e73\u5747\u5e27\u7387:");
        sb6.append((this.f265995b * 1000) / this.f265994a);
        sb6.append(",\u5e27\u5747\u8017\u65f6:");
        sb6.append((this.f265995b * 1000) / this.f265994a);
        sb6.append("ms \u9759\u6b62\u5e27\u7387:");
        sb6.append(((this.f265995b - this.f266001h) * 1000) / j49);
        sb6.append(" \u6ed1\u52a8\u5e27\u7387:");
        sb6.append(j19);
        sb6.append(" \n");
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("toString", str);
        return string;
    }
}
