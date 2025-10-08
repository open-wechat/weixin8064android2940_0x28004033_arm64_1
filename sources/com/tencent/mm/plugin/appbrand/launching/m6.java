package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class m6 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final String f79900d;

    /* renamed from: e, reason: collision with root package name */
    public final String f79901e;

    /* renamed from: f, reason: collision with root package name */
    public final int f79902f;

    /* renamed from: g, reason: collision with root package name */
    public final int f79903g;

    /* renamed from: h, reason: collision with root package name */
    public final u6 f79904h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f79905i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f79906m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f79907n;

    public m6(String appId, String str, int i16, int i17, u6 version, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(version, "version");
        this.f79900d = appId;
        this.f79901e = str;
        this.f79902f = i16;
        this.f79903g = i17;
        this.f79904h = version;
        this.f79905i = z16;
        this.f79906m = oh5.h.a(new k6(this));
        this.f79907n = oh5.h.a(new l6(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (((com.tencent.mm.plugin.appbrand.launching.t6) r0).f80321a == ((com.tencent.mm.plugin.appbrand.launching.t6) r2).f80321a) goto L18;
     */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(com.tencent.mm.plugin.appbrand.launching.m6 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = r4.f79900d
            java.lang.String r1 = r5.f79900d
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            if (r0 == 0) goto L55
            java.lang.String r0 = r4.f79901e
            java.lang.String r1 = r5.f79901e
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            if (r0 == 0) goto L55
            int r0 = r4.f79902f
            int r1 = r5.f79902f
            if (r0 != r1) goto L55
            int r0 = r4.f79903g
            int r1 = r5.f79903g
            if (r0 != r1) goto L55
            com.tencent.mm.plugin.appbrand.launching.u6 r0 = r4.f79904h
            java.lang.Class r1 = r0.getClass()
            com.tencent.mm.plugin.appbrand.launching.u6 r2 = r5.f79904h
            java.lang.Class r3 = r2.getClass()
            boolean r1 = kotlin.jvm.internal.o.b(r1, r3)
            if (r1 == 0) goto L55
            boolean r1 = r4.f79905i
            boolean r3 = r5.f79905i
            if (r1 != r3) goto L55
            boolean r1 = r0 instanceof com.tencent.mm.plugin.appbrand.launching.t6
            r3 = 0
            if (r1 == 0) goto L54
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.launching.ICommonPkgFetcher.VERSION.SPECIFIED"
            kotlin.jvm.internal.o.e(r2, r1)
            r1 = r2
            com.tencent.mm.plugin.appbrand.launching.t6 r1 = (com.tencent.mm.plugin.appbrand.launching.t6) r1
            com.tencent.mm.plugin.appbrand.launching.t6 r0 = (com.tencent.mm.plugin.appbrand.launching.t6) r0
            int r0 = r0.f80321a
            com.tencent.mm.plugin.appbrand.launching.t6 r2 = (com.tencent.mm.plugin.appbrand.launching.t6) r2
            int r1 = r2.f80321a
            if (r0 != r1) goto L55
        L54:
            return r3
        L55:
            java.lang.String r0 = r4.toString()
            java.lang.String r5 = r5.toString()
            int r5 = r0.compareTo(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.m6.compareTo(com.tencent.mm.plugin.appbrand.launching.m6):int");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(m6.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.launching.ICommonPkgFetcher.Request");
        return kotlin.jvm.internal.o.b(toString(), ((m6) obj).toString());
    }

    public final com.tencent.mm.plugin.appbrand.appcache.m5 h() {
        return (com.tencent.mm.plugin.appbrand.appcache.m5) ((oh5.n) this.f79906m).getValue();
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Request{ appId=");
        sb6.append(this.f79900d);
        sb6.append(", module_name=");
        String str = this.f79901e;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", package_type=");
        sb6.append(this.f79902f);
        sb6.append(", version_type=");
        sb6.append(this.f79903g);
        sb6.append(" app_version=");
        sb6.append(this.f79904h);
        sb6.append(" forceNoEncrypt=");
        sb6.append(this.f79905i);
        sb6.append('}');
        return sb6.toString();
    }
}
