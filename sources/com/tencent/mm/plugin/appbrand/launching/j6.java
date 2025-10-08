package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes5.dex */
public final class j6 {

    /* renamed from: a, reason: collision with root package name */
    public final int f79824a;

    /* renamed from: b, reason: collision with root package name */
    public final String f79825b;

    /* renamed from: c, reason: collision with root package name */
    public final String f79826c;

    public j6(int i16, String str, String str2) {
        this.f79824a = i16;
        this.f79825b = str;
        this.f79826c = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j6)) {
            return false;
        }
        j6 j6Var = (j6) obj;
        return this.f79824a == j6Var.f79824a && kotlin.jvm.internal.o.b(this.f79825b, j6Var.f79825b) && kotlin.jvm.internal.o.b(this.f79826c, j6Var.f79826c);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f79824a) * 31;
        String str = this.f79825b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f79826c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PreDownloadStat(scene=" + this.f79824a + ", preDownloadRequestUsername=" + this.f79825b + ", preDownloadRequestAppId=" + this.f79826c + ')';
    }
}
