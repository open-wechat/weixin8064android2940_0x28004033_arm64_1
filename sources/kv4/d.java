package kv4;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f294316a;

    /* renamed from: b, reason: collision with root package name */
    public final int f294317b;

    public d(int i16, int i17) {
        this.f294316a = i16;
        this.f294317b = i17;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f294316a == dVar.f294316a) {
                    if (this.f294317b == dVar.f294317b) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.f294316a * 31) + this.f294317b;
    }

    public String toString() {
        return "Size(width=" + this.f294316a + ", height=" + this.f294317b + ')';
    }
}
