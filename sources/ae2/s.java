package ae2;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f2682a;

    /* renamed from: b, reason: collision with root package name */
    public final n f2683b;

    public s(String uId, n baseInfo) {
        kotlin.jvm.internal.o.g(uId, "uId");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f2682a = uId;
        this.f2683b = baseInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.o.b(this.f2682a, sVar.f2682a) && kotlin.jvm.internal.o.b(this.f2683b, sVar.f2683b);
    }

    public int hashCode() {
        return (this.f2682a.hashCode() * 31) + this.f2683b.hashCode();
    }

    public String toString() {
        return "LiveSongScoreInfo(uId=" + this.f2682a + ", baseInfo=" + this.f2683b + ')';
    }
}
