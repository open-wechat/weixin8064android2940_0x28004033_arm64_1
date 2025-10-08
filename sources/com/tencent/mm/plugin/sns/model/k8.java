package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k8 {

    /* renamed from: g */
    public static final j8 f154608g = new j8(null);

    /* renamed from: a */
    public final String f154609a;

    /* renamed from: b */
    public long f154610b;

    /* renamed from: c */
    public long f154611c;

    /* renamed from: d */
    public int f154612d;

    /* renamed from: e */
    public long f154613e;

    /* renamed from: f */
    public int f154614f;

    public k8(String userName, long j16, long j17, int i16, long j18, int i17) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f154609a = userName;
        this.f154610b = j16;
        this.f154611c = j17;
        this.f154612d = i16;
        this.f154613e = j18;
        this.f154614f = i17;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getClickFeedCount", "com.tencent.mm.plugin.sns.model.WsFoldData");
        int i16 = this.f154612d;
        SnsMethodCalculate.markEndTimeMs("getClickFeedCount", "com.tencent.mm.plugin.sns.model.WsFoldData");
        return i16;
    }

    public final long b() {
        SnsMethodCalculate.markStartTimeMs("getLastUnFoldTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
        long j16 = this.f154610b;
        SnsMethodCalculate.markEndTimeMs("getLastUnFoldTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
        return j16;
    }

    public final void c(long j16) {
        SnsMethodCalculate.markStartTimeMs("setLastUnFoldTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
        this.f154610b = j16;
        SnsMethodCalculate.markEndTimeMs("setLastUnFoldTime", "com.tencent.mm.plugin.sns.model.WsFoldData");
    }

    public final void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("setReportScene", "com.tencent.mm.plugin.sns.model.WsFoldData");
        this.f154614f = i16;
        SnsMethodCalculate.markEndTimeMs("setReportScene", "com.tencent.mm.plugin.sns.model.WsFoldData");
    }

    public final void e(long j16) {
        SnsMethodCalculate.markStartTimeMs("setSnsId", "com.tencent.mm.plugin.sns.model.WsFoldData");
        this.f154613e = j16;
        SnsMethodCalculate.markEndTimeMs("setSnsId", "com.tencent.mm.plugin.sns.model.WsFoldData");
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
            return true;
        }
        if (!(obj instanceof k8)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
            return false;
        }
        k8 k8Var = (k8) obj;
        if (!kotlin.jvm.internal.o.b(this.f154609a, k8Var.f154609a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
            return false;
        }
        if (this.f154610b != k8Var.f154610b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
            return false;
        }
        if (this.f154611c != k8Var.f154611c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
            return false;
        }
        if (this.f154612d != k8Var.f154612d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
            return false;
        }
        if (this.f154613e != k8Var.f154613e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
            return false;
        }
        int i16 = this.f154614f;
        int i17 = k8Var.f154614f;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.model.WsFoldData");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.model.WsFoldData");
        int iHashCode = (((((((((this.f154609a.hashCode() * 31) + Long.hashCode(this.f154610b)) * 31) + Long.hashCode(this.f154611c)) * 31) + Integer.hashCode(this.f154612d)) * 31) + Long.hashCode(this.f154613e)) * 31) + Integer.hashCode(this.f154614f);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.model.WsFoldData");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
        String str = this.f154609a + ',' + this.f154610b + ',' + this.f154611c + ',' + this.f154612d + ',' + this.f154613e + ',' + this.f154614f;
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.WsFoldData");
        return str;
    }
}
