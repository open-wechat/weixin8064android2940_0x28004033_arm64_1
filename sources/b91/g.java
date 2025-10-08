package b91;

import h21.j4;

/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f13189a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13190b;

    /* renamed from: c, reason: collision with root package name */
    public final j4 f13191c;

    public g(String str, String str2, j4 cgiSyncExtraParams) {
        kotlin.jvm.internal.o.g(cgiSyncExtraParams, "cgiSyncExtraParams");
        this.f13189a = str;
        this.f13190b = str2;
        this.f13191c = cgiSyncExtraParams;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f13189a, gVar.f13189a) && kotlin.jvm.internal.o.b(this.f13190b, gVar.f13190b) && kotlin.jvm.internal.o.b(this.f13191c, gVar.f13191c);
    }

    public int hashCode() {
        String str = this.f13189a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f13190b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f13191c.hashCode();
    }

    public String toString() {
        return "WAContactFetcherParams(username=" + this.f13189a + ", appId=" + this.f13190b + ", cgiSyncExtraParams=" + this.f13191c + ')';
    }
}
