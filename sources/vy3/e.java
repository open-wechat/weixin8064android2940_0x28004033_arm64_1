package vy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public long f387208a;

    /* renamed from: b, reason: collision with root package name */
    public int f387209b;

    /* renamed from: c, reason: collision with root package name */
    public long f387210c;

    /* renamed from: d, reason: collision with root package name */
    public long f387211d;

    /* renamed from: e, reason: collision with root package name */
    public int f387212e;

    /* renamed from: f, reason: collision with root package name */
    public long f387213f;

    /* renamed from: g, reason: collision with root package name */
    public int f387214g;

    /* renamed from: h, reason: collision with root package name */
    public int f387215h;

    public e(long j16, int i16, long j17, long j18, int i17, long j19, int i18, int i19, int i26, i iVar) {
        long j26 = (i26 & 1) != 0 ? 0L : j16;
        int i27 = (i26 & 2) != 0 ? 0 : i16;
        long j27 = (i26 & 4) != 0 ? 0L : j17;
        long j28 = (i26 & 8) != 0 ? 0L : j18;
        int i28 = (i26 & 16) != 0 ? 0 : i17;
        long j29 = (i26 & 32) == 0 ? j19 : 0L;
        int i29 = (i26 & 64) != 0 ? 0 : i18;
        int i36 = (i26 & 128) == 0 ? i19 : 0;
        this.f387208a = j26;
        this.f387209b = i27;
        this.f387210c = j27;
        this.f387211d = j28;
        this.f387212e = i28;
        this.f387213f = j29;
        this.f387214g = i29;
        this.f387215h = i36;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return true;
        }
        if (!(obj instanceof e)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return false;
        }
        e eVar = (e) obj;
        if (this.f387208a != eVar.f387208a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return false;
        }
        if (this.f387209b != eVar.f387209b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return false;
        }
        if (this.f387210c != eVar.f387210c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return false;
        }
        if (this.f387211d != eVar.f387211d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return false;
        }
        if (this.f387212e != eVar.f387212e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return false;
        }
        if (this.f387213f != eVar.f387213f) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return false;
        }
        if (this.f387214g != eVar.f387214g) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            return false;
        }
        int i16 = this.f387215h;
        int i17 = eVar.f387215h;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        int iHashCode = (((((((((((((Long.hashCode(this.f387208a) * 31) + Integer.hashCode(this.f387209b)) * 31) + Long.hashCode(this.f387210c)) * 31) + Long.hashCode(this.f387211d)) * 31) + Integer.hashCode(this.f387212e)) * 31) + Long.hashCode(this.f387213f)) * 31) + Integer.hashCode(this.f387214g)) * 31) + Integer.hashCode(this.f387215h);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        StringBuffer stringBuffer = new StringBuffer();
        long j16 = this.f387208a;
        long j17 = this.f387210c;
        long j18 = j16 - j17;
        long j19 = j18 > 0 ? ((this.f387209b - this.f387215h) * 1000) / j18 : -1L;
        long j26 = j17 > 0 ? (this.f387215h * 1000) / j17 : -1L;
        stringBuffer.append("total time:" + this.f387208a + " ms,scroll time:" + this.f387210c + " ms,idle time:" + j18 + '\n');
        stringBuffer.append("total jank time:" + this.f387213f + " ms, scroll jank time:" + this.f387211d + " ms,idle jank time:" + (this.f387213f - this.f387211d) + " ms\n");
        stringBuffer.append("total frame:" + this.f387209b + " ,janke frame:" + this.f387212e + " scroll frame:" + this.f387215h + '\n');
        StringBuilder sb6 = new StringBuilder("scroll fps:");
        sb6.append(j26);
        sb6.append(" ,idle fps:");
        sb6.append(j19);
        sb6.append('\n');
        stringBuffer.append(sb6.toString());
        String string = stringBuffer.toString();
        o.f(string, "toString(...)");
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        return string;
    }
}
