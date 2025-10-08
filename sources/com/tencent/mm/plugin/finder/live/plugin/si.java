package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class si {

    /* renamed from: a, reason: collision with root package name */
    public String f108280a;

    /* renamed from: b, reason: collision with root package name */
    public String f108281b;

    /* renamed from: c, reason: collision with root package name */
    public String f108282c;

    public si(String str, String str2, String str3) {
        this.f108280a = str;
        this.f108281b = str2;
        this.f108282c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si)) {
            return false;
        }
        si siVar = (si) obj;
        return kotlin.jvm.internal.o.b(this.f108280a, siVar.f108280a) && kotlin.jvm.internal.o.b(this.f108281b, siVar.f108281b) && kotlin.jvm.internal.o.b(this.f108282c, siVar.f108282c);
    }

    public int hashCode() {
        String str = this.f108280a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f108281b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f108282c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "username=" + this.f108280a + ", nickname=" + this.f108281b;
    }
}
