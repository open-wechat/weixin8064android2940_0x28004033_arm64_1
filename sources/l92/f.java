package l92;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f296828a;

    /* renamed from: b, reason: collision with root package name */
    public final int f296829b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f296830c;

    public f(boolean z16, int i16, boolean z17) {
        this.f296828a = z16;
        this.f296829b = i16;
        this.f296830c = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f296828a == fVar.f296828a && this.f296829b == fVar.f296829b && this.f296830c == fVar.f296830c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f296828a) * 31) + Integer.hashCode(this.f296829b)) * 31) + Boolean.hashCode(this.f296830c);
    }

    public String toString() {
        return "LiveUserMicMuteModel(notTalking=" + this.f296828a + ", userState=" + this.f296829b + ", isDiffMuteByAnchor=" + this.f296830c + ')';
    }
}
