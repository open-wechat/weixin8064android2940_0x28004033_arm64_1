package oz2;

/* loaded from: classes5.dex */
public final class v4 {

    /* renamed from: a, reason: collision with root package name */
    public int f323455a;

    /* renamed from: b, reason: collision with root package name */
    public final String f323456b;

    /* renamed from: c, reason: collision with root package name */
    public final k5 f323457c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.storage.d3 f323458d;

    public v4(int i16, String str, k5 k5Var, com.tencent.mm.storage.d3 d3Var, int i17, kotlin.jvm.internal.i iVar) {
        str = (i17 & 2) != 0 ? null : str;
        k5Var = (i17 & 4) != 0 ? null : k5Var;
        d3Var = (i17 & 8) != 0 ? null : d3Var;
        this.f323455a = i16;
        this.f323456b = str;
        this.f323457c = k5Var;
        this.f323458d = d3Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v4)) {
            return false;
        }
        v4 v4Var = (v4) obj;
        return this.f323455a == v4Var.f323455a && kotlin.jvm.internal.o.b(this.f323456b, v4Var.f323456b) && kotlin.jvm.internal.o.b(this.f323457c, v4Var.f323457c) && kotlin.jvm.internal.o.b(this.f323458d, v4Var.f323458d);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f323455a) * 31;
        String str = this.f323456b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        k5 k5Var = this.f323457c;
        int iHashCode3 = (iHashCode2 + (k5Var == null ? 0 : k5Var.hashCode())) * 31;
        com.tencent.mm.storage.d3 d3Var = this.f323458d;
        return iHashCode3 + (d3Var != null ? d3Var.hashCode() : 0);
    }

    public String toString() {
        return "ItemInfo(type=" + this.f323455a + ", title=" + this.f323456b + ", label=" + this.f323457c + ", contact=" + this.f323458d + ')';
    }
}
