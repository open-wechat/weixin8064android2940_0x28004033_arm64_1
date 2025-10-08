package vg1;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f381497a;

    /* renamed from: b, reason: collision with root package name */
    public int f381498b;

    /* renamed from: c, reason: collision with root package name */
    public String f381499c;

    /* renamed from: d, reason: collision with root package name */
    public int f381500d;

    public b(String str, int i16, String str2, int i17, int i18, kotlin.jvm.internal.i iVar) {
        str = (i18 & 1) != 0 ? null : str;
        i16 = (i18 & 2) != 0 ? 0 : i16;
        str2 = (i18 & 4) != 0 ? null : str2;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        this.f381497a = str;
        this.f381498b = i16;
        this.f381499c = str2;
        this.f381500d = i17;
    }

    public final String a() {
        return this.f381499c;
    }

    public final int b() {
        return this.f381500d;
    }

    public final int c() {
        return this.f381498b;
    }

    public final String d() {
        return this.f381497a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f381497a, bVar.f381497a) && this.f381498b == bVar.f381498b && o.b(this.f381499c, bVar.f381499c) && this.f381500d == bVar.f381500d;
    }

    public int hashCode() {
        String str = this.f381497a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f381498b)) * 31;
        String str2 = this.f381499c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.f381500d);
    }

    public String toString() {
        return "RecoverExtraImageInfo(imgName=" + this.f381497a + ", imgLen=" + this.f381498b + ", hdImgName=" + this.f381499c + ", hdLen=" + this.f381500d + ')';
    }
}
