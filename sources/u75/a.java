package u75;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte f370832a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f370833b;

    /* renamed from: c, reason: collision with root package name */
    public final byte f370834c;

    /* renamed from: d, reason: collision with root package name */
    public final byte f370835d;

    /* renamed from: e, reason: collision with root package name */
    public final byte f370836e;

    /* renamed from: f, reason: collision with root package name */
    public final byte f370837f;

    /* renamed from: g, reason: collision with root package name */
    public final int f370838g;

    public a(byte b16, byte b17, byte b18, byte b19, byte b26, byte b27, int i16) {
        this.f370832a = b16;
        this.f370833b = b17;
        this.f370834c = b18;
        this.f370835d = b19;
        this.f370836e = b26;
        this.f370837f = b27;
        this.f370838g = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f370832a == aVar.f370832a && this.f370833b == aVar.f370833b && this.f370834c == aVar.f370834c && this.f370835d == aVar.f370835d && this.f370836e == aVar.f370836e && this.f370837f == aVar.f370837f && this.f370838g == aVar.f370838g;
    }

    public int hashCode() {
        return (((((((((((Byte.hashCode(this.f370832a) * 31) + Byte.hashCode(this.f370833b)) * 31) + Byte.hashCode(this.f370834c)) * 31) + Byte.hashCode(this.f370835d)) * 31) + Byte.hashCode(this.f370836e)) * 31) + Byte.hashCode(this.f370837f)) * 31) + Integer.hashCode(this.f370838g);
    }

    public String toString() {
        return "CodecConfig(codecIdx=" + ((int) this.f370832a) + ", sizeIdx=" + ((int) this.f370833b) + ", fps=" + ((int) this.f370834c) + ", iPeriod=" + ((int) this.f370835d) + ", interval=" + ((int) this.f370836e) + ", rsLevel=" + ((int) this.f370837f) + ", bitrate=" + this.f370838g + ')';
    }
}
