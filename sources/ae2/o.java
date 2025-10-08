package ae2;

/* loaded from: classes9.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2671a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2672b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2673c;

    public o(boolean z16, String accompanyLocalPath, String str) {
        kotlin.jvm.internal.o.g(accompanyLocalPath, "accompanyLocalPath");
        this.f2671a = z16;
        this.f2672b = accompanyLocalPath;
        this.f2673c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f2671a == oVar.f2671a && kotlin.jvm.internal.o.b(this.f2672b, oVar.f2672b) && kotlin.jvm.internal.o.b(this.f2673c, oVar.f2673c);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f2671a) * 31) + this.f2672b.hashCode()) * 31;
        String str = this.f2673c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LiveSongMusicResourceInfo(hasOriginal=" + this.f2671a + ", accompanyLocalPath=" + this.f2672b + ", originalLocalPath=" + this.f2673c + ')';
    }
}
