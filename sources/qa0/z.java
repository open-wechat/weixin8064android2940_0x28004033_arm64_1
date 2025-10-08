package qa0;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f334042a;

    /* renamed from: b, reason: collision with root package name */
    public final int f334043b;

    /* renamed from: c, reason: collision with root package name */
    public final int f334044c;

    public z(int i16, int i17, int i18) {
        this.f334042a = i16;
        this.f334043b = i17;
        this.f334044c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f334042a == zVar.f334042a && this.f334043b == zVar.f334043b && this.f334044c == zVar.f334044c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f334042a) * 31) + Integer.hashCode(this.f334043b)) * 31) + Integer.hashCode(this.f334044c);
    }

    public String toString() {
        return "TingImagePickColorResult(playerBackgroundColor=" + this.f334042a + ", minibarColor=" + this.f334043b + ", linkColor=" + this.f334044c + ')';
    }
}
