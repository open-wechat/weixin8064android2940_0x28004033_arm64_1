package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes3.dex */
public final class c6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f110534a;

    /* renamed from: b, reason: collision with root package name */
    public final String f110535b;

    /* renamed from: c, reason: collision with root package name */
    public final String f110536c;

    /* renamed from: d, reason: collision with root package name */
    public final String f110537d;

    public c6(String url, String thumbUrl, String choosePath, String str) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(thumbUrl, "thumbUrl");
        kotlin.jvm.internal.o.g(choosePath, "choosePath");
        this.f110534a = url;
        this.f110535b = thumbUrl;
        this.f110536c = choosePath;
        this.f110537d = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) obj;
        return kotlin.jvm.internal.o.b(this.f110534a, c6Var.f110534a) && kotlin.jvm.internal.o.b(this.f110535b, c6Var.f110535b) && kotlin.jvm.internal.o.b(this.f110536c, c6Var.f110536c) && kotlin.jvm.internal.o.b(this.f110537d, c6Var.f110537d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f110534a.hashCode() * 31) + this.f110535b.hashCode()) * 31) + this.f110536c.hashCode()) * 31;
        String str = this.f110537d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CoverUrlDataItem(url=" + this.f110534a + ", thumbUrl=" + this.f110535b + ", choosePath=" + this.f110536c + ", fileMd5=" + this.f110537d + ')';
    }
}
