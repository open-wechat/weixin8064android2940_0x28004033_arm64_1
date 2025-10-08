package com.tencent.mm.plugin.appbrand.backgroundfetch;

/* loaded from: classes8.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public String f72448a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f72449b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f72450c = "";

    /* renamed from: d, reason: collision with root package name */
    public int f72451d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f72452e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f72453f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f72454g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f72455h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f72456i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f72457j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f72458k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f72459l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f72460m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f72461n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f72462o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f72463p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f72464q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f72465r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f72466s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f72467t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f72468u = 0;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.o.b(this.f72448a, o0Var.f72448a) && kotlin.jvm.internal.o.b(this.f72449b, o0Var.f72449b) && kotlin.jvm.internal.o.b(this.f72450c, o0Var.f72450c) && this.f72451d == o0Var.f72451d && this.f72452e == o0Var.f72452e && this.f72453f == o0Var.f72453f && this.f72454g == o0Var.f72454g && kotlin.jvm.internal.o.b(this.f72455h, o0Var.f72455h) && this.f72456i == o0Var.f72456i && this.f72457j == o0Var.f72457j && this.f72458k == o0Var.f72458k && this.f72459l == o0Var.f72459l && this.f72460m == o0Var.f72460m && this.f72461n == o0Var.f72461n && this.f72462o == o0Var.f72462o && this.f72463p == o0Var.f72463p && this.f72464q == o0Var.f72464q && this.f72465r == o0Var.f72465r && this.f72466s == o0Var.f72466s && this.f72467t == o0Var.f72467t && this.f72468u == o0Var.f72468u;
    }

    public int hashCode() {
        String str = this.f72448a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f72449b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f72450c;
        int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.f72451d)) * 31) + Integer.hashCode(this.f72452e)) * 31) + Integer.hashCode(this.f72453f)) * 31) + Integer.hashCode(this.f72454g)) * 31;
        String str4 = this.f72455h;
        return ((((((((((((((((((((((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.f72456i)) * 31) + Integer.hashCode(this.f72457j)) * 31) + Integer.hashCode(this.f72458k)) * 31) + Long.hashCode(this.f72459l)) * 31) + Long.hashCode(this.f72460m)) * 31) + Long.hashCode(this.f72461n)) * 31) + Long.hashCode(this.f72462o)) * 31) + Long.hashCode(this.f72463p)) * 31) + Long.hashCode(this.f72464q)) * 31) + Long.hashCode(this.f72465r)) * 31) + Long.hashCode(this.f72466s)) * 31) + Integer.hashCode(this.f72467t)) * 31) + Integer.hashCode(this.f72468u);
    }

    public String toString() {
        return "AppBrandBackgroundPrefetchReport(appId=" + this.f72448a + ", userName=" + this.f72449b + ", instanceId=" + this.f72450c + ", appVersion=" + this.f72451d + ", appState=" + this.f72452e + ", appType=" + this.f72453f + ", scene=" + this.f72454g + ", path=" + this.f72455h + ", prefetchWithLocationValue=" + this.f72456i + ", commitPrefetchWithLocation=" + this.f72457j + ", prefetchWithLocationFailedReason=" + this.f72458k + ", requestWeChatLocationAuthCostTimeInMs=" + this.f72459l + ", requestWeAppLocationAuthCostTimeInMs=" + this.f72460m + ", requestLocationCostTimeInMs=" + this.f72461n + ", totalCostTimeBeforePrefetchCgiInMs=" + this.f72462o + ", cgiCostTimeInMs=" + this.f72463p + ", getResultTotalCostTimeInMs=" + this.f72464q + ", veryStartTimeStampInMs=" + this.f72465r + ", getResultTimeStampInMs=" + this.f72466s + ", isResponseSuccess=" + this.f72467t + ", responseDataItemCount=" + this.f72468u + ')';
    }
}
