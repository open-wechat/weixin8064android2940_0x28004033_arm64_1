package si3;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f356515a;

    /* renamed from: b, reason: collision with root package name */
    public final int f356516b;

    /* renamed from: c, reason: collision with root package name */
    public int f356517c;

    public a(int i16, int i17) {
        this.f356515a = i16;
        this.f356516b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f356515a == aVar.f356515a && this.f356516b == aVar.f356516b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f356515a) * 31) + Integer.hashCode(this.f356516b);
    }

    public String toString() {
        return "AudioConfig(sampleRate=" + this.f356515a + ", channelCount=" + this.f356516b + ')';
    }
}
