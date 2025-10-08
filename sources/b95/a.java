package b95;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte f13535a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f13536b;

    /* renamed from: c, reason: collision with root package name */
    public final byte f13537c;

    /* renamed from: d, reason: collision with root package name */
    public final byte f13538d;

    /* renamed from: e, reason: collision with root package name */
    public final byte f13539e;

    /* renamed from: f, reason: collision with root package name */
    public final byte f13540f;

    /* renamed from: g, reason: collision with root package name */
    public final int f13541g;

    public a(byte b16, byte b17, byte b18, byte b19, byte b26, byte b27, int i16) {
        this.f13535a = b16;
        this.f13536b = b17;
        this.f13537c = b18;
        this.f13538d = b19;
        this.f13539e = b26;
        this.f13540f = b27;
        this.f13541g = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f13535a == aVar.f13535a && this.f13536b == aVar.f13536b && this.f13537c == aVar.f13537c && this.f13538d == aVar.f13538d && this.f13539e == aVar.f13539e && this.f13540f == aVar.f13540f && this.f13541g == aVar.f13541g;
    }

    public int hashCode() {
        return (((((((((((Byte.hashCode(this.f13535a) * 31) + Byte.hashCode(this.f13536b)) * 31) + Byte.hashCode(this.f13537c)) * 31) + Byte.hashCode(this.f13538d)) * 31) + Byte.hashCode(this.f13539e)) * 31) + Byte.hashCode(this.f13540f)) * 31) + Integer.hashCode(this.f13541g);
    }

    public String toString() {
        return "CodecConfig(codecIdx=" + ((int) this.f13535a) + ", sizeIdx=" + ((int) this.f13536b) + ", fps=" + ((int) this.f13537c) + ", iPeriod=" + ((int) this.f13538d) + ", interval=" + ((int) this.f13539e) + ", rsLevel=" + ((int) this.f13540f) + ", bitrate=" + this.f13541g + ')';
    }
}
