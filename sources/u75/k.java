package u75;

/* loaded from: classes13.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f371026a;

    /* renamed from: b, reason: collision with root package name */
    public int f371027b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f371028c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f371029d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f371030e;

    public k(int i16, int i17, boolean z16, boolean z17, boolean z18) {
        this.f371026a = i16;
        this.f371027b = i17;
        this.f371028c = z16;
        this.f371029d = z17;
        this.f371030e = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f371026a == kVar.f371026a && this.f371027b == kVar.f371027b && this.f371028c == kVar.f371028c && this.f371029d == kVar.f371029d && this.f371030e == kVar.f371030e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f371026a) * 31) + Integer.hashCode(this.f371027b)) * 31) + Boolean.hashCode(this.f371028c)) * 31) + Boolean.hashCode(this.f371029d)) * 31) + Boolean.hashCode(this.f371030e);
    }

    public String toString() {
        return "CodecErrorInfo(avcErrorNum=" + this.f371026a + ", hevcErrorNum=" + this.f371027b + ", nowInRenderState=" + this.f371028c + ", needReset=" + this.f371029d + ", needRecreate=" + this.f371030e + ')';
    }
}
