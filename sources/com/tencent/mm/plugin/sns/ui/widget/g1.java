package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f161276a;

    /* renamed from: b, reason: collision with root package name */
    public final int f161277b;

    /* renamed from: c, reason: collision with root package name */
    public int f161278c;

    /* renamed from: d, reason: collision with root package name */
    public int f161279d;

    /* renamed from: e, reason: collision with root package name */
    public final int f161280e;

    /* renamed from: f, reason: collision with root package name */
    public int f161281f;

    /* renamed from: g, reason: collision with root package name */
    public int f161282g;

    public g1(String cmtId, int i16, int i17, int i18, int i19, int i26, int i27, int i28, kotlin.jvm.internal.i iVar) {
        i16 = (i28 & 2) != 0 ? 0 : i16;
        i17 = (i28 & 4) != 0 ? 0 : i17;
        i18 = (i28 & 8) != 0 ? 0 : i18;
        i26 = (i28 & 32) != 0 ? 0 : i26;
        i27 = (i28 & 64) != 0 ? 0 : i27;
        kotlin.jvm.internal.o.g(cmtId, "cmtId");
        this.f161276a = cmtId;
        this.f161277b = i16;
        this.f161278c = i17;
        this.f161279d = i18;
        this.f161280e = i19;
        this.f161281f = i26;
        this.f161282g = i27;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            return true;
        }
        if (!(obj instanceof g1)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            return false;
        }
        g1 g1Var = (g1) obj;
        if (!kotlin.jvm.internal.o.b(this.f161276a, g1Var.f161276a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            return false;
        }
        if (this.f161277b != g1Var.f161277b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            return false;
        }
        if (this.f161278c != g1Var.f161278c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            return false;
        }
        if (this.f161279d != g1Var.f161279d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            return false;
        }
        if (this.f161280e != g1Var.f161280e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            return false;
        }
        if (this.f161281f != g1Var.f161281f) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
            return false;
        }
        int i16 = this.f161282g;
        int i17 = g1Var.f161282g;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
        int iHashCode = (((((((((((this.f161276a.hashCode() * 31) + Integer.hashCode(this.f161277b)) * 31) + Integer.hashCode(this.f161278c)) * 31) + Integer.hashCode(this.f161279d)) * 31) + Integer.hashCode(this.f161280e)) * 31) + Integer.hashCode(this.f161281f)) * 31) + Integer.hashCode(this.f161282g);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
        String str = "SnsCmtReportItem(cmtId=" + this.f161276a + ", contentLength=" + this.f161277b + ", expCnt=" + this.f161278c + ", clkCnt=" + this.f161279d + ", cmtType=" + this.f161280e + ", clkEmoCnt=" + this.f161281f + ", clkPicCnt=" + this.f161282g + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.SnsCmtReportItem");
        return str;
    }
}
