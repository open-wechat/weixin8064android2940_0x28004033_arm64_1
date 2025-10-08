package b95;

/* loaded from: classes13.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f13616a;

    /* renamed from: b, reason: collision with root package name */
    public int f13617b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13618c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13619d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13620e;

    public k(int i16, int i17, boolean z16, boolean z17, boolean z18) {
        this.f13616a = i16;
        this.f13617b = i17;
        this.f13618c = z16;
        this.f13619d = z17;
        this.f13620e = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f13616a == kVar.f13616a && this.f13617b == kVar.f13617b && this.f13618c == kVar.f13618c && this.f13619d == kVar.f13619d && this.f13620e == kVar.f13620e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f13616a) * 31) + Integer.hashCode(this.f13617b)) * 31) + Boolean.hashCode(this.f13618c)) * 31) + Boolean.hashCode(this.f13619d)) * 31) + Boolean.hashCode(this.f13620e);
    }

    public String toString() {
        return "CodecErrorInfo(avcErrorNum=" + this.f13616a + ", hevcErrorNum=" + this.f13617b + ", nowInRenderState=" + this.f13618c + ", needReset=" + this.f13619d + ", needRecreate=" + this.f13620e + ')';
    }
}
