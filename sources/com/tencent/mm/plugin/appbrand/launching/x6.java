package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class x6 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public String f80500d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f80501e;

    /* renamed from: f, reason: collision with root package name */
    public int f80502f;

    /* renamed from: g, reason: collision with root package name */
    public int f80503g;

    /* renamed from: h, reason: collision with root package name */
    public int f80504h;

    /* renamed from: i, reason: collision with root package name */
    public String f80505i;

    /* renamed from: m, reason: collision with root package name */
    public int f80506m;

    /* renamed from: n, reason: collision with root package name */
    public int f80507n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f80508o;

    /* renamed from: p, reason: collision with root package name */
    public String f80509p;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        int iCompareTo;
        x6 other = (x6) obj;
        kotlin.jvm.internal.o.g(other, "other");
        if (kotlin.jvm.internal.o.b(this.f80500d, other.f80500d)) {
            String str = this.f80501e;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            String str2 = other.f80501e;
            if (str2 == null) {
                str2 = "";
            }
            if (kotlin.jvm.internal.o.b(str, str2)) {
                int i16 = this.f80502f;
                int i17 = other.f80502f;
                if (i16 != i17) {
                    iCompareTo = kotlin.jvm.internal.o.i(i16, i17);
                } else {
                    int i18 = this.f80503g;
                    int i19 = other.f80503g;
                    if (i18 != i19) {
                        iCompareTo = kotlin.jvm.internal.o.i(i18, i19);
                    } else {
                        boolean z17 = this.f80508o;
                        boolean z18 = other.f80508o;
                        if (z17 != z18) {
                            iCompareTo = Boolean.compare(z17, z18);
                        } else {
                            int i26 = this.f80504h;
                            int i27 = other.f80504h;
                            if (i26 != i27) {
                                iCompareTo = kotlin.jvm.internal.o.i(i26, i27);
                            } else {
                                int i28 = this.f80506m;
                                int i29 = other.f80506m;
                                if (i28 != i29) {
                                    iCompareTo = kotlin.jvm.internal.o.i(i28, i29);
                                } else {
                                    int i36 = this.f80507n;
                                    int i37 = other.f80507n;
                                    if (i36 != i37) {
                                        iCompareTo = kotlin.jvm.internal.o.i(i36, i37);
                                    } else {
                                        String str3 = this.f80505i;
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        String str4 = other.f80505i;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        if (kotlin.jvm.internal.o.b(str3, str4)) {
                                            String str5 = this.f80509p;
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            String str6 = other.f80509p;
                                            if (str6 == null) {
                                                str6 = "";
                                            }
                                            if (kotlin.jvm.internal.o.b(str5, str6)) {
                                                iCompareTo = 0;
                                            } else {
                                                String str7 = this.f80509p;
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String str8 = other.f80509p;
                                                iCompareTo = str7.compareTo(str8 != null ? str8 : "");
                                            }
                                        } else {
                                            String str9 = this.f80505i;
                                            if (str9 == null) {
                                                str9 = "";
                                            }
                                            String str10 = other.f80505i;
                                            iCompareTo = str9.compareTo(str10 != null ? str10 : "");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                String str11 = this.f80501e;
                if (str11 == null) {
                    str11 = "";
                }
                String str12 = other.f80501e;
                iCompareTo = str11.compareTo(str12 != null ? str12 : "");
            }
        } else {
            iCompareTo = this.f80500d.compareTo(other.f80500d);
        }
        com.tencent.mm.sdk.platformtools.m2.j("IGetDownloadUrlCgiExecutor.LocalUnifiedGetDownloadUrlRequest", "request.compareTo=" + iCompareTo + ", this=" + this + ", other=" + other, null);
        return iCompareTo;
    }

    public boolean equals(Object obj) {
        if (obj instanceof x6) {
            return this == obj || hashCode() == ((x6) obj).hashCode();
        }
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LocalUnifiedGetDownloadUrlRequest(appId='");
        sb6.append(this.f80500d);
        sb6.append("', moduleName=");
        String str = this.f80501e;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", packageType=");
        sb6.append(this.f80502f);
        sb6.append(", versionType=");
        sb6.append(this.f80503g);
        sb6.append(", appVersion=");
        sb6.append(this.f80504h);
        sb6.append(", versionDesc='");
        String str2 = this.f80505i;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append("' supportEncryptVersion=");
        sb6.append(this.f80506m);
        sb6.append(", localPkgVersion=");
        sb6.append(this.f80507n);
        sb6.append(", localPkgEncryptVersion=0, needLatestVersion=");
        sb6.append(this.f80508o);
        sb6.append(", semver=");
        String str3 = this.f80509p;
        sb6.append(str3 != null ? str3 : "");
        sb6.append(')');
        return sb6.toString();
    }
}
