package be3;

import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f14743a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14744b;

    public g(String str, String str2, int i16, kotlin.jvm.internal.i iVar) {
        str2 = (i16 & 2) != 0 ? null : str2;
        this.f14743a = str;
        this.f14744b = str2;
        this.f14744b = ((str == null || wk5.n0.K(str)) || !w6.k(str)) ? "" : rj.k.g(w6.O(str, 0, -1));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f14743a, gVar.f14743a) && kotlin.jvm.internal.o.b(this.f14744b, gVar.f14744b);
    }

    public int hashCode() {
        String str = this.f14743a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f14744b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "VideoResult(videoPath=" + this.f14743a + ", videoMd5=" + this.f14744b + ')';
    }
}
