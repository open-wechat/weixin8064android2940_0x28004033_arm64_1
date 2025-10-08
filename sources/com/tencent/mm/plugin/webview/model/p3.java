package com.tencent.mm.plugin.webview.model;

/* loaded from: classes.dex */
public final class p3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f172993a;

    /* renamed from: b, reason: collision with root package name */
    public final String f172994b;

    public p3(String str, String str2) {
        this.f172993a = str;
        this.f172994b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return kotlin.jvm.internal.o.b(this.f172993a, p3Var.f172993a) && kotlin.jvm.internal.o.b(this.f172994b, p3Var.f172994b);
    }

    public int hashCode() {
        String str = this.f172993a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f172994b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "WebViewDownloadInfo(bizInfo=" + this.f172993a + ", sourceInfo=" + this.f172994b + ')';
    }
}
