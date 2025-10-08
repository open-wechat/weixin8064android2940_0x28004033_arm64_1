package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.lk2;

/* loaded from: classes9.dex */
public final class c5 {

    /* renamed from: a, reason: collision with root package name */
    public final lk2 f99628a;

    /* renamed from: b, reason: collision with root package name */
    public final String f99629b;

    /* renamed from: c, reason: collision with root package name */
    public final String f99630c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f99631d;

    /* renamed from: e, reason: collision with root package name */
    public final long f99632e;

    public c5(lk2 lk2Var, String entrancePath, String reportExtInfo, Boolean bool, long j16) {
        kotlin.jvm.internal.o.g(entrancePath, "entrancePath");
        kotlin.jvm.internal.o.g(reportExtInfo, "reportExtInfo");
        this.f99628a = lk2Var;
        this.f99629b = entrancePath;
        this.f99630c = reportExtInfo;
        this.f99631d = bool;
        this.f99632e = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5)) {
            return false;
        }
        c5 c5Var = (c5) obj;
        return kotlin.jvm.internal.o.b(this.f99628a, c5Var.f99628a) && kotlin.jvm.internal.o.b(this.f99629b, c5Var.f99629b) && kotlin.jvm.internal.o.b(this.f99630c, c5Var.f99630c) && kotlin.jvm.internal.o.b(this.f99631d, c5Var.f99631d) && this.f99632e == c5Var.f99632e;
    }

    public int hashCode() {
        lk2 lk2Var = this.f99628a;
        int iHashCode = (((((lk2Var == null ? 0 : lk2Var.hashCode()) * 31) + this.f99629b.hashCode()) * 31) + this.f99630c.hashCode()) * 31;
        Boolean bool = this.f99631d;
        return ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + Long.hashCode(this.f99632e);
    }

    public String toString() {
        return "ReportInfo(ctrlInfo=" + this.f99628a + ", entrancePath=" + this.f99629b + ", reportExtInfo=" + this.f99630c + ", is_exempt_nm_control=" + this.f99631d + ", feedId=" + this.f99632e + ')';
    }
}
