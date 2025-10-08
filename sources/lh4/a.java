package lh4;

import wq4.lz2;
import wq4.mz2;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final lz2 f298190a;

    /* renamed from: b, reason: collision with root package name */
    public final mz2 f298191b;

    /* renamed from: c, reason: collision with root package name */
    public String f298192c;

    /* renamed from: d, reason: collision with root package name */
    public int f298193d;

    /* renamed from: e, reason: collision with root package name */
    public int f298194e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f298195f;

    /* renamed from: g, reason: collision with root package name */
    public final String f298196g;

    public a(lz2 domain, mz2 manifest, String str, int i16, int i17, boolean z16, String str2, int i18, kotlin.jvm.internal.i iVar) {
        str = (i18 & 4) != 0 ? null : str;
        i16 = (i18 & 8) != 0 ? 0 : i16;
        i17 = (i18 & 16) != 0 ? 0 : i17;
        z16 = (i18 & 32) != 0 ? false : z16;
        str2 = (i18 & 64) != 0 ? null : str2;
        kotlin.jvm.internal.o.g(domain, "domain");
        kotlin.jvm.internal.o.g(manifest, "manifest");
        this.f298190a = domain;
        this.f298191b = manifest;
        this.f298192c = str;
        this.f298193d = i16;
        this.f298194e = i17;
        this.f298195f = z16;
        this.f298196g = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f298190a, aVar.f298190a) && kotlin.jvm.internal.o.b(this.f298191b, aVar.f298191b) && kotlin.jvm.internal.o.b(this.f298192c, aVar.f298192c) && this.f298193d == aVar.f298193d && this.f298194e == aVar.f298194e && this.f298195f == aVar.f298195f && kotlin.jvm.internal.o.b(this.f298196g, aVar.f298196g);
    }

    public int hashCode() {
        int iHashCode = ((this.f298190a.hashCode() * 31) + this.f298191b.hashCode()) * 31;
        String str = this.f298192c;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f298193d)) * 31) + Integer.hashCode(this.f298194e)) * 31) + Boolean.hashCode(this.f298195f)) * 31;
        String str2 = this.f298196g;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PrefetchManifest(domain=" + this.f298190a + ", manifest=" + this.f298191b + ", extInfo=" + this.f298192c + ", bizScene=" + this.f298193d + ", subBizScene=" + this.f298194e + ", debug=" + this.f298195f + ", manifestKey=" + this.f298196g + ')';
    }
}
