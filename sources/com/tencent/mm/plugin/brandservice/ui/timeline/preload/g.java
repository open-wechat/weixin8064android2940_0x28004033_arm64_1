package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f88919a;

    /* renamed from: b, reason: collision with root package name */
    public final int f88920b;

    /* renamed from: c, reason: collision with root package name */
    public final String f88921c;

    /* renamed from: d, reason: collision with root package name */
    public final lh4.a f88922d;

    public g(String url, int i16, String str, lh4.a manifest) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(manifest, "manifest");
        this.f88919a = url;
        this.f88920b = i16;
        this.f88921c = str;
        this.f88922d = manifest;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f88919a, gVar.f88919a) && this.f88920b == gVar.f88920b && kotlin.jvm.internal.o.b(this.f88921c, gVar.f88921c) && kotlin.jvm.internal.o.b(this.f88922d, gVar.f88922d);
    }

    public int hashCode() {
        int iHashCode = ((this.f88919a.hashCode() * 31) + Integer.hashCode(this.f88920b)) * 31;
        String str = this.f88921c;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f88922d.hashCode();
    }

    public String toString() {
        return "FetchData(url=" + this.f88919a + ", itemShowType=" + this.f88920b + ", extInfo=" + this.f88921c + ", manifest=" + this.f88922d + ')';
    }
}
