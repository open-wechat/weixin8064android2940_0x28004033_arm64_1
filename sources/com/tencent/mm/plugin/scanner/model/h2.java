package com.tencent.mm.plugin.scanner.model;

import java.util.List;

/* loaded from: classes13.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final List f149585a;

    /* renamed from: b, reason: collision with root package name */
    public final long f149586b;

    /* renamed from: c, reason: collision with root package name */
    public long f149587c;

    /* renamed from: d, reason: collision with root package name */
    public long f149588d;

    /* renamed from: e, reason: collision with root package name */
    public long f149589e;

    /* renamed from: f, reason: collision with root package name */
    public long f149590f;

    /* renamed from: g, reason: collision with root package name */
    public long f149591g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f149592h;

    public h2(List codeResultList, long j16) {
        kotlin.jvm.internal.o.g(codeResultList, "codeResultList");
        this.f149585a = codeResultList;
        this.f149586b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return kotlin.jvm.internal.o.b(this.f149585a, h2Var.f149585a) && this.f149586b == h2Var.f149586b;
    }

    public int hashCode() {
        return (this.f149585a.hashCode() * 31) + Long.hashCode(this.f149586b);
    }

    public String toString() {
        return "ScanMultiCodeReportInfo(codeResultList=" + this.f149585a + ", scanCost=" + this.f149586b + ')';
    }
}
