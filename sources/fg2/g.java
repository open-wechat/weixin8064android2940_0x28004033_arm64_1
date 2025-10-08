package fg2;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f229060a;

    /* renamed from: b, reason: collision with root package name */
    public final int f229061b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f229062c;

    public g(int i16, int i17, boolean z16) {
        this.f229060a = i16;
        this.f229061b = i17;
        this.f229062c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f229060a == gVar.f229060a && this.f229061b == gVar.f229061b && this.f229062c == gVar.f229062c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f229060a) * 31) + Integer.hashCode(this.f229061b)) * 31) + Boolean.hashCode(this.f229062c);
    }

    public String toString() {
        return "LivePreviewMuteStateData(pos=" + this.f229060a + ", containerHashCode=" + this.f229061b + ", isMute=" + this.f229062c + ')';
    }
}
