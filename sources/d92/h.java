package d92;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f209220a;

    /* renamed from: b, reason: collision with root package name */
    public final int f209221b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f209222c;

    public h(int i16, int i17, boolean z16) {
        this.f209220a = i16;
        this.f209221b = i17;
        this.f209222c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f209220a == hVar.f209220a && this.f209221b == hVar.f209221b && this.f209222c == hVar.f209222c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f209220a) * 31) + Integer.hashCode(this.f209221b)) * 31) + Boolean.hashCode(this.f209222c);
    }

    public String toString() {
        return "time: " + this.f209220a + ", pitch: " + this.f209221b + ", hit: " + this.f209222c;
    }
}
