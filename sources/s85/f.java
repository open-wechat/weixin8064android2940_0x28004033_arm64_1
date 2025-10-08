package s85;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f353885a;

    /* renamed from: b, reason: collision with root package name */
    public final int f353886b;

    /* renamed from: c, reason: collision with root package name */
    public final int f353887c;

    /* renamed from: d, reason: collision with root package name */
    public final int f353888d;

    /* renamed from: e, reason: collision with root package name */
    public final int f353889e;

    public f(int i16, int i17, int i18, int i19, int i26) {
        this.f353885a = i16;
        this.f353886b = i17;
        this.f353887c = i18;
        this.f353888d = i19;
        this.f353889e = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f353885a == fVar.f353885a && this.f353886b == fVar.f353886b && this.f353887c == fVar.f353887c && this.f353888d == fVar.f353888d && this.f353889e == fVar.f353889e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f353885a) * 31) + Integer.hashCode(this.f353886b)) * 31) + Integer.hashCode(this.f353887c)) * 31) + Integer.hashCode(this.f353888d)) * 31) + Integer.hashCode(this.f353889e);
    }

    public String toString() {
        return "RenderErrorReport(camera=" + this.f353885a + ", onscreen=" + this.f353886b + ", encode=" + this.f353887c + ", decode=" + this.f353888d + ", errorState=" + this.f353889e + ')';
    }
}
